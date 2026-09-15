package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.ArdbData
import com.example.model.UserSessionManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Safe Khmer Vegetables", appName)
  }

  @Test
  fun `test promo code is only usable one time`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    com.example.model.PromoCodeRepository.init(context)

    val testCode = "SAVE25"
    val testPhone = "012345678"

    // First time should be valid
    val firstValidation = com.example.model.PromoCodeRepository.validatePromoCode(testCode, testPhone)
    assertTrue(firstValidation is com.example.model.PromoValidationResult.Success)

    // Mark as used after buying a product
    com.example.model.PromoCodeRepository.markCodeAsUsed(testCode, testPhone)

    // Second time must be AlreadyUsed
    val secondValidation = com.example.model.PromoCodeRepository.validatePromoCode(testCode, testPhone)
    assertTrue(secondValidation is com.example.model.PromoValidationResult.AlreadyUsed)
  }

  @Test
  fun `verify commodity prices data populated`() {
    assertTrue(ArdbData.foodProducts.isNotEmpty())
    assertTrue(ArdbData.dailyCommodityPrices.isNotEmpty())
    assertTrue(ArdbData.agriProjects.isNotEmpty())
    assertTrue(ArdbData.technicalDocs.isNotEmpty())
    assertTrue(ArdbData.pestDiseases.isNotEmpty())
  }

  @Test
  fun `test pin authentication for existing user`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    UserSessionManager.init(context)

    // Existing user with correct default PIN (1234)
    val result = UserSessionManager.authenticateWithPin("012345678", "1234")
    assertTrue(result.isSuccess)
    val user = result.getOrNull()
    assertNotNull(user)
    assertEquals("Panha Phirum", user?.name)

    // Incorrect PIN should fail
    val failedResult = UserSessionManager.authenticateWithPin("012345678", "0000")
    assertTrue(failedResult.isFailure)
    assertEquals("PIN_INCORRECT", failedResult.exceptionOrNull()?.message)
  }

  @Test
  fun `test pin authentication for backup pin`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    UserSessionManager.init(context)

    // Backup master PIN (8888) should authenticate
    val result = UserSessionManager.authenticateWithPin("098765432", "8888")
    assertTrue(result.isSuccess)
    val user = result.getOrNull()
    assertNotNull(user)
    assertEquals("Sokha Mean", user?.name)
  }

  @Test
  fun `test new user registration and pin login`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    UserSessionManager.init(context)

    val newUser = com.example.model.UserProfile(
      name = "Dara Test",
      phone = "077999888",
      pin = "5678",
      role = "Farmer",
      address = "Battambang"
    )
    UserSessionManager.registerNewUser(newUser)

    // Test logging in with newly registered PIN
    val result = UserSessionManager.authenticateWithPin("077999888", "5678")
    assertTrue(result.isSuccess)
    val loggedIn = result.getOrNull()
    assertNotNull(loggedIn)
    assertEquals("Dara Test", loggedIn?.name)
    assertEquals("5678", loggedIn?.pin)
  }
}

