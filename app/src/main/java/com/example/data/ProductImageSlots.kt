package com.example.data

import com.example.model.FoodProduct

/**
 * =========================================================================
 * PRODUCT PICTURE SLOTS (Paste your pictures here!)
 * =========================================================================
 * This file provides a clean, dedicated empty picture slot for EVERY product
 * in the market catalog.
 *
 * HOW TO ADD YOUR OWN PICTURES:
 * 1. Place your image file in `res/drawable/` (e.g. `my_beef_tenderloin.png`)
 * 2. In the `slots` map below, find the product and replace `null` with
 *    your drawable resource:
 *      Example:
 *        104 to com.example.R.drawable.my_beef_tenderloin,
 *
 * When set to `null` (default), the app displays a styled "Empty Picture Slot"
 * placeholder with a photo frame and produce badge.
 * =========================================================================
 */
object ProductImageSlots {

  val slots: MutableMap<Int, Int?> = mutableMapOf(
    // =====================================================================
    // ១. តម្លៃសាច់គោខ្មែរ (Khmer Fresh Beef - 18 Items)
    // =====================================================================
    101 to com.example.R.drawable.img_beef_shoulder,      // Front shoulder cut (សាច់ស្មាមុខ)
    102 to com.example.R.drawable.img_beef_ribs,          // Ribs (ឆ្អឹងជំនី)
    103 to com.example.R.drawable.img_beef_striploin,     // Outer tenderloin / Striploin with fat (ចំឡកក្រៅជាប់ខ្លាញ់)
    104 to com.example.R.drawable.img_beef_tenderloin,    // Tenderloin / Tenderloin inside (ចំឡកក្នុង)
    105 to com.example.R.drawable.img_beef_thigh,         // Thigh / Round cut (សាច់ភ្លៅ)
    106 to com.example.R.drawable.img_beef_brisket,       // Brisket / Chuck (បាងមុខ)
    107 to com.example.R.drawable.img_beef_three_layer,   // Front flank / Belly cut (សាច់ក្បាលពោះខាងមុខ)
    108 to com.example.R.drawable.img_beef_hump,          // Hump meat (សាច់បូក)
    109 to com.example.R.drawable.img_beef_shank,         // Forequarter & Hindquarter shank (សាច់កំភួនមុខក្រោយ)
    110 to com.example.R.drawable.img_beef_three_layer,   // Three-layer beef / Beef belly cut (សាច់បីជាន់)
    111 to com.example.R.drawable.img_beef_fat,           // Beef with fat / Marbled cut (សាច់ជាប់ខ្លាញ់)
    112 to com.example.R.drawable.img_beef_tendon,        // Heel tendon / Tendon cut (សសៃកែង)
    113 to com.example.R.drawable.img_beef_bone,          // Leg & bone (ជើងនិងឆ្អឹង)
    114 to com.example.R.drawable.img_beef_offal,         // Beef offal / Tripe & organs (គ្រឿងក្នុង)
    115 to com.example.R.drawable.img_beef_bone,          // Oxtail fallback to beef bone (កន្ទុយគោ / ឆ្អឹងកន្ទុយ)
    116 to com.example.R.drawable.img_beef_meatballs,     // Beef meatballs (ប្រហិតសាច់គោ)
    117 to com.example.R.drawable.img_beef_jerky,         // Marinated beef jerky / Dried beef slices (សាច់គោប្រឡាក់ស្លេក)
    118 to com.example.R.drawable.img_beef_sausage,       // Beef sausage (សាច់ក្រកគោ)

    // =====================================================================
    // ២. តម្លៃសាច់ជ្រូកស្រុក និងមាន់កសិកម្ម (Pork & Chicken - 24 Items)
    // =====================================================================
    201 to com.example.R.drawable.img_chicken_native,          // មាន់ស្រែ (Native Khmer Free-Range Chicken)
    202 to com.example.R.drawable.img_pork_lean,               // សាច់ជ្រូកស្រែ សាច់សុទ្ធ (Local Pork Lean Meat)
    203 to com.example.R.drawable.img_pork_belly,              // សាច់ជ្រូកស្រែ សាច់បីជាន់ (Local Pork Belly)
    204 to com.example.R.drawable.img_pork_ribs,               // សាច់ជ្រូកស្រែ ឆ្អឹងជំនី (Local Pork Spare Ribs)
    205 to com.example.R.drawable.img_chicken_long_thigh,       // ភ្លៅវែង (Chicken Long Thigh)
    206 to com.example.R.drawable.img_chicken_boneless_thigh,   // ភ្លៅវែងអត់ឆ្អឹង (Boneless Chicken Long Thigh)
    207 to com.example.R.drawable.img_chicken_split_thigh,      // ភ្លៅវែងពុះ (Split Chicken Long Thigh)
    208 to com.example.R.drawable.img_chicken_hip_bone,         // ដុំត្រគាកមានឆ្អឹង (Chicken Thigh Bone-In)
    209 to com.example.R.drawable.img_chicken_hip_backbone,     // ដុំត្រគាកពុះ ជាប់ឆ្អឹងខ្នង (Chicken Hip Cut)
    210 to com.example.R.drawable.img_chicken_boneless_hip,     // សាច់ត្រគាកសុទ្ធ (Boneless Chicken Thigh Meat)
    211 to com.example.R.drawable.img_chicken_drumstick,        // ភ្លៅខ្លី (Chicken Drumsticks)
    212 to com.example.R.drawable.img_chicken_feet,             // ជើងមាន់ (Chicken Paws / Feet)
    213 to com.example.R.drawable.img_chicken_whole_wings,      // ស្លាបវែង(1) (Whole Chicken Wings)
    214 to com.example.R.drawable.img_chicken_drumettes,        // គល់ស្លាប1 (Chicken Drumettes)
    215 to com.example.R.drawable.img_chicken_middle_wings,     // កណ្ដាលស្លាប1 (Chicken Wing Mid-Joints)
    216 to com.example.R.drawable.img_chicken_wings_tip,        // កណ្ដាលស្លាបជាប់ចុង (Chicken Wingettes with Tip)
    217 to com.example.R.drawable.img_chicken_wing_tips,        // ចុងស្លាប (Chicken Wing Tips)
    218 to com.example.R.drawable.img_chicken_breast,           // សាច់ទ្រូងមាន់ (Boneless Skinless Chicken Breast)
    219 to com.example.R.drawable.img_chicken_bones,            // ឆ្អឹងមាន់ (Chicken Soup Bones)
    220 to com.example.R.drawable.img_chicken_necks,            // កមាន់ (Chicken Necks)
    221 to com.example.R.drawable.img_chicken_gizzards,         // កោះមាន់ (Chicken Gizzards)
    222 to com.example.R.drawable.img_chicken_liver,            // ថ្លើមមាន់ (Chicken Liver)
    223 to com.example.R.drawable.img_chicken_hearts,           // បេះដូងមាន់ (Chicken Hearts)
    224 to com.example.R.drawable.img_chicken_skin,             // ស្បែកមាន់ (Chicken Skin)

    // =====================================================================
    // ៣. តម្លៃបន្លែ និងផ្លែឈើ (Vegetables, Fruits, Eggs - 39 Items)
    // =====================================================================
    301 to com.example.R.drawable.img_veg_baby_bokchoy,           // ស្ពៃចង្កឹះ (Baby Bok Choy)
    302 to com.example.R.drawable.img_veg_dwarf_pakchoy,          // ស្ពៃតឿ (Dwarf Bok Choy)
    303 to com.example.R.drawable.img_veg_green_mustard,          // ស្ពៃខៀវ (Green Mustard Greens)
    304 to com.example.R.drawable.img_veg_curly_mustard,          // ស្ពៃក្រញាញ់ (Curly Mustard Greens)
    305 to com.example.R.drawable.img_veg_choy_sum,               // ស្ពៃចិនស៊ុម (Chinese Choy Sum)
    306 to com.example.R.drawable.img_veg_spinach,                // ស្ពៃពួយឡេង (Fresh Spinach)
    307 to com.example.R.drawable.img_veg_chinese_kale,           // ខាត់ណាដើមប៉ោង (Kohlrabi / Stem Gai Lan)
    308 to com.example.R.drawable.img_veg_cucumber,               // ត្រសក់ (Fresh Cucumbers)
    309 to com.example.R.drawable.img_veg_wax_gourd,              // ត្រឡាច (Wax Gourd / Winter Melon)
    310 to com.example.R.drawable.img_veg_pumpkin,                // ល្ពៅ (Pumpkin)
    311 to com.example.R.drawable.img_veg_okra,                   // ពោតបារាំង (Okra / Lady Finger)
    312 to com.example.R.drawable.img_veg_limes,                  // ក្រូចឆ្មា (Fresh Limes)
    313 to com.example.R.drawable.img_veg_french_beans,           // សណ្ដែកបារាំង (French Green Beans)
    314 to com.example.R.drawable.img_veg_cauliflower,            // ផ្កាខាត់ណាលឿង (Yellow Cauliflower)
    315 to com.example.R.drawable.img_veg_lettuce_khmer,          // សាឡាត់ខ្មែរ (Khmer Local Lettuce)
    316 to com.example.R.drawable.img_veg_crisp_lettuce,          // សាឡាត់ស្រួយ (Crispy Iceberg / Romaine Lettuce)
    317 to com.example.R.drawable.img_veg_water_spinach,          // ត្រកួនចិន (Chinese Water Morning Glory)
    318 to com.example.R.drawable.img_veg_chili_green,            // ម្ទេសដៃនាងខៀវ (Green Finger Chili)
    319 to com.example.R.drawable.img_veg_chili_red,              // ម្ទេសដៃនាងក្រហម (Red Finger Chili)
    320 to com.example.R.drawable.img_veg_cherry_tomato_yellow,   // ប៉េងប៉ោះឈើរី លឿង (Yellow Cherry Tomatoes)
    321 to com.example.R.drawable.img_veg_cherry_tomato_red,      // ប៉េងប៉ោះឈើរី ក្រហម (Red Cherry Tomatoes)
    322 to com.example.R.drawable.img_veg_cabbage_mondulkiri,     // ស្ពៃក្តោប (មណ្ឌលគិរី) (Mondulkiri Cabbage)
    323 to com.example.R.drawable.img_veg_napa_cabbage,           // ស្ពៃបូកគោ (មណ្ឌលគិរី) (Mondulkiri Napa Cabbage)
    324 to com.example.R.drawable.img_veg_sweet_potato,           // ដំឡូងជ្វា (មណ្ឌលគិរី) (Mondulkiri Sweet Potatoes)
    325 to com.example.R.drawable.img_veg_potato,                 // ដំឡូងបារាំង (មណ្ឌលគិរី) (Mondulkiri Fresh Potatoes)
    326 to com.example.R.drawable.img_veg_onion,                  // ខ្ទឹមបារាំង (មណ្ឌលគិរី) (Mondulkiri Onions)
    327 to com.example.R.drawable.img_veg_shallots,               // ខ្ទឹមក្រហម (មណ្ឌលគិរី) (Mondulkiri Shallots)
    328 to com.example.R.drawable.img_veg_garlic,                 // ខ្ទឹមស (មណ្ឌលគិរី) (Mondulkiri Garlic)
    329 to com.example.R.drawable.img_veg_radish,                 // មើមឃោស (មណ្ឌលគិរី) (Mondulkiri Beetroot / Radish)
    330 to com.example.R.drawable.img_veg_carrot,                 // ការ៉ុត (មណ្ឌលគិរី) (Mondulkiri Fresh Carrots)
    331 to com.example.R.drawable.img_fruit_passion_fruit,        // ផ្លែផាសិន (មណ្ឌលគិរី) (Mondulkiri Passion Fruit)
    332 to com.example.R.drawable.img_fruit_avocado,              // ផ្លែប័រ (មណ្ឌលគិរី) (Mondulkiri Fresh Avocados)
    333 to com.example.R.drawable.img_fruit_watermelon_red,       // ផ្លែឪឡឹកក្រហម (Red Seedless Watermelon)
    334 to com.example.R.drawable.img_fruit_watermelon_yellow,    // ផ្លែឪឡឹកលឿង (Yellow Sweet Watermelon)
    335 to com.example.R.drawable.img_fruit_dragon_fruit,         // ផ្លែស្រកានាគ (Dragon Fruit)
    336 to com.example.R.drawable.img_fruit_sweet_melon,          // ផ្លែត្រសក់ផ្អែម ផ្ទះសំណាញ់ (Net-House Sweet Cantaloupe)
    337 to com.example.R.drawable.img_duck_eggs,                  // ពងទា (Fresh Duck Eggs)
    338 to com.example.R.drawable.img_chicken_eggs,               // ពងមាន់កសិកម្ម (Fresh Farm Chicken Eggs)
    339 to com.example.R.drawable.img_veg_bitter_melon,           // ម្រះ (Bitter Gourd / Bitter Melon)

    // =====================================================================
    // ៤. តម្លៃអង្ករប្រណិត (Fragrant & Specialty Rice - 11 Items)
    // =====================================================================
    401 to com.example.R.drawable.img_rice_jasmine_premium,   // អង្ករផ្កាម្លិះប្រណីត (25kg)
    402 to com.example.R.drawable.img_rice_phka_rumduol,      // អង្ករផ្ការំដួលមាស (20kg)
    403 to com.example.R.drawable.img_rice_phka_rumduol,      // អង្ករផ្ការំដួល (10kg)
    404 to com.example.R.drawable.img_rice_white_5kg,         // អង្ករសធម្មជាតិ ៥គក
    405 to com.example.R.drawable.img_rice_sen_kra_ob,        // អង្ករសែនក្រអូប (20kg)
    406 to com.example.R.drawable.img_rice_sen_kra_ob,        // អង្ករសែនក្រអូប (10kg)
    407 to com.example.R.drawable.img_rice_battambang,        // អង្ករស្រែបាត់ដំបង
    408 to com.example.R.drawable.img_rice_brown_healthy,     // អង្ករសម្រូបសុខភាព
    409 to com.example.R.drawable.img_rice_red_organic,       // អង្ករក្រហមសរីរាង្គ
    410 to com.example.R.drawable.img_rice_black_sticky,      // អង្ករដំណើបខ្មៅប្រណីត
    411 to com.example.R.drawable.img_rice_sticky_khmer,      // អង្ករដំណើបខ្មែរផ្កាខ្ញី

    // =====================================================================
    // ៥. តម្លៃគ្រឿងទេស (Seasoning & Groceries - 56 Items)
    // =====================================================================
    501 to com.example.R.drawable.img_ing_fish_sauce_blue_lobster,     // ទឹកត្រីរូបមេដូងដៃខៀវ 750ml
    502 to com.example.R.drawable.img_ing_fish_sauce_three_fish,       // ទឹកត្រីដូងហេងសញ្ញាត្រីសមុទ្រ3 730ml
    503 to com.example.R.drawable.img_ing_soy_sauce_earth_yellow,      // ទឹកស៊ីអ៊ីវផែនដី (ផ្លាកលឿង) 500ml
    504 to com.example.R.drawable.img_ing_soy_sauce_earth_red,         // ទឹកស៊ីអ៊ីវសញ្ញាផែនដី (ផ្លាកក្រហម) 500ml
    505 to com.example.R.drawable.img_ing_fish_sauce_big_ship_large,    // ទឹកត្រីពិសេសសញ្ញាកប៉ាល់ធំ 650ml
    506 to null,                                                       // ទឹកត្រីពិសេសសញ្ញាផែនដី 750ml -> Paste: com.example.R.drawable.your_image
    507 to com.example.R.drawable.img_ing_oyster_sauce_earth,          // ទឹកប្រេងខ្យងពិសេសសញ្ញាផែនដី 700ml
    508 to com.example.R.drawable.img_ing_natural_fine_salt,           // អំបិលម៉ត់ធម្មជាតិ 1000ml
    509 to null,                                                       // ទឹកស៊ីអ៊ីវ ហ្គោលឌិនឡូ-ដបថ្ម 500ml -> Paste: com.example.R.drawable.your_image
    510 to null,                                                       // ទឹកស៊ីអ៊ីវពិសេស-ដបថ្ម 750ml -> Paste: com.example.R.drawable.your_image
    511 to com.example.R.drawable.img_ing_soy_sauce_seafood,           // ទឹកស៊ីអ៊ីវពិសេសសំរាប់គ្រឿងសមុទ្រ-ដបថ្ម 450ml
    512 to null,                                                       // ទឹកប្រេងខ្យងពិសេស-ដបថ្ម 700ml -> Paste: com.example.R.drawable.your_image
    513 to com.example.R.drawable.img_ing_fish_sauce_big_ship_small,    // ទឹកត្រីពិសេសសញ្ញាកប៉ាល់ធំ 650ml (ល្មម/តូច)
    514 to com.example.R.drawable.img_ing_noodles_thick_frozen,        // មីស្វាកក សរសៃធំ
    515 to com.example.R.drawable.img_ing_noodles_yellow_thin,         // មីស្វាលឿង សរសៃតូច
    516 to com.example.R.drawable.img_ing_msg_ajinomoto_small,         // ប៊ីចេងអាជីណូម៉ូតូ (តូច)
    517 to com.example.R.drawable.img_ing_msg_large,                   // ប៊ីចេងចានទ្រទឹក (ធំ)
    518 to com.example.R.drawable.img_ing_fermented_soy_sauce,         // ទឹកសៀង
    519 to com.example.R.drawable.img_ing_vinegar_banana_yellow,       // ទឹកខ្មេះចេក (លឿង)
    520 to com.example.R.drawable.img_ing_vinegar_banana_white,        // ទឹកខ្មេះចេក (ស)
    521 to com.example.R.drawable.img_ing_palm_sugar_can_small,        // ស្ករត្នោតកំប៉ុង (តូច)
    522 to com.example.R.drawable.img_ing_palm_sugar_can_large,        // ស្ករត្នោតកំប៉ុង (ធំ)
    523 to com.example.R.drawable.img_ing_palm_sugar_pack_large,       // ស្ករត្នោតកញ្ចប់ (ធំ)
    524 to com.example.R.drawable.img_ing_palm_sugar_pack_small,       // ស្ករត្នោតកញ្ចប់ (តូច)
    525 to com.example.R.drawable.img_ing_rice_bran_oil_small,         // ប្រេងកន្ធក់ (តូច)
    526 to com.example.R.drawable.img_ing_rice_bran_oil_large,         // ប្រេងកន្ធក់ (ធំ)
    527 to com.example.R.drawable.img_ing_corn_oil_sokha,              // ប្រេងពោត សុខៈ (ធំ)
    528 to com.example.R.drawable.img_ing_rice_bran_oil_blue,          // ប្រេងកន្ធក់ដបខៀវ (ធំ)
    529 to com.example.R.drawable.img_ing_himalayan_pink_salt,         // អំបិលផ្កាឈូកហិមាល័យ
    530 to com.example.R.drawable.img_ing_soup_powder_chicken_large,   // ម្សៅស៊ុបមាន់ (ធំ)
    531 to com.example.R.drawable.img_ing_soup_powder_chicken_small,   // ម្សៅស៊ុបមាន់ (តូច)
    532 to com.example.R.drawable.img_ing_soup_powder_gold,            // ម្សៅស៊ុបសញ្ញាមាស
    533 to com.example.R.drawable.img_ing_knorr_chicken_small,         // ម្សៅស៊ុបខ្នររសជាតិមាន់ (តូច)
    534 to com.example.R.drawable.img_ing_knorr_chicken_large,         // ម្សៅស៊ុបខ្នររសជាតិមាន់ (ធំ)
    535 to com.example.R.drawable.img_ing_white_sugar_khmer,           // ស្ករសរខ្មែរ (ធំ)
    536 to com.example.R.drawable.img_ing_sweet_soybeans,              // សណ្ដែកសៀងផ្អែម
    537 to com.example.R.drawable.img_ing_chinese_chives,              // ជីឆាយ
    538 to com.example.R.drawable.img_ing_chili_sauce_camfood,         // ទឹកម្ទេសខេមហ្វូត
    539 to com.example.R.drawable.img_ing_laundry_detergent_purple,    // សាប៊ូបោកដបស្វាយ
    540 to com.example.R.drawable.img_ing_vermicelli_glass,            // មីសួរសញ្ញាកែវ
    541 to com.example.R.drawable.img_ing_curry_paste_seafood,         // ការីធម្មជាតិរសជាតិសមុទ្រ
    542 to com.example.R.drawable.img_ing_coconut_cream,               // ខ្ទិះដូង
    543 to com.example.R.drawable.img_ing_sugar_dral,                  // ស្ករសរឌីរ៉ាល់
    544 to com.example.R.drawable.img_ing_noodle_omami_ribs,           // ឆ្អឹងជំនីជ្រូក អូម៉ាមី
    545 to com.example.R.drawable.img_ing_noodle_omami_crab,           // មីអូម៉ាមី រសជាតិក្ដាម
    546 to com.example.R.drawable.img_ing_noodle_omami_beef,           // មីអូម៉ាមី រសជាតិសាច់គោ
    547 to com.example.R.drawable.img_ing_noodle_spicy_black,          // មីគោក រសជាតិហឹរខ្មៅ
    548 to null,                                                       // មីគោក រសជាតិការី
    549 to com.example.R.drawable.img_ing_noodle_spicy_hot,            // មីគោក រសជាតិហឹរ
    550 to com.example.R.drawable.img_ing_noodle_cream_cheese,         // មីគោក រស់ជាតិគ្រីមឈីស
    551 to com.example.R.drawable.img_ing_noodle_chicken_cheese,       // មីគោក សាច់មាន់ឈីស
    552 to com.example.R.drawable.img_ing_noodle_cheese,               // មីគោក រសជាតិឈីស
    553 to com.example.R.drawable.img_ing_noodle_jajang,               // មីគោក រសជាតិ J JaJang
    554 to com.example.R.drawable.img_ing_noodle_original_black,       // មីគោក រសជាតិដើមខ្មៅ
    555 to com.example.R.drawable.img_ing_noodle_indomie_original,     // មីគោក Indomie រសជាតិដើម
    556 to com.example.R.drawable.img_ing_noodle_indomie_spicy          // មីគោក Indomie រសជាតិហឹរ
  )

  /**
   * Helper function to get the picture for a product.
   * Checks [ProductImageSlots.slots] first, then [product.imageRes], then [product.customImageRes].
   * Returns null if no picture has been pasted yet (empty slot).
   */
  fun getPicture(product: FoodProduct): Int? {
    return slots[product.id] ?: product.imageRes ?: product.customImageRes
  }
}
