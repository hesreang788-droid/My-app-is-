const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Public: anyone can read products catalog", async () => {
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context.firestore().collection("products").doc("1").set({
      id: 1,
      nameKhmer: "ត្រកួន",
      category: "VEGETABLE",
      priceKhr: 2500,
      inStock: true
    });
  });

  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertSucceeds(unauthDb.collection("products").doc("1").get());
  await assertSucceeds(unauthDb.collection("products").get());
});

test("Public & Authenticated: cannot write to products catalog", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(unauthDb.collection("products").doc("2").set({
    id: 2,
    nameKhmer: "ស្ពៃក្តោប",
    category: "VEGETABLE",
    priceKhr: 3000
  }));
  await assertFails(aliceDb.collection("products").doc("2").set({
    id: 2,
    nameKhmer: "ស្ពៃក្តោប",
    category: "VEGETABLE",
    priceKhr: 3000
  }));
});

test("Authenticated user: can create, update, and read own profile; cannot access others", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      name: "Alice Panha",
      phone: "012345678",
      address: "Phnom Penh",
      nickname: "Alice",
      email: "alice@example.com",
      role: "Customer",
      createdAt: created,
      updatedAt: created
    })
  );

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      nickname: "Alice KH",
      updatedAt: new Date(Date.now() - 1000)
    })
  );
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(aliceDb.collection("users").doc(ALICE_UID).update({ unexpectedKey: "bad" }));
});

test("Authenticated owner: persistent cart snapshot create, update, and cross-user isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const cartRef = aliceDb.collection("users").doc(ALICE_UID).collection("cart").doc("current");

  await assertSucceeds(
    cartRef.set({
      userId: ALICE_UID,
      items: [{ productId: 101, quantity: 2 }],
      updatedAt: new Date(Date.now() - 2000)
    })
  );
  await assertSucceeds(cartRef.get());
  await assertSucceeds(
    cartRef.update({
      items: [],
      updatedAt: new Date(Date.now() - 1000)
    })
  );

  // Reject wrong cartId, invalid quantity, or cross-user read/write
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("cart").doc("other").set({
      userId: ALICE_UID,
      items: [],
      updatedAt: new Date(Date.now() - 1000)
    })
  );
  await assertFails(
    cartRef.update({
      items: [{ productId: 101, quantity: 0 }],
      updatedAt: new Date(Date.now() - 500)
    })
  );
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("cart").doc("current").get());
});

test("Authenticated owner: favorites CRUD and cross-user isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const favRef = aliceDb.collection("users").doc(ALICE_UID).collection("favorites").doc("product_101");

  await assertSucceeds(
    favRef.set({
      favId: "product_101",
      userId: ALICE_UID,
      targetType: "PRODUCT",
      targetId: "101",
      title: "Organic Bok Choy",
      createdAt: new Date(Date.now() - 2000)
    })
  );
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("favorites").get());
  await assertFails(favRef.update({ title: "Mutated" }));
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("favorites").get());
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("favorites").doc("bad_1").set({
      favId: "bad_1",
      userId: ALICE_UID,
      targetType: "INVALID",
      targetId: "1",
      createdAt: new Date(Date.now() - 1000)
    })
  );
  await assertSucceeds(favRef.delete());
});

test("Authenticated owner: live order fulfillment, KHQR verification, cancellation, issue reporting & terminal locks", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const orderRef = aliceDb.collection("users").doc(ALICE_UID).collection("orders").doc("ARDB-123456");
  const created = new Date(Date.now() - 5000);

  await assertSucceeds(
    orderRef.set({
      orderId: "ARDB-123456",
      userId: ALICE_UID,
      customerName: "Alice",
      customerPhone: "012345678",
      deliveryAddress: "Phnom Penh",
      totalAmountKhr: 25000,
      discountKhr: 5000,
      promoCodeApplied: "SAFEISGOOD",
      paymentMethod: "ABA' QR",
      paymentReference: "ABA-998877",
      paymentVerified: true,
      orderDate: "2026-11-22 10:00",
      itemCount: 2,
      deliveryZone: "PP_INNER",
      deliveryFeeKhr: 4000,
      items: [
        {
          productId: 301,
          nameKhmer: "ស្ពៃចង្កឹះ",
          nameEnglish: "Baby Bok Choy",
          priceKhr: 15000,
          unit: "1 kg",
          quantity: 2
        }
      ],
      orderStatus: "CONFIRMED",
      driverProgress: 0.05,
      etaMinutes: 25,
      deliveryPin: "4821",
      pinVerified: false,
      riderRating: 0,
      createdAt: created,
      updatedAt: created
    })
  );

  // Action 4: Update KHQR payment verification reference
  await assertSucceeds(
    orderRef.update({
      paymentReference: "ABA-REF-2026",
      paymentVerified: true,
      updatedAt: new Date(Date.now() - 3000)
    })
  );

  // Reject issue report before DELIVERED
  await assertFails(
    orderRef.update({
      issueCategory: "MISSING_ITEM",
      issueNote: "Missing greens",
      updatedAt: new Date(Date.now() - 2500)
    })
  );

  // Deliver order
  await assertSucceeds(
    orderRef.update({
      orderStatus: "DELIVERED",
      driverProgress: 1.0,
      etaMinutes: 0,
      pinVerified: true,
      updatedAt: new Date(Date.now() - 2000)
    })
  );

  // Cannot cancel after DELIVERED
  await assertFails(
    orderRef.update({
      orderStatus: "CANCELLED",
      cancelReason: "Too late",
      driverProgress: 0.0,
      etaMinutes: 0,
      updatedAt: new Date(Date.now() - 1500)
    })
  );

  // Action 2: Post-delivery rating succeeds
  await assertSucceeds(
    orderRef.update({
      riderRating: 5,
      riderFeedback: "Fast Delivery",
      updatedAt: new Date(Date.now() - 1200)
    })
  );

  // Action 5: Post-delivery issue report succeeds
  await assertSucceeds(
    orderRef.update({
      issueCategory: "DAMAGED_ITEM",
      issueNote: "One tomato bruised",
      updatedAt: new Date(Date.now() - 1000)
    })
  );

  // Test Action 3: Cancelling a CONFIRMED order succeeds & locks further transitions
  const cancelOrderRef = aliceDb.collection("users").doc(ALICE_UID).collection("orders").doc("ARDB-CANCEL-1");
  await assertSucceeds(
    cancelOrderRef.set({
      orderId: "ARDB-CANCEL-1",
      userId: ALICE_UID,
      customerName: "Alice",
      customerPhone: "012345678",
      totalAmountKhr: 12000,
      orderStatus: "CONFIRMED",
      deliveryPin: "1234",
      createdAt: created,
      updatedAt: created
    })
  );
  await assertSucceeds(
    cancelOrderRef.update({
      orderStatus: "CANCELLED",
      cancelReason: "Changed delivery time",
      driverProgress: 0.0,
      etaMinutes: 0,
      updatedAt: new Date(Date.now() - 800)
    })
  );
  // Terminal lock on CANCELLED
  await assertFails(
    cancelOrderRef.update({
      orderStatus: "PACKING",
      driverProgress: 0.2,
      etaMinutes: 20,
      pinVerified: false,
      updatedAt: new Date(Date.now() - 500)
    })
  );
});

test("Authenticated owner: real-time order chat messages and cross-user isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const msgCol = aliceDb.collection("users").doc(ALICE_UID).collection("orders").doc("ARDB-123").collection("messages");

  await assertSucceeds(
    msgCol.doc("msg_1").set({
      messageId: "msg_1",
      userId: ALICE_UID,
      senderName: "Alice",
      senderRole: "CUSTOMER",
      text: "Please call when outside gate",
      createdAt: new Date(Date.now() - 1000)
    })
  );
  await assertSucceeds(msgCol.orderBy("createdAt", "asc").get());
  await assertFails(msgCol.doc("msg_1").update({ text: "Tampered" }));
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("orders").doc("ARDB-123").collection("messages").get()
  );
});

test("Authenticated owner: dynamic notifications create, mark-read update, and isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const notifRef = aliceDb.collection("users").doc(ALICE_UID).collection("notifications").doc("notif_1");

  await assertSucceeds(
    notifRef.set({
      notificationId: "notif_1",
      userId: ALICE_UID,
      titleKh: "ការបញ្ជាទិញបានបញ្ជាក់",
      titleEn: "Order Confirmed",
      titleZh: "订单已确认",
      bodyKh: "ការបញ្ជាទិញ #ARDB-123 ត្រូវបានទទួល។",
      bodyEn: "Order #ARDB-123 has been accepted.",
      bodyZh: "订单 #ARDB-123 已被接单。",
      type: "ORDER",
      relatedOrderId: "ARDB-123",
      isRead: false,
      createdAt: new Date(Date.now() - 1000)
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("notifications").orderBy("createdAt", "desc").get()
  );
  await assertSucceeds(notifRef.update({ isRead: true }));
  await assertFails(notifRef.update({ titleEn: "Tampered title", isRead: true }));
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("notifications").get());
});

test("Authenticated owner: saved delivery addresses with GPS coordinates validation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const addrRef = aliceDb.collection("users").doc(ALICE_UID).collection("addresses").doc("addr_gps_1");
  const created = new Date(Date.now() - 5000);

  await assertSucceeds(
    addrRef.set({
      addressId: "addr_gps_1",
      userId: ALICE_UID,
      label: "Home",
      recipientName: "Alice Panha",
      phone: "012345678",
      zoneId: "PP_INNER",
      streetAddress: "Street 310, BKK1, Phnom Penh",
      note: "Call at gate",
      isDefault: true,
      latitude: 11.5564,
      longitude: 104.9282,
      createdAt: created,
      updatedAt: created
    })
  );

  // Reject out-of-range GPS latitude
  await assertFails(
    addrRef.update({
      latitude: 120.5,
      updatedAt: new Date(Date.now() - 500)
    })
  );
  await assertSucceeds(addrRef.delete());
});
