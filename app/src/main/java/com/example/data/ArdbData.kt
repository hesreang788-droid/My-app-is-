package com.example.data

import com.example.R
import com.example.model.AgriBusinessProject
import com.example.model.AgriTechnicalDoc
import com.example.model.ArdbBranch
import com.example.model.CommodityItem
import com.example.model.FoodCategory
import com.example.model.FoodProduct
import com.example.model.PestDiseaseItem
import com.example.model.PriceCategory

object ArdbData {

  // Shop Metadata from Price List Document
  const val SHOP_NAME = "បន្លែខ្មែរសុវត្ថិភាព"
  const val SHOP_ADDRESS = "បុរីមានភ្នំពេញ ផ្ទះលេខ 1A ផ្លូវ 209 សង្កាត់ច្រាំងចំរេះ1 ខណ្ឌឫស្សីកែវ រាជធានីភ្នំពេញ"
  const val SHOP_PHONES = "096 723 456 / 092 111 456 / 086 555 836"
  const val SHOP_NOTE = "សម្រាប់លក់នៅក្នុងហាង (Safe Produce & Quality Guaranteed)"

  // Complete Shop Product Catalog (144 Items requested by user)
  val foodProducts: List<FoodProduct> = listOf(
    // ==========================================
    // ១. តម្លៃសាច់គោខ្មែរ (Khmer Fresh Beef - 18 Items)
    // ==========================================
    FoodProduct(
      id = 101,
      nameKhmer = "សាច់ស្មាមុខ (សាច់គោ)",
      nameEnglish = "Front shoulder cut (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 54500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់ស្មាមុខគោស្រស់ សាច់ទន់សរសៃល្អ ឆ្ងាញ់សម្រាប់ខ ស្ងោរ ឬឡុកឡាក់។"
    ),
    FoodProduct(
      id = 102,
      nameKhmer = "ឆ្អឹងជំនី (សាច់គោ)",
      nameEnglish = "Ribs (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 24500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "ឆ្អឹងជំនីគោស្រស់ សាច់ជាប់ឆ្អឹងផ្អែម សម្រាប់ធ្វើស៊ុប ស្ងោរ ឬអាំង។"
    ),
    FoodProduct(
      id = 103,
      nameKhmer = "ចំឡកក្រៅជាប់ខ្លាញ់ (សាច់គោ)",
      nameEnglish = "Outer tenderloin / Striploin with fat (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 64000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់ចំឡកក្រៅជាប់ខ្លាញ់ ស្រទាប់ខ្លាញ់ស្ដើង ឈ្ងុយទន់ សម្រាប់អាំងស្តេក ឬសាច់អាំង។"
    ),
    FoodProduct(
      id = 104,
      nameKhmer = "ចំឡកក្នុង (សាច់គោ)",
      nameEnglish = "Tenderloin inside (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 67000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់ចំឡកក្នុងទន់បំផុត សាច់ក្រហមសុទ្ធ គ្មានខ្លាញ់ ល្អឥតខ្ចោះសម្រាប់ឡុកឡាក់។"
    ),
    FoodProduct(
      id = 105,
      nameKhmer = "សច់ភ្លៅ (សាច់គោ)",
      nameEnglish = "Thigh / Round cut (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 59100,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់ភ្លៅគោសុទ្ធ ណែនសាច់ សម្រាប់ចៀន ឆា ឬធ្វើងៀតគោ។"
    ),
    FoodProduct(
      id = 106,
      nameKhmer = "បាងមុខ (សាច់គោ)",
      nameEnglish = "Brisket / Chuck (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 34500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់បាងមុខគោ សម្រាប់ស្ងោរស៊ុបគុយទាវ ឬខ។"
    ),
    FoodProduct(
      id = 107,
      nameKhmer = "សាច់ក្បាលពោះខាងមុខ (សាច់គោ)",
      nameEnglish = "Front flank / Belly cut (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 34500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់ក្បាលពោះខាងមុខ មានសរសៃស្វិតទន់ល្មម សម្រាប់ធ្វើសម្លការី ឬស៊ុប។"
    ),
    FoodProduct(
      id = 108,
      nameKhmer = "សាច់បូក (សាច់គោ)",
      nameEnglish = "Hump meat (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 74000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់បូកគោពិសេស មានខ្លាញ់គជ់រាយទន់ផ្អែម សម្រាប់អាំង ឬញ៉ាំទឹកប្រហុក។"
    ),
    FoodProduct(
      id = 109,
      nameKhmer = "សាច់កំភួនមុខក្រោយ (សាច់គោ)",
      nameEnglish = "Forequarter & Hindquarter shank (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 59100,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់កំភួនមុខក្រោយ សាច់សុទ្ធគ្មានខ្លាញ់ សម្រាប់ឆាខ្ញី ឬឆាក្តៅ។"
    ),
    FoodProduct(
      id = 110,
      nameKhmer = "សាច់បីជាន់ (សាច់គោ)",
      nameEnglish = "Three-layer beef / Beef belly cut",
      category = FoodCategory.BEEF,
      priceKhr = 42000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់បីជាន់គោ ស្រទាប់ខ្លាញ់និងសាច់ស្មើល្អ សម្រាប់ស៊ុប និងសាច់អាំង។"
    ),
    FoodProduct(
      id = 111,
      nameKhmer = "សាច់ជាប់ខ្លាញ់ (សាច់គោ)",
      nameEnglish = "Beef with fat / Marbled cut",
      category = FoodCategory.BEEF,
      priceKhr = 59100,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សាច់គោជាប់ខ្លាញ់ រសជាតិឈ្ងុយទន់ សម្រាប់អាំង និងឆាគ្រឿង។"
    ),
    FoodProduct(
      id = 112,
      nameKhmer = "សសៃកែង (សាច់គោ)",
      nameEnglish = "Heel tendon / Tendon cut (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 44500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "សសៃកែងគោស្រួយទន់ សំបូរខូឡាជែន សម្រាប់ស្ងោរស៊ុប និងខ។"
    ),
    FoodProduct(
      id = 113,
      nameKhmer = "ជើងនិង ឆ្អឹង (សាច់គោ)",
      nameEnglish = "Leg & bone (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 7500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "ជើងនិងឆ្អឹងគោស្ងោរទឹករម្ងាស់ស៊ុប ផ្អែមខាប់ឈ្ងុយឆ្ងាញ់។"
    ),
    FoodProduct(
      id = 114,
      nameKhmer = "គ្រឿងក្នុង (សាច់គោ)",
      nameEnglish = "Beef offal / Tripe & organs",
      category = FoodCategory.BEEF,
      priceKhr = 15000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "គ្រឿងក្នុងគោស្រស់ លាងសម្អាតមានអនាម័យ សម្រាប់សម្លការី ឬស្ងោរជ្រក់។"
    ),
    FoodProduct(
      id = 115,
      nameKhmer = "កន្ទុយគោ (សាច់គោ)",
      nameEnglish = "Oxtail (Beef)",
      category = FoodCategory.BEEF,
      priceKhr = 24600,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានគោខ្មែរធម្មជាតិ",
      descriptionKhmer = "កន្ទុយគោស្រស់ស្អាត សម្រាប់ធ្វើស៊ុបកន្ទុយគោប៉ូវកម្លាំង។"
    ),
    FoodProduct(
      id = 116,
      nameKhmer = "ប្រហិតសាច់គោ (សាច់គោ)",
      nameEnglish = "Beef meatballs",
      category = FoodCategory.BEEF,
      priceKhr = 39400,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "សិប្បកម្មកែច្នៃសាច់គោខ្មែរ",
      descriptionKhmer = "ប្រហិតសាច់គោសុទ្ធ ស្រួយស្វិតឆ្ងាញ់ គ្មានលាយម្សៅបូរ៉ាក់។"
    ),
    FoodProduct(
      id = 117,
      nameKhmer = "សាច់គោប្រឡាក់ស្ទេក (សាច់គោ)",
      nameEnglish = "Marinated beef steak slices",
      category = FoodCategory.BEEF,
      priceKhr = 64000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "សិប្បកម្មកែច្នៃសាច់គោខ្មែរ",
      descriptionKhmer = "សាច់គោប្រឡាក់គ្រឿងខ្មែរហាលស្ទេក ក្លិនឈ្ងុយដិតស្រួយឆ្ងាញ់។"
    ),
    FoodProduct(
      id = 118,
      nameKhmer = "សាប់ក្រកគោ (សាច់គោ)",
      nameEnglish = "Beef sausage",
      category = FoodCategory.BEEF,
      priceKhr = 35000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "សិប្បកម្មកែច្នៃសាច់គោខ្មែរ",
      descriptionKhmer = "សាប់ក្រកគោរសជាតិជូរអែមប្រពៃណី អាំងឬចៀនឈ្ងុយឆ្ងាញ់។"
    ),

    // ==========================================
    // ២. តម្លៃសាច់ជ្រូកស្រុក និងមាន់កសិកម្ម (Pork & Chicken - 24 Items)
    // ==========================================
    FoodProduct(
      id = 201,
      nameKhmer = "មាន់ស្រែ (Native chicken)",
      nameEnglish = "Native Khmer Free-Range Chicken",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 30000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "សហគមន៍ចិញ្ចឹមមាន់ស្រែ",
      descriptionKhmer = "មាន់ស្រែចិញ្ចឹមធម្មជាតិ សាច់ស្វិតផ្អែម គ្មានសារធាតុគីមី។"
    ),
    FoodProduct(
      id = 202,
      nameKhmer = "សាច់ជ្រូកស្រែ សាច់សុទ្ធ (Pork)",
      nameEnglish = "Local Pork Lean Meat",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 27600,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានជ្រូកស្រុកស្តង់ដារ",
      descriptionKhmer = "សាច់ជ្រូកស្រែសាច់សុទ្ធ គ្មានជាតិគីមី សម្រាប់ឆា ស្ល ឬធ្វើប្រហិត។"
    ),
    FoodProduct(
      id = 203,
      nameKhmer = "សាច់ជ្រូកស្រែ សាច់បីជាន់ (Pork bellyk)",
      nameEnglish = "Local Pork Belly (3-Layer)",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 27600,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានជ្រូកស្រុកស្តង់ដារ",
      descriptionKhmer = "សាច់ជ្រូកបីជាន់ស្រទាប់ស្អាត ខ្លាញ់តិចសាច់ណែន សម្រាប់ខ ឬបំពង។"
    ),
    FoodProduct(
      id = 204,
      nameKhmer = "សាច់ជ្រូកស្រែ ឆ្អឹងជំនី (Pork ribs)",
      nameEnglish = "Local Pork Spare Ribs",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 27600,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានជ្រូកស្រុកស្តង់ដារ",
      descriptionKhmer = "ឆ្អឹងជំនីជ្រូកស្រែ សាច់ជាប់ឆ្អឹងស្រួយផ្អែម សម្រាប់ចៀន ស្ងោរ ឬខ។"
    ),
    FoodProduct(
      id = 205,
      nameKhmer = "ភ្លៅវែង (Long thigh)",
      nameEnglish = "Chicken Long Thigh / Leg Quarter",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 10800,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ភ្លៅមាន់វែងស្រស់ ណែនសាច់ សម្រាប់ចៀន អាំង ឬសម្លការី។"
    ),
    FoodProduct(
      id = 206,
      nameKhmer = "ភ្លៅវែងអត់ឆ្អឹង (Long thigh bonless)",
      nameEnglish = "Boneless Chicken Long Thigh",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 16200,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ភ្លៅមាន់វែងដោះឆ្អឹងរួចរាល់ ងាយស្រួលធ្វើម្ហូប និងអាំងស្តេក។"
    ),
    FoodProduct(
      id = 207,
      nameKhmer = "ភ្លៅវែងពុះ (Long thigh)",
      nameEnglish = "Split Chicken Long Thigh",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 9600,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ភ្លៅមាន់វែងពុះជាចំណែកៗ ងាយស្រួលចម្អិន។"
    ),
    FoodProduct(
      id = 208,
      nameKhmer = "ដុំត្រគៀកមានឆ្អឹង (Hip)",
      nameEnglish = "Chicken Thigh Bone-In (Hip)",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 9600,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ដុំត្រគៀកមាន់ជាប់ឆ្អឹង សាច់ទន់មានជាតិខ្លាញ់តិចៗ។"
    ),
    FoodProduct(
      id = 209,
      nameKhmer = "ដុំត្រគៀកពុះ ជាប់ឆ្អឹងខ្នង (Hip)",
      nameEnglish = "Chicken Hip Cut (Backbone Attached)",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 9000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ដុំត្រគៀកមាន់ពុះជាប់ឆ្អឹងខ្នង សម្រាប់ស្ងោរស៊ុប និងស្ល។"
    ),
    FoodProduct(
      id = 210,
      nameKhmer = "សាច់ត្រគៀកសុទ្ធ (Hip Boneless)",
      nameEnglish = "Boneless Chicken Thigh Meat",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 11400,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "សាច់ត្រគៀកមាន់សុទ្ធគ្មានឆ្អឹង សាច់ទន់ juicy សម្រាប់ឆា និងបំពង។"
    ),
    FoodProduct(
      id = 211,
      nameKhmer = "ភ្លៅខ្លី (Drum Stick)",
      nameEnglish = "Chicken Drumsticks",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 14400,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ភ្លៅមាន់ខ្លីមូលស្អាត សម្រាប់បំពងស្រួយ ឬអាំងទឹកឃ្មុំ។"
    ),
    FoodProduct(
      id = 212,
      nameKhmer = "ជើងមាន់ (legs)",
      nameEnglish = "Chicken Paws / Feet",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 10200,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ជើងមាន់ស្អាត សំបូរខូឡាជែន សម្រាប់ញាំជើងមាន់ ឬស្ងោរជ្រក់។"
    ),
    FoodProduct(
      id = 213,
      nameKhmer = "ស្លាបវែង(1) (Long Wing)",
      nameEnglish = "Whole Chicken Wings",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 15000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ស្លាបមាន់វែងពេញលេញ សម្រាប់អាំង ឬបំពងទឹកត្រី។"
    ),
    FoodProduct(
      id = 214,
      nameKhmer = "គល់ស្លាប1 (Drumette1)",
      nameEnglish = "Chicken Drumettes",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 13200,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "គល់ស្លាបមាន់សាច់ណែន សម្រាប់ចៀន ឬបំពងម្សៅ។"
    ),
    FoodProduct(
      id = 215,
      nameKhmer = "កណ្តាលស្លាប1 (Middle Wing1)",
      nameEnglish = "Chicken Wing Mid-Joints",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 22200,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "កណ្តាលស្លាបមាន់ពិសេស ស្បែកស្រួយសាច់ទន់ ឆ្ងាញ់បំផុតសម្រាប់អាំង។"
    ),
    FoodProduct(
      id = 216,
      nameKhmer = "កណ្តាលស្លាបជាប់ចុង",
      nameEnglish = "Chicken Wingettes with Tip",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 21600,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "កណ្តាលស្លាបមាន់ជាប់ចុង សម្រាប់អាំង ឬបំពងទឹកឃ្មុំ។"
    ),
    FoodProduct(
      id = 217,
      nameKhmer = "ចុងស្លាប (Tip)",
      nameEnglish = "Chicken Wing Tips",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 7800,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ចុងស្លាបមាន់សម្រាប់ស្ងោរទឹករម្ងាស់ស៊ុប ឬបំពងក្រៀម។"
    ),
    FoodProduct(
      id = 218,
      nameKhmer = "សាច់ទ្រូងមាន់ (Chicken Breast)",
      nameEnglish = "Boneless Skinless Chicken Breast",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 11400,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "សាច់ទ្រូងមាន់សុទ្ធ ប្រូតេអ៊ីនខ្ពស់ គ្មានខ្លាញ់ ល្អសម្រាប់សុខភាព។"
    ),
    FoodProduct(
      id = 219,
      nameKhmer = "ឆ្អឹងមាន់ (Chicken Bone)",
      nameEnglish = "Chicken Soup Bones / Carcass",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 4200,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ឆ្អឹងមាន់សម្រាប់ស្ងោរទឹករម្ងាស់ស៊ុបគុយទាវ ផ្អែមឈ្ងុយ។"
    ),
    FoodProduct(
      id = 220,
      nameKhmer = "កមាន់",
      nameEnglish = "Chicken Necks",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 4200,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "កមាន់ស្អាត សម្រាប់ស្ងោរស៊ុប ឬខ។"
    ),
    FoodProduct(
      id = 221,
      nameKhmer = "កោះមាន់ (Gizzard)",
      nameEnglish = "Chicken Gizzards",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 11400,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "កោះមាន់ស្រស់ ស្រួយស្វិត សម្រាប់ឆាខ្ញី ឬឆាម្ទេស។"
    ),
    FoodProduct(
      id = 222,
      nameKhmer = "ថ្លើមមាន់ (Liver)",
      nameEnglish = "Chicken Liver",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 6000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ថ្លើមមាន់ស្រស់ សំបូរជាតិដែក សម្រាប់ឆាប្រេងខ្យង ឬស្ល។"
    ),
    FoodProduct(
      id = 223,
      nameKhmer = "បេះដូងមាន់ (Chicken Heart)",
      nameEnglish = "Chicken Hearts",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 6600,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "បេះដូងមាន់ស្រស់ ស្វិតឆ្ងាញ់ សម្រាប់ឆា ឬអាំងចង្កាក់។"
    ),
    FoodProduct(
      id = 224,
      nameKhmer = "ស្បែកមាន់ (Skin)",
      nameEnglish = "Chicken Skin",
      category = FoodCategory.POULTRY_PORK,
      priceKhr = 7200,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ស្បែកមាន់សម្រាប់បំពងស្រួយ ឬចម្រាញ់ប្រេងមាន់។"
    ),

    // ==========================================
    // ៣. តម្លៃបន្លែ និងផ្លែឈើ (Vegetables, Fruits, Eggs - 38 Items)
    // ==========================================
    FoodProduct(
      id = 301,
      nameKhmer = "ស្ពៃចង្កឺះ",
      nameEnglish = "Baby Bok Choy / Shanghai Cabbage",
      category = FoodCategory.VEGETABLE,
      priceKhr = 5500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ស្ពៃចង្កឺះស្រស់បៃតង ដើមស្រួយ ឆាប្រេងខ្យង ឬស្លស៊ុប។"
    ),
    FoodProduct(
      id = 302,
      nameKhmer = "ស្ពៃតឿ",
      nameEnglish = "Dwarf Bok Choy",
      category = FoodCategory.VEGETABLE,
      priceKhr = 5500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ស្ពៃតឿស្លឹកខ្ចី ដើមស្រួយ សម្រាប់ឆា និងស៊ុប។"
    ),
    FoodProduct(
      id = 303,
      nameKhmer = "ស្ពៃខ្មៅ",
      nameEnglish = "Mustard Greens (Black)",
      category = FoodCategory.VEGETABLE,
      priceKhr = 5500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ស្ពៃខ្មៅស្រស់ សម្រាប់ធ្វើជ្រក់ ឬស្លម្ជូរ។"
    ),
    FoodProduct(
      id = 304,
      nameKhmer = "ស្ពៃក្រញ៉ាញ",
      nameEnglish = "Curly Mustard Greens",
      category = FoodCategory.VEGETABLE,
      priceKhr = 5500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ស្ពៃក្រញ៉ាញស្រស់ សម្រាប់ស្លស្រឡក់ និងស៊ុប។"
    ),
    FoodProduct(
      id = 305,
      nameKhmer = "ស្ពៃចិនស៊ុម",
      nameEnglish = "Chinese Choy Sum",
      category = FoodCategory.VEGETABLE,
      priceKhr = 7000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ស្ពៃចិនស៊ុមផ្កាលឿង ដើមផ្អែមស្រួយ សម្រាប់ឆាប្រេងខ្យង។"
    ),
    FoodProduct(
      id = 306,
      nameKhmer = "ស្ពៃពុយឡេង",
      nameEnglish = "Fresh Spinach (Puy Leng)",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ស្ពៃពុយឡេងសំបូរជាតិដែក និងវីតាមីន សម្រាប់ស៊ុបកុមារ។"
    ),
    FoodProduct(
      id = 307,
      nameKhmer = "ខាត់ណាដើមប៉ោង",
      nameEnglish = "Kohlrabi / Stem Gai Lan",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ខាត់ណាដើមប៉ោងស្រួយផ្អែម សម្រាប់ឆាសាច់គោ។"
    ),
    FoodProduct(
      id = 308,
      nameKhmer = "ត្រសក់",
      nameEnglish = "Fresh Cucumbers",
      category = FoodCategory.VEGETABLE,
      priceKhr = 6000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ត្រសក់ស្រស់ស្រួយ ញ៉ាំផ្ទាប់បន្លែស្រស់ ឬធ្វើជ្រក់។"
    ),
    FoodProduct(
      id = 309,
      nameKhmer = "ត្រឡាច",
      nameEnglish = "Wax Gourd / Winter Melon",
      category = FoodCategory.VEGETABLE,
      priceKhr = 6000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ត្រឡាចស្រស់ សាច់ផ្អែម សម្រាប់ស្ងោរឆ្អឹងជំនីជ្រូក។"
    ),
    FoodProduct(
      id = 310,
      nameKhmer = "ល្ពៅ",
      nameEnglish = "Pumpkin",
      category = FoodCategory.VEGETABLE,
      priceKhr = 4000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ល្ពៅសាច់ស្វិតខ្ទិះ សម្រាប់ស្លកកូរ ឬធ្វើបង្អែមសង់ខ្យាល្ពៅ។"
    ),
    FoodProduct(
      id = 311,
      nameKhmer = "ពោតបារាំង",
      nameEnglish = "Okra / Lady Finger",
      category = FoodCategory.VEGETABLE,
      priceKhr = 7000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ពោតបារាំងស្រស់ខ្ចី សម្រាប់ស្ងោរផ្ទាប់ ឬស្លម្ជូរ។"
    ),
    FoodProduct(
      id = 312,
      nameKhmer = "ក្រូចឆ្មា",
      nameEnglish = "Fresh Limes",
      category = FoodCategory.VEGETABLE,
      priceKhr = 7000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ក្រូចឆ្មាទឹកច្រើន ក្លិនឈ្ងុយ គ្មានជាតិល្វីង។"
    ),
    FoodProduct(
      id = 313,
      nameKhmer = "សណ្ដែកបារាំង",
      nameEnglish = "French Green Beans",
      category = FoodCategory.VEGETABLE,
      priceKhr = 10000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "សណ្ដែកបារាំងដើមវែងស្រួយ សម្រាប់ឆាសាច់ជ្រូក ឬសាច់គោ។"
    ),
    FoodProduct(
      id = 314,
      nameKhmer = "ផ្កាខាត់ណាលឿង",
      nameEnglish = "Yellow Cauliflower",
      category = FoodCategory.VEGETABLE,
      priceKhr = 12000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ផ្កាខាត់ណាលឿងស្រួយផ្អែម សម្រាប់ឆា និងស៊ុប។"
    ),
    FoodProduct(
      id = 315,
      nameKhmer = "សាឡាត់ខ្មែរ",
      nameEnglish = "Khmer Local Lettuce",
      category = FoodCategory.VEGETABLE,
      priceKhr = 10000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "សាឡាត់ខ្មែរស្លឹកទន់ សម្រាប់ផ្ទាប់ឡុកឡាក់ និងនំបញ្ចុក។"
    ),
    FoodProduct(
      id = 316,
      nameKhmer = "សាឡាត់ស្រួយ",
      nameEnglish = "Crispy Iceberg / Romaine Lettuce",
      category = FoodCategory.VEGETABLE,
      priceKhr = 12000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "សាឡាត់ស្រួយស្រស់ ដាំតាមស្តង់ដារ CamGAP។"
    ),
    FoodProduct(
      id = 317,
      nameKhmer = "ត្រកួនចិន",
      nameEnglish = "Chinese Water Morning Glory",
      category = FoodCategory.VEGETABLE,
      priceKhr = 7000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ត្រកួនចិនដើមស្រួយ ឆាភ្លើងខ្លាំងប្រេងខ្យងឆ្ងាញ់ពិសេស។"
    ),
    FoodProduct(
      id = 318,
      nameKhmer = "ម្ទេសដៃនាងខៀវ",
      nameEnglish = "Green Finger Chili",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ម្ទេសដៃនាងខៀវស្រស់ ហឹរល្មមឈ្ងុយ សម្រាប់ឆា និងទឹកជ្រលក់។"
    ),
    FoodProduct(
      id = 319,
      nameKhmer = "ម្ទេសដៃនាងក្រហម",
      nameEnglish = "Red Finger Chili",
      category = FoodCategory.VEGETABLE,
      priceKhr = 10000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ម្ទេសដៃនាងក្រហមទុំ ពណ៌ស្អាត សម្រាប់ស្លការី និងទឹកត្រីបុក។"
    ),
    FoodProduct(
      id = 320,
      nameKhmer = "ប៉េងប៉ោះឈីរី លឿង",
      nameEnglish = "Yellow Cherry Tomatoes",
      category = FoodCategory.VEGETABLE,
      priceKhr = 14000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព មណ្ឌុលគីរី",
      descriptionKhmer = "ប៉េងប៉ោះឈីរីលឿងផ្អែមស្រួយ សំបូរវីតាមីន ញ៉ាំស្រស់។"
    ),
    FoodProduct(
      id = 321,
      nameKhmer = "ប៉េងប៉ោះឈីរី ក្រហម",
      nameEnglish = "Red Cherry Tomatoes",
      category = FoodCategory.VEGETABLE,
      priceKhr = 13000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព មណ្ឌុលគីរី",
      descriptionKhmer = "ប៉េងប៉ោះឈីរីក្រហមរលោង រសជាតិផ្អែមល្ហែម សំបូរ Lycopene។"
    ),
    FoodProduct(
      id = 322,
      nameKhmer = "ស្ពៃក្ដោប (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Cabbage",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ស្ពៃក្ដោបដាំលើដីខ្ពង់រាបមណ្ឌុលគីរី ស្លឹកណែនផ្អែមស្រួយ។"
    ),
    FoodProduct(
      id = 323,
      nameKhmer = "ស្ពៃបូកគោ (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Napa Cabbage",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ស្ពៃបូកគោស្រស់ សាច់ផ្អែម សម្រាប់ស៊ុប និងគីមឈី។"
    ),
    FoodProduct(
      id = 324,
      nameKhmer = "ដំឡូងជ្វា (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Sweet Potatoes",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ដំឡូងជ្វាមណ្ឌុលគីរី សាច់ទន់ផ្អែមឈ្ងុយ សម្រាប់ស្ងោរ ឬដុត។"
    ),
    FoodProduct(
      id = 325,
      nameKhmer = "ដំឡូងបារាំង (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Fresh Potatoes",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ដំឡូងបារាំងមណ្ឌុលគីរី សាច់ស្វិតខ្ទិះ សម្រាប់ស៊ុប ឬបំពង។"
    ),
    FoodProduct(
      id = 326,
      nameKhmer = "ខ្ទឹមបារាំង (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Onions",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ខ្ទឹមបារាំងមណ្ឌុលគីរី ផ្អែមស្រួយ សម្រាប់ឆា និងស៊ុប។"
    ),
    FoodProduct(
      id = 327,
      nameKhmer = "ខ្ទឹមក្រហម (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Shallots",
      category = FoodCategory.VEGETABLE,
      priceKhr = 14000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ខ្ទឹមក្រហមមណ្ឌុលគីរី ក្លិនឈ្ងុយខ្លាំង សម្រាប់បំពង និងស្ល។"
    ),
    FoodProduct(
      id = 328,
      nameKhmer = "ខ្ទឹមសរ (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Garlic",
      category = FoodCategory.VEGETABLE,
      priceKhr = 12000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ខ្ទឹមសរមណ្ឌុលគីរី ក្លិនឈ្ងុយប្រហើរ សម្រាប់បំពង និងប្រឡាក់សាច់។"
    ),
    FoodProduct(
      id = 329,
      nameKhmer = "មើមយេន (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Beetroot",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "មើមយេនពណ៌ក្រហមឆ្អៅ សម្រាប់ធ្វើភេសជ្ជៈសុខភាព និងស៊ុប។"
    ),
    FoodProduct(
      id = 330,
      nameKhmer = "ការ៉ុត (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Fresh Carrots",
      category = FoodCategory.VEGETABLE,
      priceKhr = 8500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ការ៉ុតមណ្ឌុលគីរី ស្រួយផ្អែម សំបូរ Beta-Carotene។"
    ),
    FoodProduct(
      id = 331,
      nameKhmer = "ផ្លែផាសិន (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Passion Fruit",
      category = FoodCategory.VEGETABLE,
      priceKhr = 12000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ផ្លែផាសិនជូរអែមឈ្ងុយប្រហើរ សម្រាប់ធ្វើទឹកក្រឡុកសុខភាព។"
    ),
    FoodProduct(
      id = 332,
      nameKhmer = "ផ្លែប័រ (មណ្ឌុលគីរី)",
      nameEnglish = "Mondulkiri Fresh Avocados",
      category = FoodCategory.VEGETABLE,
      priceKhr = 12000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានខ្ពង់រាប មណ្ឌុលគីរី",
      descriptionKhmer = "ផ្លែប័រមណ្ឌុលគីរី សាច់ខាប់ខ្ទិះ គ្មានជាតិសរសៃ ជំនួយសុខភាព។"
    ),
    FoodProduct(
      id = 333,
      nameKhmer = "ផ្លែឪឡឹកក្រហម",
      nameEnglish = "Red Seedless Watermelon",
      category = FoodCategory.VEGETABLE,
      priceKhr = 2500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានផ្លែឈើធម្មជាតិ",
      descriptionKhmer = "ផ្លែឪឡឹកក្រហមផ្អែមត្រជាក់ ជាតិទឹកច្រើន បំបាត់ការស្រេកទឹក។"
    ),
    FoodProduct(
      id = 334,
      nameKhmer = "ផ្លែឪឡឹកលឿង",
      nameEnglish = "Yellow Sweet Watermelon",
      category = FoodCategory.VEGETABLE,
      priceKhr = 3500,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានផ្លែឈើធម្មជាតិ",
      descriptionKhmer = "ផ្លែឪឡឹកសាច់លឿង ផ្អែមស្រួយឈ្ងុយប្លែក។"
    ),
    FoodProduct(
      id = 335,
      nameKhmer = "ផ្លែស្រកានាគ",
      nameEnglish = "Dragon Fruit (Red / White)",
      category = FoodCategory.VEGETABLE,
      priceKhr = 12000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានផ្លែឈើធម្មជាតិ",
      descriptionKhmer = "ផ្លែស្រកានាគសាច់ក្រហមផ្អែម សំបូរសារធាតុប្រឆាំងអុកស៊ីតកម្ម។"
    ),
    FoodProduct(
      id = 336,
      nameKhmer = "ផ្លែត្រសក់ផ្អែម ផ្ទះសំណាញ់",
      nameEnglish = "Net-House Sweet Cantaloupe / Melon",
      category = FoodCategory.VEGETABLE,
      priceKhr = 18000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានផ្ទះសំណាញ់ទំនើប",
      descriptionKhmer = "ត្រសក់ផ្អែមដាំក្នុងផ្ទះសំណាញ់ សាច់ស្រួយក្រអូបផ្អែមល្ហែម។"
    ),
    FoodProduct(
      id = 337,
      nameKhmer = "ពងទា",
      nameEnglish = "Fresh Duck Eggs",
      category = FoodCategory.VEGETABLE,
      priceKhr = 600,
      unit = "១ គ្រាប់",
      farmSourceKhmer = "កសិដ្ឋានចិញ្ចឹមទាធម្មជាតិ",
      descriptionKhmer = "ពងទាស្រស់ថ្មីប្រចាំថ្ងៃ ពងក្រហមធំ សម្រាប់ស្ងោរ ឬធ្វើពងទាខ។"
    ),
    FoodProduct(
      id = 338,
      nameKhmer = "ពងមាន់កសិកម្ម",
      nameEnglish = "Fresh Farm Chicken Eggs",
      category = FoodCategory.VEGETABLE,
      priceKhr = 600,
      unit = "១ គ្រាប់",
      farmSourceKhmer = "កសិដ្ឋានបក្សីស្តង់ដារ",
      descriptionKhmer = "ពងមាន់កសិកម្មស្រស់ មានអនាម័យខ្ពស់ ជីវជាតិពេញលេញ។"
    ),
    FoodProduct(
      id = 339,
      nameKhmer = "ម្រះ",
      nameEnglish = "Bitter Gourd / Bitter Melon",
      category = FoodCategory.VEGETABLE,
      priceKhr = 7000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ម្រះស្រស់ខ្ចី ជួយបញ្ចុះជាតិស្ករ សម្រាប់ស្ងោរញាត់សាច់ ឬឆាពងទា។"
    ),

    // ==========================================
    // ៤. តម្លៃអង្ករប្រណិត (Fragrant & Specialty Rice - 11 Items)
    // ==========================================
    FoodProduct(
      id = 401,
      nameKhmer = "អង្ករផ្កាម្លិះប្រណីត (25kg)",
      nameEnglish = "Premium Jasmine Rice (25kg Bag)",
      category = FoodCategory.RICE,
      priceKhr = 98400,
      unit = "បាវ ២៥ គក",
      farmSourceKhmer = "រោងម៉ាស៊ីនកិនស្រូវបាត់ដំបង",
      descriptionKhmer = "អង្ករផ្កាម្លិះលេខ១ គ្រាប់វែង ក្រអូបឈ្ងុយ បាយទន់ឆ្ងាញ់ជាប់ចិត្ត។"
    ),
    FoodProduct(
      id = 402,
      nameKhmer = "អង្ករផ្ការំដួលមាស (20kg)",
      nameEnglish = "Phka Rumduol Golden Jasmine Rice (20kg Bag)",
      category = FoodCategory.RICE,
      priceKhr = 86000,
      unit = "បាវ ២០ គក",
      farmSourceKhmer = "សហគមន៍កសិកម្មបាត់ដំបង",
      descriptionKhmer = "អង្ករផ្ការំដួលកម្ពុជាជាប់ចំណាត់ថ្នាក់លេខ១លើពិភពលោក ក្លិនក្រអូបឈ្ងុយធម្មជាតិ។"
    ),
    FoodProduct(
      id = 403,
      nameKhmer = "អង្ករផ្ការំដួល (10kg)",
      nameEnglish = "Phka Rumduol Jasmine Rice (10kg Bag)",
      category = FoodCategory.RICE,
      priceKhr = 45000,
      unit = "បាវ ១០ គក",
      farmSourceKhmer = "សហគមន៍កសិកម្មបាត់ដំបង",
      descriptionKhmer = "អង្ករផ្ការំដួលកញ្ចប់ ១០ គីឡូក្រាម ល្អឥតខ្ចោះសម្រាប់គ្រួសារ។"
    ),
    FoodProduct(
      id = 404,
      nameKhmer = "អង្ករសធម្មជាតិ ៥គក",
      nameEnglish = "Natural White Table Rice (5kg Bag)",
      category = FoodCategory.RICE,
      priceKhr = 22000,
      unit = "បាវ ៥ គក",
      farmSourceKhmer = "រោងម៉ាស៊ីនកិនស្រូវបាត់ដំបង",
      descriptionKhmer = "អង្ករសធម្មជាតិគ្រាប់ស្អាត បាយទន់ល្មម ងាយស្រួលយួរ និងរក្សាទុក។"
    ),
    FoodProduct(
      id = 405,
      nameKhmer = "អង្ករសែនក្រអូប (20kg)",
      nameEnglish = "Sen Kra Ob Fragrant Rice (20kg Bag)",
      category = FoodCategory.RICE,
      priceKhr = 82000,
      unit = "បាវ ២០ គក",
      farmSourceKhmer = "សហគមន៍កសិកម្មព្រះវិហារ",
      descriptionKhmer = "អង្ករសែនក្រអូប គ្រាប់រលោង បាយទន់ល្មម និងមានក្លិនក្រអូបប្រហើរ។"
    ),
    FoodProduct(
      id = 406,
      nameKhmer = "អង្ករសែនក្រអូប (10kg)",
      nameEnglish = "Sen Kra Ob Fragrant Rice (10kg Bag)",
      category = FoodCategory.RICE,
      priceKhr = 45000,
      unit = "បាវ ១០ គក",
      farmSourceKhmer = "សហគមន៍កសិកម្មព្រះវិហារ",
      descriptionKhmer = "អង្ករសែនក្រអូប បាវ ១០ គីឡូក្រាម គុណភាពនាំចេញ។"
    ),
    FoodProduct(
      id = 407,
      nameKhmer = "អង្ករស្រែបាត់ដំបង",
      nameEnglish = "Battambang Field Rice (10kg)",
      category = FoodCategory.RICE,
      priceKhr = 42000,
      unit = "បាវ ១០ គក",
      farmSourceKhmer = "សហគមន៍កសិកម្មខេត្តបាត់ដំបង",
      descriptionKhmer = "អង្ករស្រូវវស្សាដីជម្រៅខេត្តបាត់ដំបង បាយឆ្ងាញ់ធម្មជាតិពិតៗ។"
    ),
    FoodProduct(
      id = 408,
      nameKhmer = "អង្ករសម្រូបសុខភាព",
      nameEnglish = "Healthy Whole Grain Brown Rice (5kg)",
      category = FoodCategory.RICE,
      priceKhr = 26000,
      unit = "កញ្ចប់ ៥ គក",
      farmSourceKhmer = "កសិដ្ឋានកសិកម្មធម្មជាតិ",
      descriptionKhmer = "អង្ករសម្រូបសម្បូរជាតិកាកសរសៃ (Fiber) និងវីតាមីន B ជួយសុខភាព និងការពារជំងឺទឹកនោមផ្អែម។"
    ),
    FoodProduct(
      id = 409,
      nameKhmer = "អង្ករក្រហមសរីរាង្គ",
      nameEnglish = "Organic Red Heritage Rice (5kg)",
      category = FoodCategory.RICE,
      priceKhr = 28000,
      unit = "កញ្ចប់ ៥ គក",
      farmSourceKhmer = "សហគមន៍កសិកម្មសរីរាង្គកម្ពុជា",
      descriptionKhmer = "អង្ករក្រហមធម្មជាតិសុទ្ធ ១០០% សម្បូរអង់ទីអុកស៊ីដង់ និងជាតិដែកខ្ពស់។"
    ),
    FoodProduct(
      id = 410,
      nameKhmer = "អង្ករដំណើបខ្មៅប្រណីត",
      nameEnglish = "Premium Black Sticky Rice (5kg)",
      category = FoodCategory.RICE,
      priceKhr = 30000,
      unit = "កញ្ចប់ ៥ គក",
      farmSourceKhmer = "កសិដ្ឋានកសិកម្មធម្មជាតិ",
      descriptionKhmer = "អង្ករដំណើបខ្មៅគ្រាប់មូលស្អាត សម្រាប់ធ្វើបង្អែម សង់ខ្យា ឬបាយដំណើបឈ្ងុយឆ្ងាញ់។"
    ),
    FoodProduct(
      id = 411,
      nameKhmer = "អង្ករដំណើបខ្មែរផ្កាខ្ញី",
      nameEnglish = "Traditional Khmer Sticky Rice (5kg)",
      category = FoodCategory.RICE,
      priceKhr = 25000,
      unit = "កញ្ចប់ ៥ គក",
      farmSourceKhmer = "សហគមន៍កសិកម្មស្វាយរៀង",
      descriptionKhmer = "អង្ករដំណើបខ្មែរសុទ្ធ ស្អិតទន់ឈ្ងុយ សម្រាប់ធ្វើនំអន្សម នំបត់ និងបង្អែមប្រពៃណី។"
    ),

    // ==========================================
    // ៥. តម្លៃគ្រឿងទេស (Seasoning & Groceries - 56 Items)
    // ==========================================
    FoodProduct(
      id = 501,
      nameKhmer = "ទឹកត្រីរូបមេបង្កងខៀវចំណុះ 750ml",
      nameEnglish = "Blue Hand Coconut Fish Sauce 750ml",
      category = FoodCategory.SEASONING,
      priceKhr = 4000,
      unit = "១ ដប (750ml)",
      farmSourceKhmer = "សិប្បកម្មទឹកត្រីប្រពៃណី",
      descriptionKhmer = "ទឹកត្រីរូបមេបង្កងខៀវ ក្លិនឈ្ងុយរសជាតិដិត សម្រាប់ស្លនិងធ្វើទឹកជ្រលក់។"
    ),
    FoodProduct(
      id = 502,
      nameKhmer = "ទឹកត្រីង៉ូវហេងសញ្ញាត្រីសមុទ្រ3 ចំណុះ730ml",
      nameEnglish = "Dung Heng 3-Fish Sauce 730ml",
      category = FoodCategory.SEASONING,
      priceKhr = 5000,
      unit = "១ ដប (730ml)",
      farmSourceKhmer = "សិប្បកម្មទឹកត្រីប្រពៃណី",
      descriptionKhmer = "ទឹកត្រីង៉ូវហេងសញ្ញាត្រីសមុទ្រ៣ រសជាតិឆ្ងាញ់ល្មម។"
    ),
    FoodProduct(
      id = 503,
      nameKhmer = "ទឹកស៊ីអ៊ីវផែនដី (ផ្លាកលឿង) ចំណុះ 500ml",
      nameEnglish = "Earth Brand Soy Sauce (Yellow Label) 500ml",
      category = FoodCategory.SEASONING,
      priceKhr = 4500,
      unit = "១ ដប (500ml)",
      farmSourceKhmer = "សិប្បកម្មទឹកស៊ីអ៊ីវផែនដី",
      descriptionKhmer = "ទឹកស៊ីអ៊ីវផែនដីផ្លាកលឿង ក្លិនសណ្ដែកសៀងឈ្ងុយ សម្រាប់ឆានិងជ្រលក់។"
    ),
    FoodProduct(
      id = 504,
      nameKhmer = "ទឹកស៊ីអ៊ីវសញ្ញាផែនដី (ផ្លាកក្រហម) ចំណុះ 500ml",
      nameEnglish = "Earth Brand Soy Sauce (Red Label) 500ml",
      category = FoodCategory.SEASONING,
      priceKhr = 4000,
      unit = "១ ដប (500ml)",
      farmSourceKhmer = "សិប្បកម្មទឹកស៊ីអ៊ីវផែនដី",
      descriptionKhmer = "ទឹកស៊ីអ៊ីវផែនដីផ្លាកក្រហម រសជាតិប្រៃផ្អែមល្មម។"
    ),
    FoodProduct(
      id = 505,
      nameKhmer = "ទឹកត្រីពិសេសសញ្ញាកប៉ាល់ធំ 650ml",
      nameEnglish = "Big Ship Premium Fish Sauce 650ml",
      category = FoodCategory.SEASONING,
      priceKhr = 14000,
      unit = "១ ដប (650ml)",
      farmSourceKhmer = "សិប្បកម្មទឹកត្រីកំពត",
      descriptionKhmer = "ទឹកត្រីពិសេសសញ្ញាកប៉ាល់ធំ ទឹកត្រីផ្អាប់ធម្មជាតិលេខ១។"
    ),
    FoodProduct(
      id = 506,
      nameKhmer = "ទឹកត្រីពិសេសសញ្ញាផែនដី 750ml",
      nameEnglish = "Earth Brand Premium Fish Sauce 750ml",
      category = FoodCategory.SEASONING,
      priceKhr = 7500,
      unit = "១ ដប (750ml)",
      farmSourceKhmer = "សិប្បកម្មទឹកត្រីផែនដី",
      descriptionKhmer = "ទឹកត្រីពិសេសសញ្ញាផែនដី ក្លិនឈ្ងុយស្រទន់ គុណភាពខ្ពស់។"
    ),
    FoodProduct(
      id = 507,
      nameKhmer = "ទឹកប្រេងខ្យងពិសេសសញ្ញាផែនដី 700ml",
      nameEnglish = "Earth Brand Premium Oyster Sauce 700ml",
      category = FoodCategory.SEASONING,
      priceKhr = 10000,
      unit = "១ ដប (700ml)",
      farmSourceKhmer = "សិប្បកម្មទឹកប្រេងខ្យងផែនដី",
      descriptionKhmer = "ទឹកប្រេងខ្យងពិសេសផែនដី ខាប់ឈ្ងុយឆ្ងាញ់សម្រាប់គ្រប់មុខម្ហូបឆា។"
    ),
    FoodProduct(
      id = 508,
      nameKhmer = "អំបិលម៉ត់ធម្មជាតិ 1000ml",
      nameEnglish = "Natural Fine Salt 1000ml",
      category = FoodCategory.SEASONING,
      priceKhr = 10000,
      unit = "១ កំប៉ុង (1000ml)",
      farmSourceKhmer = "ស្រែអំបិលធម្មជាតិកំពត-កែប",
      descriptionKhmer = "អំបិលម៉ត់ធម្មជាតិ ស្អាតគ្មានជាតិកខ្វក់ សំបូរជាតិអ៊ីយ៉ូត។"
    ),
    FoodProduct(
      id = 509,
      nameKhmer = "ទឹកស៊ីអ៊ីវ ហ្កោលឌិលឡា-ដបថ្ម 500ml",
      nameEnglish = "Goldilla Soy Sauce (Glass Bottle) 500ml",
      category = FoodCategory.SEASONING,
      priceKhr = 8000,
      unit = "១ ដបថ្ម (500ml)",
      farmSourceKhmer = "សិប្បកម្មផលិតទឹកស៊ីអ៊ីវពិសេស",
      descriptionKhmer = "ទឹកស៊ីអ៊ីវ ហ្កោលឌិលឡា ដបថ្មអនាម័យ រសជាតិឆ្ងាញ់កម្រិតខ្ពស់។"
    ),
    FoodProduct(
      id = 510,
      nameKhmer = "ទឹកស៊ីអ៊ីវពិសេស-ដបថ្ម 750ml",
      nameEnglish = "Premium Soy Sauce Glass Bottle 750ml",
      category = FoodCategory.SEASONING,
      priceKhr = 11000,
      unit = "១ ដបថ្ម (750ml)",
      farmSourceKhmer = "សិប្បកម្មផលិតទឹកស៊ីអ៊ីវពិសេស",
      descriptionKhmer = "ទឹកស៊ីអ៊ីវពិសេសដបថ្ម ចំណុះធំ 750ml សម្រាប់គ្រួសារ។"
    ),
    FoodProduct(
      id = 511,
      nameKhmer = "ទឹកស៊ីអ៊ីវពិសេសសំរាប់គ្រឿងសមុទ្រ-ដបថ្ម 450ml",
      nameEnglish = "Seafood Special Soy Sauce (Glass Bottle) 450ml",
      category = FoodCategory.SEASONING,
      priceKhr = 9000,
      unit = "១ ដបថ្ម (450ml)",
      farmSourceKhmer = "សិប្បកម្មផលិតទឹកស៊ីអ៊ីវពិសេស",
      descriptionKhmer = "ទឹកស៊ីអ៊ីវពិសេសសម្រាប់ចំហុយត្រី និងញ៉ាំជាមួយគ្រឿងសមុទ្រ។"
    ),
    FoodProduct(
      id = 512,
      nameKhmer = "ទឹកប្រេងខ្យងពិសស-ដបថ្ម 700ml",
      nameEnglish = "Premium Oyster Sauce Glass Bottle 700ml",
      category = FoodCategory.SEASONING,
      priceKhr = 7500,
      unit = "១ ដបថ្ម (700ml)",
      farmSourceKhmer = "សិប្បកម្មផលិតគ្រឿងទេស",
      descriptionKhmer = "ទឹកប្រេងខ្យងពិសេសដបថ្ម ខាប់ឈ្ងុយ បង្កើនឱជារស។"
    ),
    FoodProduct(
      id = 513,
      nameKhmer = "ទឹកត្រីពិសេសសញ្ញាកប៉ាល់ធំ 650ml",
      nameEnglish = "Big Ship Fish Sauce Standard 650ml",
      category = FoodCategory.SEASONING,
      priceKhr = 11000,
      unit = "១ ដប (650ml)",
      farmSourceKhmer = "សិប្បកម្មទឹកត្រីកំពត",
      descriptionKhmer = "ទឹកត្រីសញ្ញាកប៉ាល់ធំដបកណ្តាល រសជាតិផ្អែមប្រៃល្មម។"
    ),
    FoodProduct(
      id = 514,
      nameKhmer = "មីស្ងួតតយ សសៃធំ",
      nameEnglish = "Dried Thick Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 10000,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "សិប្បកម្មមីខ្មែរ",
      descriptionKhmer = "មីស្ងួតតយ សសៃធំ ស្វិតស្រួយ សម្រាប់ធ្វើមីគោក ឬមីទឹក។"
    ),
    FoodProduct(
      id = 515,
      nameKhmer = "មីស្ងួតលឿង សសៃតូច",
      nameEnglish = "Yellow Thin Dried Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 10000,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "សិប្បកម្មមីខ្មែរ",
      descriptionKhmer = "មីស្ងួតលឿងសសៃតូច ឆាស្ងួត ឬស្រុះឆ្ងាញ់ជាប់ចិត្ត។"
    ),
    FoodProduct(
      id = 516,
      nameKhmer = "ប៊ីចេងអាជីណូម៉ូតូ (តូច)",
      nameEnglish = "Ajinomoto MSG (Small Pack)",
      category = FoodCategory.SEASONING,
      priceKhr = 5000,
      unit = "១ កញ្ចប់តូច",
      farmSourceKhmer = "ផលិតផលស្តង់ដារ",
      descriptionKhmer = "ប៊ីចេងអាជីណូម៉ូតូ កញ្ចប់តូច បង្កើនឱជារសម្ហូប។"
    ),
    FoodProduct(
      id = 517,
      nameKhmer = "ប៊ីចេងចានទ្រវែក (ធំ)",
      nameEnglish = "Chan Tro Vek MSG (Large Pack)",
      category = FoodCategory.SEASONING,
      priceKhr = 13000,
      unit = "១ កញ្ចប់ធំ",
      farmSourceKhmer = "ផលិតផលស្តង់ដារ",
      descriptionKhmer = "ប៊ីចេងចានទ្រវែក កញ្ចប់ធំ សម្រាប់ប្រើប្រាស់ក្នុងផ្ទះបាយ។"
    ),
    FoodProduct(
      id = 518,
      nameKhmer = "ទឹកសៀង",
      nameEnglish = "Soybean Paste Sauce",
      category = FoodCategory.SEASONING,
      priceKhr = 4000,
      unit = "១ ដប",
      farmSourceKhmer = "សិប្បកម្មទឹកសៀងប្រពៃណី",
      descriptionKhmer = "ទឹកសៀងរសជាតិប្រពៃណី សម្រាប់ធ្វើត្រីចៀនជួន ឬខសាច់។"
    ),
    FoodProduct(
      id = 519,
      nameKhmer = "ទឹកខ្មេះចេក (លឿង)",
      nameEnglish = "Yellow Banana Vinegar",
      category = FoodCategory.SEASONING,
      priceKhr = 3500,
      unit = "១ ដប",
      farmSourceKhmer = "សិប្បកម្មទឹកខ្មេះធម្មជាតិ",
      descriptionKhmer = "ទឹកខ្មេះចេកលឿង ជូរឈ្ងុយធម្មជាតិ សម្រាប់ធ្វើជ្រក់។"
    ),
    FoodProduct(
      id = 520,
      nameKhmer = "ទឹកខ្មេះចេក (ស)",
      nameEnglish = "White Banana Vinegar",
      category = FoodCategory.SEASONING,
      priceKhr = 3500,
      unit = "១ ដប",
      farmSourceKhmer = "សិប្បកម្មទឹកខ្មេះធម្មជាតិ",
      descriptionKhmer = "ទឹកខ្មេះចេកស បន្សុទ្ធធម្មជាតិ សម្រាប់ធ្វើទឹកជ្រលក់។"
    ),
    FoodProduct(
      id = 521,
      nameKhmer = "ស្កររត្នោតកំប៉ុង (តូច)",
      nameEnglish = "Palm Sugar Tub (Small)",
      category = FoodCategory.SEASONING,
      priceKhr = 12500,
      unit = "១ កំប៉ុងតូច",
      farmSourceKhmer = "សហគមន៍ស្ករត្នោតកំពង់ស្ពឺ",
      descriptionKhmer = "ស្កររត្នោតកំប៉ុងតូច ក្រអូបឈ្ងុយ គ្មានលាយស្ករស។"
    ),
    FoodProduct(
      id = 522,
      nameKhmer = "ស្កររត្នោតកំប៉ុង (ធំ)",
      nameEnglish = "Palm Sugar Tub (Large)",
      category = FoodCategory.SEASONING,
      priceKhr = 17000,
      unit = "១ កំប៉ុងធំ",
      farmSourceKhmer = "សហគមន៍ស្ករត្នោតកំពង់ស្ពឺ",
      descriptionKhmer = "ស្កររត្នោតកំប៉ុងធំ គុណភាពល្អបំផុត។"
    ),
    FoodProduct(
      id = 523,
      nameKhmer = "ស្កររត្នោតកញ្ចប់ (ធំ)",
      nameEnglish = "Palm Sugar Pack (Large)",
      category = FoodCategory.SEASONING,
      priceKhr = 14000,
      unit = "១ កញ្ចប់ធំ",
      farmSourceKhmer = "សហគមន៍ស្ករត្នោតកំពង់ស្ពឺ",
      descriptionKhmer = "ស្កររត្នោតកញ្ចប់ធំ ងាយស្រួលប្រើប្រាស់។"
    ),
    FoodProduct(
      id = 524,
      nameKhmer = "ស្កររត្នោតកញ្ចប់ (តូច)",
      nameEnglish = "Palm Sugar Pack (Small)",
      category = FoodCategory.SEASONING,
      priceKhr = 8000,
      unit = "១ កញ្ចប់តូច",
      farmSourceKhmer = "សហគមន៍ស្ករត្នោតកំពង់ស្ពឺ",
      descriptionKhmer = "ស្កររត្នោតកញ្ចប់តូច ល្អសម្រាប់ធ្វើបង្អែម។"
    ),
    FoodProduct(
      id = 525,
      nameKhmer = "ប្រេងកន្ទក់ (តូច)",
      nameEnglish = "Rice Bran Oil (Small)",
      category = FoodCategory.SEASONING,
      priceKhr = 14500,
      unit = "១ ដបតូច",
      farmSourceKhmer = "រោងចក្រប្រេងកន្ទក់សុខភាព",
      descriptionKhmer = "ប្រេងកន្ទក់ស្រូវសុទ្ធ ល្អសម្រាប់សុខភាពបេះដូង។"
    ),
    FoodProduct(
      id = 526,
      nameKhmer = "ប្រេងកន្ទក់ (ធំ)",
      nameEnglish = "Rice Bran Oil (Large)",
      category = FoodCategory.SEASONING,
      priceKhr = 26000,
      unit = "១ ដបធំ",
      farmSourceKhmer = "រោងចក្រប្រេងកន្ទក់សុខភាព",
      descriptionKhmer = "ប្រេងកន្ទក់ដបធំ ចំណុះសន្សំសំចៃខ្ពស់។"
    ),
    FoodProduct(
      id = 527,
      nameKhmer = "ប្រេងពោត សុខះ (ធំ)",
      nameEnglish = "Sokha Corn Oil (Large)",
      category = FoodCategory.SEASONING,
      priceKhr = 16000,
      unit = "១ ដបធំ",
      farmSourceKhmer = "រោងចក្រប្រេងពោតសុខៈ",
      descriptionKhmer = "ប្រេងពោត សុខះ គ្មានកូឡេស្តេរ៉ុល សម្រាប់ចៀន និងឆា។"
    ),
    FoodProduct(
      id = 528,
      nameKhmer = "ប្រេងកន្ទក់ដបខៀវ (ធំ)",
      nameEnglish = "Blue Bottle Rice Bran Oil (Large)",
      category = FoodCategory.SEASONING,
      priceKhr = 19000,
      unit = "១ ដបធំ",
      farmSourceKhmer = "រោងចក្រប្រេងកន្ទក់សុខភាព",
      descriptionKhmer = "ប្រេងកន្ទក់ដបខៀវពិសេស គុណភាពស្តង់ដារខ្ពស់។"
    ),
    FoodProduct(
      id = 529,
      nameKhmer = "អំបិលផ្កាឈូកហិមាល័យ",
      nameEnglish = "Himalayan Pink Salt",
      category = FoodCategory.SEASONING,
      priceKhr = 12000,
      unit = "១ កំប៉ុង",
      farmSourceKhmer = "ផលិតផលសុខភាពនាំចូល",
      descriptionKhmer = "អំបិលផ្កាឈូកហិមាល័យ សំបូរជាតិរ៉ែ ៨៤ ប្រភេទសម្រាប់សុខភាព។"
    ),
    FoodProduct(
      id = 530,
      nameKhmer = "ម្សៅស៊ុបមាន់ (ធំ)",
      nameEnglish = "Chicken Soup Powder (Large Tub)",
      category = FoodCategory.SEASONING,
      priceKhr = 17500,
      unit = "១ កំប៉ុងធំ",
      farmSourceKhmer = "ផលិតផលស្តង់ដារ",
      descriptionKhmer = "ម្សៅស៊ុបមាន់កំប៉ុងធំ សម្រាប់ស្លស៊ុប និងឆា។"
    ),
    FoodProduct(
      id = 531,
      nameKhmer = "ម្សៅស៊ុបមាន់ (តូច)",
      nameEnglish = "Chicken Soup Powder (Small Tub)",
      category = FoodCategory.SEASONING,
      priceKhr = 10500,
      unit = "១ កំប៉ុងតូច",
      farmSourceKhmer = "ផលិតផលស្តង់ដារ",
      descriptionKhmer = "ម្សៅស៊ុបមាន់កំប៉ុងតូច ងាយស្រួលទុកដាក់។"
    ),
    FoodProduct(
      id = 532,
      nameKhmer = "ម្សៅស៊ុបសញ្ញាមាស",
      nameEnglish = "Gold Brand Soup Powder",
      category = FoodCategory.SEASONING,
      priceKhr = 10500,
      unit = "១ កំប៉ុង",
      farmSourceKhmer = "ផលិតផលស្តង់ដារ",
      descriptionKhmer = "ម្សៅស៊ុបសញ្ញាមាស រសជាតិឈ្ងុយឆ្ងាញ់ដិត។"
    ),
    FoodProduct(
      id = 533,
      nameKhmer = "ម្សៅស៊ុបខ្នរសាច់មាន់ (តូច)",
      nameEnglish = "Knorr Chicken Seasoning (Small)",
      category = FoodCategory.SEASONING,
      priceKhr = 4500,
      unit = "១ កញ្ចប់តូច",
      farmSourceKhmer = "ផលិតផល Knorr",
      descriptionKhmer = "ម្សៅស៊ុបខ្នរសាច់មាន់ កញ្ចប់តូច រសជាតិឆ្ងាញ់ពិតៗ។"
    ),
    FoodProduct(
      id = 534,
      nameKhmer = "ម្សៅស៊ុបខ្នរសាច់មាន់ (ធំ)",
      nameEnglish = "Knorr Chicken Seasoning (Large)",
      category = FoodCategory.SEASONING,
      priceKhr = 15500,
      unit = "១ កញ្ចប់ធំ",
      farmSourceKhmer = "ផលិតផល Knorr",
      descriptionKhmer = "ម្សៅស៊ុបខ្នរសាច់មាន់ កញ្ចប់ធំ សម្រាប់ចម្អិនម្ហូបប្រចាំថ្ងៃ។"
    ),
    FoodProduct(
      id = 535,
      nameKhmer = "ស្ករសរខ្មែរ (ធំ)",
      nameEnglish = "Refined Khmer White Sugar",
      category = FoodCategory.SEASONING,
      priceKhr = 8000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "រោងចក្រស្ករសខ្មែរ",
      descriptionKhmer = "ស្ករសរខ្មែរ គ្រាប់ម៉ត់ស្អាត ផ្អែមមុតល្អ។"
    ),
    FoodProduct(
      id = 536,
      nameKhmer = "សណ្ដែកសៀងផ្អែម",
      nameEnglish = "Sweet Fermented Soybeans",
      category = FoodCategory.SEASONING,
      priceKhr = 6000,
      unit = "១ កំប៉ុង",
      farmSourceKhmer = "សិប្បកម្មប្រពៃណី",
      descriptionKhmer = "សណ្ដែកសៀងផ្អែម សម្រាប់ធ្វើត្រីចៀនជួន និងបបរ។"
    ),
    FoodProduct(
      id = 537,
      nameKhmer = "ជីឆាយ",
      nameEnglish = "Chinese Chives (Ji Chhay)",
      category = FoodCategory.SEASONING,
      priceKhr = 7000,
      unit = "១ គីឡូក្រាម",
      farmSourceKhmer = "កសិដ្ឋានបន្លែសុវត្ថិភាព",
      descriptionKhmer = "ជីឆាយស្រស់ ក្លិនឈ្ងុយ សម្រាប់ចៀននំជីឆាយ ឬឆាឈាមជ្រូក។"
    ),
    FoodProduct(
      id = 538,
      nameKhmer = "ទឹកម្ទេសខេមហ្វូត",
      nameEnglish = "Camfood Chili Sauce",
      category = FoodCategory.SEASONING,
      priceKhr = 7000,
      unit = "១ ដប",
      farmSourceKhmer = "រោងចក្រខេមហ្វូត",
      descriptionKhmer = "ទឹកម្ទេសខេមហ្វូត ហឹរជូរអែមឆ្ងាញ់ ញ៉ាំជាមួយមីនិងសាច់អាំង។"
    ),
    FoodProduct(
      id = 539,
      nameKhmer = "សាប៊ូបោកដបស្វាយ",
      nameEnglish = "Purple Liquid Laundry Detergent",
      category = FoodCategory.SEASONING,
      priceKhr = 24000,
      unit = "១ ដបធំ",
      farmSourceKhmer = "ផលិតផលប្រើប្រាស់ក្នុងផ្ទះ",
      descriptionKhmer = "សាប៊ូបោកដបស្វាយ ក្លិនក្រអូបជាប់បានយូរ សម្អាតស្នាមប្រឡាក់។"
    ),
    FoodProduct(
      id = 540,
      nameKhmer = "មីសួរសញ្ញាពែង",
      nameEnglish = "Cup Brand Vermicelli / Glass Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 1200,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "សិប្បកម្មមីសួរ",
      descriptionKhmer = "មីសួរសញ្ញាពែង សរសៃថ្លាស្វិត សម្រាប់ស្លស៊ុប ឬឆាមីសួរ។"
    ),
    FoodProduct(
      id = 541,
      nameKhmer = "កាពិធម្មជាតិសមុទ្ររាម",
      nameEnglish = "Ream Natural Sea Shrimp Paste (Kapi)",
      category = FoodCategory.SEASONING,
      priceKhr = 6000,
      unit = "១ កំប៉ុង",
      farmSourceKhmer = "សិប្បកម្មកាពិធម្មជាតិសមុទ្ររាម",
      descriptionKhmer = "កាពិធម្មជាតិសមុទ្ររាម ឈ្ងុយប្រហើរ សម្រាប់បុកទឹកគ្រឿង ឬឆាកាពិ។"
    ),
    FoodProduct(
      id = 542,
      nameKhmer = "ខ្ទិះដូង",
      nameEnglish = "Canned Coconut Cream / Milk",
      category = FoodCategory.SEASONING,
      priceKhr = 4500,
      unit = "១ កំប៉ុង",
      farmSourceKhmer = "សិប្បកម្មខ្ទិះដូង",
      descriptionKhmer = "ខ្ទិះដូងសុទ្ធ ខាប់ខ្ទិះឈ្ងុយ សម្រាប់ធ្វើការី និងបង្អែម។"
    ),
    FoodProduct(
      id = 543,
      nameKhmer = "ស្ករសរឪរ៉ាល់",
      nameEnglish = "D-Ral Pure Sugar",
      category = FoodCategory.SEASONING,
      priceKhr = 9000,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "ផលិតផលស្តង់ដារ",
      descriptionKhmer = "ស្ករសរឪរ៉ាល់ សុទ្ធស្អាតគុណភាពខ្ពស់។"
    ),
    FoodProduct(
      id = 544,
      nameKhmer = "ឆ្អឹងជំនីជ្រូក អូម៉ាឈី",
      nameEnglish = "Omachi Pork Ribs Instant Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 3500,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "ផលិតផល Omachi",
      descriptionKhmer = "មីអូម៉ាឈីរសជាតិឆ្អឹងជំនីជ្រូក ទឹកស៊ុបផ្អែមឈ្ងុយឆ្ងាញ់។"
    ),
    FoodProduct(
      id = 545,
      nameKhmer = "មីអូម៉ាឈី រស់ជាតិបង្គា",
      nameEnglish = "Omachi Shrimp Flavor Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 3500,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "ផលិតផល Omachi",
      descriptionKhmer = "មីអូម៉ាឈីរស់ជាតិបង្គា ក្លិនឈ្ងុយបង្គាសមុទ្រ។"
    ),
    FoodProduct(
      id = 546,
      nameKhmer = "មីអូម៉ាឈី រស់ជាតិសាច់គោ",
      nameEnglish = "Omachi Beef Flavor Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 3500,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "ផលិតផល Omachi",
      descriptionKhmer = "មីអូម៉ាឈីរស់ជាតិសាច់គោ ទឹកស៊ុបដិតឈ្ងុយ។"
    ),
    FoodProduct(
      id = 547,
      nameKhmer = "មីគោក រស់ជាតិហិលខ្មៅ",
      nameEnglish = "Spicy Black Stir-Fried Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 7500,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "មីគោកកូរ៉េ",
      descriptionKhmer = "មីគោក រស់ជាតិហិលខ្មៅ ហិលខ្លាំងជក់ចិត្ត។"
    ),
    FoodProduct(
      id = 548,
      nameKhmer = "មីគោក រស់ជាតិឈិស",
      nameEnglish = "Cheese Flavor Stir-Fried Noodles 7500",
      category = FoodCategory.SEASONING,
      priceKhr = 7500,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "មីគោកកូរ៉េ",
      descriptionKhmer = "មីគោក រស់ជាតិឈិស ក្លិនឈ្ងុយឈីសកូរ៉េ។"
    ),
    FoodProduct(
      id = 549,
      nameKhmer = "មីគោក រស់ជាតិហិល",
      nameEnglish = "Spicy Hot Stir-Fried Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 7500,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "មីគោកកូរ៉េ",
      descriptionKhmer = "មីគោក រស់ជាតិហិល កម្រិតហិលខ្លាំង។"
    ),
    FoodProduct(
      id = 550,
      nameKhmer = "មីគោក រស់ជាតិគ្រីមឈីស",
      nameEnglish = "Cream Cheese Stir-Fried Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 7500,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "មីគោកកូរ៉េ",
      descriptionKhmer = "មីគោក រស់ជាតិគ្រីមឈីស រសជាតិប្លែកឆ្ងាញ់។"
    ),
    FoodProduct(
      id = 551,
      nameKhmer = "មីគោក សាច់មាន់ឈីស",
      nameEnglish = "Chicken Cheese Stir-Fried Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 5000,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "មីគោកកូរ៉េ",
      descriptionKhmer = "មីគោក សាច់មាន់ឈីស ឈ្ងុយខ្ទិះឈីសទន់។"
    ),
    FoodProduct(
      id = 552,
      nameKhmer = "មីគោក រស់ជាតិឈីស",
      nameEnglish = "Cheese Flavor Stir-Fried Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 5000,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "មីគោកកូរ៉េ",
      descriptionKhmer = "មីគោក រស់ជាតិឈីសសុទ្ធ ឆ្ងាញ់ប្លែកមាត់។"
    ),
    FoodProduct(
      id = 553,
      nameKhmer = "មីគោក រស់ជាតិ J JaJang",
      nameEnglish = "J JaJang Black Bean Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 5000,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "មីគោកកូរ៉េ",
      descriptionKhmer = "មីគោក រស់ជាតិចាចាង សណ្ដែកខ្មៅកូរ៉េដើម។"
    ),
    FoodProduct(
      id = 554,
      nameKhmer = "មីគោក រស់ជាតិដើមខ្មៅ",
      nameEnglish = "Original Black Stir-Fried Noodles",
      category = FoodCategory.SEASONING,
      priceKhr = 5000,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "មីគោកកូរ៉េ",
      descriptionKhmer = "មីគោក រស់ជាតិដើមខ្មៅ រសជាតិឆ្ងាញ់ប្រពៃណី។"
    ),
    FoodProduct(
      id = 555,
      nameKhmer = "មីគោក Indomie រស់ជាតិដើម",
      nameEnglish = "Indomie Mi Goreng Original",
      category = FoodCategory.SEASONING,
      priceKhr = 1200,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "ផលិតផល Indomie",
      descriptionKhmer = "មីគោក Indomie រស់ជាតិដើម ឈ្ងុយខ្ទឹមបំពង និងប្រេងពិសេស។"
    ),
    FoodProduct(
      id = 556,
      nameKhmer = "មីគោក Indomie រស់ជាតិហិល",
      nameEnglish = "Indomie Mi Goreng Spicy Hot",
      category = FoodCategory.SEASONING,
      priceKhr = 1200,
      unit = "១ កញ្ចប់",
      farmSourceKhmer = "ផលិតផល Indomie",
      descriptionKhmer = "មីគោក Indomie រស់ជាតិហិល ឆ្ងាញ់ហិលជាប់ចិត្ត។"
    )
  )

  // List of commodities matching Screenshot 2 (Phnom Penh Markets Daily Commodity Prices)
  val dailyCommodityPrices: List<CommodityItem> = listOf(
    CommodityItem(
      id = 1,
      nameKhmer = "សាច់គោរស់",
      nameEnglish = "Live Cattle (Live weight)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 13000,
      currWholesalePrice = 0,
      currRetailPrice = 13000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.BEEF,
      marketLocation = "កន្លែងសត្តឃាតភ្នំពេញ"
    ),
    CommodityItem(
      id = 2,
      nameKhmer = "សាច់គោ (សាច់ចំឡក)",
      nameEnglish = "Beef (Tenderloin / Prime Cut)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 42000,
      currWholesalePrice = 0,
      currRetailPrice = 43000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 2.38,
      category = PriceCategory.BEEF,
      marketLocation = "ផ្សារដើមគ / ផ្សារធំថ្មី"
    ),
    CommodityItem(
      id = 3,
      nameKhmer = "សាច់គោ (សាច់ភ្លៅ)",
      nameEnglish = "Beef (Thigh / Round Cut)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 38000,
      currWholesalePrice = 0,
      currRetailPrice = 38000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.BEEF,
      marketLocation = "ផ្សារដើមគ / ផ្សារអូឡាំពិក"
    ),
    CommodityItem(
      id = 4,
      nameKhmer = "សាច់គោ (សាច់សម្ល)",
      nameEnglish = "Beef (Stew Meat / Ribs)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 30000,
      currWholesalePrice = 0,
      currRetailPrice = 30000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.BEEF,
      marketLocation = "ផ្សារច្បារអំពៅ / ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 5,
      nameKhmer = "សាច់ជ្រូករស់",
      nameEnglish = "Live Pig (Farm Gate)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 14000,
      currWholesalePrice = 0,
      currRetailPrice = 14000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.PORK,
      marketLocation = "សមាគមអ្នកចិញ្ចឹមសត្វកម្ពុជា"
    ),
    CommodityItem(
      id = 6,
      nameKhmer = "សាច់ជ្រូក សាច់សុទ្ធ (CP)",
      nameEnglish = "Pork Lean Meat (CP)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 17000,
      currWholesalePrice = 0,
      currRetailPrice = 17000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.PORK,
      marketLocation = "សាខាចែកចាយ CP / ផ្សារទំនើប"
    ),
    CommodityItem(
      id = 7,
      nameKhmer = "សាច់ជ្រូក សាច់បីជាន់ (CP)",
      nameEnglish = "Pork Belly (CP)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 22000,
      currWholesalePrice = 0,
      currRetailPrice = 22000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.PORK,
      marketLocation = "សាខាចែកចាយ CP"
    ),
    CommodityItem(
      id = 8,
      nameKhmer = "សាច់ជ្រូក ឆ្អឹងជំនីរ (CP)",
      nameEnglish = "Pork Ribs (CP)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 23000,
      currWholesalePrice = 0,
      currRetailPrice = 23000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.PORK,
      marketLocation = "ផ្សារដើមគ / ផ្សារទួលទំពូង"
    ),
    CommodityItem(
      id = 9,
      nameKhmer = "សាច់ជ្រូកខ្មែរ សាច់សុទ្ធ",
      nameEnglish = "Local Khmer Pork (Lean)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 25000,
      currWholesalePrice = 0,
      currRetailPrice = 25000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.PORK,
      marketLocation = "ផ្សារកណ្តាល / ផ្សារច្បារអំពៅ"
    ),
    CommodityItem(
      id = 10,
      nameKhmer = "សាច់ជ្រូកខ្មែរ សាច់បីជាន់",
      nameEnglish = "Local Khmer Pork Belly",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 30000,
      currWholesalePrice = 0,
      currRetailPrice = 32000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 6.67,
      category = PriceCategory.PORK,
      marketLocation = "ផ្សារដើមគ / ផ្សារធំថ្មី"
    ),
    CommodityItem(
      id = 11,
      nameKhmer = "សាច់ជ្រូកខ្មែរ ឆ្អឹងជំនីរ",
      nameEnglish = "Local Khmer Pork Ribs",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 35000,
      currWholesalePrice = 0,
      currRetailPrice = 35000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.PORK,
      marketLocation = "ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 12,
      nameKhmer = "មាន់ស្រែរស់",
      nameEnglish = "Live Free-range Khmer Chicken",
      unit = "៛/គ.ក",
      prevWholesalePrice = 21000,
      prevRetailPrice = 23000,
      currWholesalePrice = 21000,
      currRetailPrice = 23000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារដើមគ / ផ្សារច្បារអំពៅ"
    ),
    CommodityItem(
      id = 13,
      nameKhmer = "មាន់ស្រែ (សាច់ )",
      nameEnglish = "Free-range Khmer Chicken (Dressed)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 0,
      prevRetailPrice = 28000,
      currWholesalePrice = 0,
      currRetailPrice = 28000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារធំថ្មី / ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 14,
      nameKhmer = "មាន់សាច់រស់ (CP)",
      nameEnglish = "Live Broiler Chicken (CP)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 8000,
      prevRetailPrice = 8500,
      currWholesalePrice = 8000,
      currRetailPrice = 8500,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "កសិដ្ឋានចិញ្ចឹមមាន់ CP"
    ),
    CommodityItem(
      id = 15,
      nameKhmer = "មាន់សាច់បោចហើយ (CP)",
      nameEnglish = "Broiler Dressed Chicken (CP)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 9200,
      prevRetailPrice = 10000,
      currWholesalePrice = 9200,
      currRetailPrice = 10000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 16,
      nameKhmer = "មាន់បីសាសន៍ រស់",
      nameEnglish = "Three-crossbred Chicken (Live)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 10500,
      prevRetailPrice = 11500,
      currWholesalePrice = 10500,
      currRetailPrice = 11500,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារច្បារអំពៅ"
    ),
    CommodityItem(
      id = 17,
      nameKhmer = "មាន់បីសាសន៍បោចហើយ",
      nameEnglish = "Three-crossbred Chicken (Dressed)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 11500,
      prevRetailPrice = 14000,
      currWholesalePrice = 11500,
      currRetailPrice = 14000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 18,
      nameKhmer = "ទាធំជម្រុះពង រស់",
      nameEnglish = "Spent Layer Duck (Live)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 10000,
      prevRetailPrice = 11000,
      currWholesalePrice = 10000,
      currRetailPrice = 11000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 19,
      nameKhmer = "ទាធំជម្រុះពងបោចហើយ",
      nameEnglish = "Spent Layer Duck (Dressed)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 11000,
      prevRetailPrice = 13000,
      currWholesalePrice = 11000,
      currRetailPrice = 13000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 20,
      nameKhmer = "ទាសាច់ទា",
      nameEnglish = "Meat Duck (Live)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 10000,
      prevRetailPrice = 12000,
      currWholesalePrice = 10000,
      currRetailPrice = 12000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 21,
      nameKhmer = "ទាសាច់ទាកាដូ",
      nameEnglish = "Muscovy / Special Meat Duck",
      unit = "៛/គ.ក",
      prevWholesalePrice = 13000,
      prevRetailPrice = 16000,
      currWholesalePrice = 13000,
      currRetailPrice = 16000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 22,
      nameKhmer = "ពងមាន់ស្រែ",
      nameEnglish = "Free-range Khmer Chicken Egg",
      unit = "៛/គ្រាប់",
      prevWholesalePrice = 710,
      prevRetailPrice = 900,
      currWholesalePrice = 720,
      currRetailPrice = 900,
      wholesaleChangePercent = 1.41,
      retailChangePercent = 0.0,
      category = PriceCategory.POULTRY,
      marketLocation = "ផ្សារដើមគ / ផ្សារអូឡាំពិក"
    ),
    CommodityItem(
      id = 23,
      nameKhmer = "ត្រីរ៉ស់ (ទំហំមធ្យម)",
      nameEnglish = "Snakehead Fish (Medium)",
      unit = "៛/គ.ក",
      prevWholesalePrice = 16000,
      prevRetailPrice = 19000,
      currWholesalePrice = 16000,
      currRetailPrice = 19000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.FISH,
      marketLocation = "ផ្សារដើមគ / ផ្សារច្បារអំពៅ"
    ),
    CommodityItem(
      id = 24,
      nameKhmer = "ត្រីប្រាធម្មជាតិ",
      nameEnglish = "Pangasius / Catfish",
      unit = "៛/គ.ក",
      prevWholesalePrice = 9000,
      prevRetailPrice = 12000,
      currWholesalePrice = 9000,
      currRetailPrice = 12000,
      wholesaleChangePercent = 0.0,
      retailChangePercent = 0.0,
      category = PriceCategory.FISH,
      marketLocation = "ផ្សារដើមគ"
    ),
    CommodityItem(
      id = 25,
      nameKhmer = "ស្រូវផ្ការំដួល សើម",
      nameEnglish = "Wet Phka Rumduol Paddy",
      unit = "៛/គ.ក",
      prevWholesalePrice = 1350,
      prevRetailPrice = 1450,
      currWholesalePrice = 1380,
      currRetailPrice = 1480,
      wholesaleChangePercent = 2.22,
      retailChangePercent = 2.07,
      category = PriceCategory.RICE,
      marketLocation = "រោងម៉ាស៊ីនកិនស្រូវខេត្តបាត់ដំបង"
    ),
    CommodityItem(
      id = 26,
      nameKhmer = "អង្ករផ្កាម្លិះលេខ១ (FOB)",
      nameEnglish = "Jasmine Rice Premium Grade (FOB)",
      unit = "USD/MT",
      prevWholesalePrice = 950,
      prevRetailPrice = 980,
      currWholesalePrice = 960,
      currRetailPrice = 990,
      wholesaleChangePercent = 1.05,
      retailChangePercent = 1.02,
      category = PriceCategory.RICE,
      marketLocation = "កំពង់ផែស្វយ័តក្រុងព្រះសីហនុ"
    )
  )

  val agriProjects: List<AgriBusinessProject> = listOf(
    AgriBusinessProject(
      id = 1,
      titleKhmer = "គម្រោងចិញ្ចឹមមាន់ស្រែបែបពាក់កណ្តាលទំនើប",
      titleEnglish = "Semi-Intensive Khmer Free-range Chicken Farming",
      iconName = "poultry",
      shortDesc = "គំរូវិនិយោគខ្នាតតូចដល់មធ្យមសម្រាប់កសិករ និងសហគ្រិនជនបទ ជាមួយទិន្នផលខ្ពស់ និងទីផ្សារធានា។",
      initialInvestment = "$2,500 - $5,000",
      paybackPeriod = "6 - 8 ខែ",
      expectedProfit = "35% - 45% ក្នុងមួយវដ្ត",
      keyRequirements = listOf(
        "ផ្ទៃដីប្រក់ម្លប់ និងរបងព័ន្ធយ៉ាងតិច ២០០ម៉ែត្រការ៉េ",
        "ប្រព័ន្ធផ្គត់ផ្គង់ទឹកស្អាត និងអគ្គិសនីជាប់លាប់",
        "ពូជមាន់ស្រែចម្រុះធន់នឹងអាកាសធាតុ (SK1/SK2)",
        "ចំណីលាយបច្ចេកទេស និងវ៉ាក់សាំងការពារជំងឺ"
      ),
      steps = listOf(
        "ដំណាក់កាលទី១៖ រៀបចំទ្រុងមាន់ និងប្រព័ន្ធការពារជីវសុវត្ថិភាព",
        "ដំណាក់កាលទី២៖ ជ្រើសរើសកូនមាន់ពូជអាយុ ១ថ្ងៃ និងការផ្តល់កម្តៅ (Brooding)",
        "ដំណាក់កាលទី៣៖ ការផ្តល់ចំណីតាមអាយុ និងកាលវិភាគចាក់វ៉ាក់សាំង",
        "ដំណាក់កាលទី៤៖ ការប្រមូលផល និងភ្ជាប់បណ្តាញទីផ្សារសាច់មាន់ស្រែ"
      )
    ),
    AgriBusinessProject(
      id = 2,
      titleKhmer = "គម្រោងដាំបន្លែសុវត្ថិភាពក្នុងផ្ទះសំណាញ់ (Greenhouse)",
      titleEnglish = "Safe Vegetable Production in Net-House with Drip System",
      iconName = "greenhouse",
      shortDesc = "ការដាំដុះបន្លែស្លឹក និងបន្លែផ្លែតាមស្តង់ដារ CamGAP កាត់បន្ថយការប្រើប្រាស់គីមី និងបង្កើនប្រាក់ចំណូលពេញមួយឆ្នាំ។",
      initialInvestment = "$3,000 - $8,000",
      paybackPeriod = "10 - 12 ខែ",
      expectedProfit = "40% - 50% ក្នុងមួយឆ្នាំ",
      keyRequirements = listOf(
        "ផ្ទះសំណាញ់ទំហំ ១០ម x ៣០ម ការពារសត្វល្អិត និងភ្លៀង",
        "ប្រព័ន្ធស្រោចស្រពដំណក់ទឹក (Drip Irrigation System) ស្វ័យប្រវត្តិ",
        "ជីកំប៉ុស្តិ៍សរីរាង្គ និងដីដាំដុះមានជីជាតិល្អ",
        "វិញ្ញាបនបត្រស្តង់ដារបន្លែសុវត្ថិភាព CamGAP"
      ),
      steps = listOf(
        "ដំណាក់កាលទី១៖ ដំឡើងរចនាសម្ព័ន្ធផ្ទះសំណាញ់ និងប្រព័ន្ធទឹក",
        "ដំណាក់កាលទី២៖ បណ្តុះកូនពូជបន្លែ (ស្ពៃក្តោប, សាឡាត់, ប៉េងប៉ោះ cherry)",
        "ដំណាក់កាលទី៣៖ គ្រប់គ្រងសារធាតុចិញ្ចឹមតាមទុយោទឹក និងថែទាំ",
        "ដំណាក់កាលទី៤៖ ប្រមូលផលវេចខ្ចប់ និងផ្គត់ផ្គង់ផ្សារទំនើប/ម៉ាត"
      )
    ),
    AgriBusinessProject(
      id = 3,
      titleKhmer = "គម្រោងចិញ្ចឹមត្រីអណ្តែង និងត្រីប្រាក្នុងអាងតង់កៅស៊ូ",
      titleEnglish = "Catfish & Pangasius Aquaculture in Tarpaulin Tanks",
      iconName = "aquaculture",
      shortDesc = "បច្ចេកវិទ្យាវារីវប្បកម្មទំនើប ចំណាយដីតិច ងាយស្រួលគ្រប់គ្រងគុណភាពទឹក និងប្រមូលផលឆាប់រហ័ស។",
      initialInvestment = "$1,800 - $4,000",
      paybackPeriod = "4 - 5 ខែ",
      expectedProfit = "30% - 40% ក្នុងមួយវគ្គ",
      keyRequirements = listOf(
        "អាងតង់កៅស៊ូមូលអង្កត់ផ្ចិត ៤-៦ ម៉ែត្រ ចំនួន ២-៤ អាង",
        "ម៉ូទ័របង្កើតខ្យល់អុកស៊ីសែន (Blower / Aerator)",
        "ប្រព័ន្ធបន្សុទ្ធទឹក និងច្រោះកាកសំណល់",
        "កូនត្រីពូជធន់ និងចំណីគ្រាប់បណ្តែតគុណភាពខ្ពស់"
      ),
      steps = listOf(
        "ដំណាក់កាលទី១៖ ដំឡើងអាងតង់កៅស៊ូ និងប្រព័ន្ធបញ្ចូលអុកស៊ីសែន",
        "ដំណាក់កាលទី២៖ បញ្ចូលទឹក និងបន្សាំកូនត្រីមុនលែងចូលអាង",
        "ដំណាក់កាលទី៣៖ ផ្តល់ចំណីតាមម៉ោង និងត្រួតពិនិត្យជាតិពុលក្នុងទឹក (PH/Ammonia)",
        "ដំណាក់កាលទី៤៖ ប្រមូលផលលក់ដុំតាមទីផ្សារខេត្ត-រាជធានី"
      )
    )
  )

  val technicalDocs: List<AgriTechnicalDoc> = listOf(
    AgriTechnicalDoc(
      id = 1,
      titleKhmer = "បច្ចេកទេសដាំដុះស្រូវចំណេញទឹក និងធន់នឹងការប្រែប្រួលអាកាសធាតុ",
      titleEnglish = "System of Rice Intensification (SRI) & Climate-Resilient Rice",
      categoryKhmer = "ដំណាំស្រូវ",
      publishDate = "01-09-2026",
      readTime = "5 នាទី",
      summary = "ការអនុវត្តបច្ចេកទេសប្រព័ន្ធប្រពលវប្បកម្មស្រូវ (SRI) ដើម្បីបង្កើនទិន្នផលពី ៣.៥ តោន ដល់ ៦ តោនក្នុងមួយហិកតា ដោយកាត់បន្ថយការប្រើគ្រាប់ពូជ និងទឹក។",
      contentSections = listOf(
        "១. ការរៀបចំដី និងជ្រើសរើសពូជ" to "ជ្រើសរើសពូជសុទ្ធដូចជា ផ្ការំដួល, សែនក្រអូប ឬពូជស្រូវមិនប្រកាន់រដូវ OM5451។ ស្ទូងកូនស្រូវខ្ចីអាយុ ៨-១២ ថ្ងៃ មួយគុម្ពមួយដើម។",
        "២. ការគ្រប់គ្រងទឹកឆ្លាស់គ្នា (AWD)" to "បញ្ចូលទឹកកម្ពស់ ៣-៥ ស.ម រួចទុកឱ្យរីងស្ងួតសឹមបញ្ចូលឡើងវិញ។ វិធីនេះជួយឱ្យឬសស្រូវចាក់ជ្រៅ និងកាត់បន្ថយឧស្ម័នមេតាន។",
        "៣. ការគ្រប់គ្រងសារធាតុចិញ្ចឹម" to "ប្រើជីកំប៉ុស្តិ៍ ឬជីលាមកសត្វ ៥-១០ តោន/ហិកតា រួមផ្សំជាមួយជីគីមីតាមរូបមន្តតុល្យភាព N-P-K នៅដំណាក់កាលបែកគុម្ព និងចេញផ្កា។"
      )
    ),
    AgriTechnicalDoc(
      id = 2,
      titleKhmer = "គោលការណ៍ជីវសុវត្ថិភាពក្នុងការចិញ្ចឹមជ្រូកដើម្បីការពារជំងឺប៉េស្តជ្រូកអាហ្វ្រិក (ASF)",
      titleEnglish = "Biosecurity Protocols for Swine Farming against African Swine Fever",
      categoryKhmer = "ការចិញ្ចឹមសត្វ",
      publishDate = "28-08-2026",
      readTime = "7 នាទី",
      summary = "វិធានការការពារជីវសុវត្ថិភាពកម្រិតខ្ពស់ ដើម្បីទប់ស្កាត់ការឆ្លងរាលដាលជំងឺប៉េស្តជ្រូកអាហ្វ្រិក និងរក្សាស្ថិរភាពកសិដ្ឋាន។",
      contentSections = listOf(
        "១. ការគ្រប់គ្រងច្រកចេញ-ចូល" to "បង្កើតអាងបាញ់ថ្នាំសម្លាប់មេរោគសម្រាប់រថយន្តដឹកជញ្ជូន និងបន្ទប់ផ្លាស់សម្លៀកបំពាក់សម្រាប់បុគ្គលិកមុនចូលទ្រុង។",
        "២. ការគ្រប់គ្រងប្រភពចំណី និងទឹក" to "ហាមដាច់ខាតការយកកាកសំណល់អាហារពីខាងក្រៅមកឱ្យជ្រូកស៊ី។ ប្រើទឹកស្អាត និងចំណីរោងចក្រដែលមានការបញ្ជាក់គុណភាព។",
        "៣. ការតាមដានសុខភាពសត្វ" to "ត្រួតពិនិត្យសីតុណ្ហភាព និងរោគសញ្ញាសត្វប្រចាំថ្ងៃ។ ប្រសិនបើមានសត្វឈឺ ត្រូវដាក់ដាច់ដោយឡែកភ្លាមៗ និងរាយការណ៍ទៅមន្ត្រីបសុព្យាបាល។"
      )
    ),
    AgriTechnicalDoc(
      id = 3,
      titleKhmer = "បច្ចេកវិទ្យាប្រើប្រាស់ដ្រូន និងឧបករណ៍ចាប់សញ្ញាក្នុងការគ្រប់គ្រងកសិដ្ឋាន",
      titleEnglish = "Smart Drone & IoT Sensor Applications in Modern Farm Management",
      categoryKhmer = "កសិកម្មឆ្លាតវៃ",
      publishDate = "25-08-2026",
      readTime = "6 នាទី",
      summary = "របៀបប្រើដ្រូនបាញ់ថ្នាំ និងជីកសិកម្ម ដើម្បីសន្សំសំចៃថ្លៃពលកម្ម ៩០% និងកាត់បន្ថយបរិមាណសារធាតុគីមីដល់ទៅ ៣០%។",
      contentSections = listOf(
        "១. អត្ថប្រយោជន៍នៃដ្រូនកសិកម្ម" to "ដ្រូនអាចបាញ់ថ្នាំលើផ្ទៃដី ១ ហិកតាក្នុងរយៈពេលត្រឹមតែ ១០-១៥ នាទី ជាមួយការចែកចាយដំណក់ថ្នាំស្មើគ្នាល្អ។",
        "២. ការវិភាគសុខភាពដំណាំដោយ Multispectral Camera" to "ដ្រូនបំពាក់កាមេរ៉ាវិសាលគមអាចកំណត់តំបន់ខ្វះជី ឬមានសត្វល្អិតបំផ្លាញមុនពេលភ្នែកទទេមើលឃើញ។",
        "៣. សេវាកម្មឥណទានបច្ចេកវិទ្យាកសិកម្មពី ARDB" to "ARDB ផ្តល់កម្ចីការប្រាក់អនុគ្រោះពិសេសសម្រាប់កសិករ និងសហគមន៍កសិកម្មដែលចង់វិនិយោគលើឧបករណ៍ឆ្លាតវៃ។"
      )
    )
  )

  val pestDiseases: List<PestDiseaseItem> = listOf(
    PestDiseaseItem(
      id = 1,
      nameKhmer = "ជំងឺក្រិនលឿងលើដំណាំស្រូវ (Rice Grassy/Ragged Stunt)",
      nameEnglish = "Rice Grassy Stunt Virus",
      targetCropOrAnimal = "ដំណាំស្រូវ (Rice)",
      symptomsKhmer = "ដើមស្រូវក្រិនទាប គុម្ពបែកច្រើនខុសប្រក្រតី ស្លឹកប្រែពណ៌លឿងក្រម៉ៅ ឬមានគែមរឆេចរឆូច មិនបង្កើតកួរ។",
      preventionKhmer = "ជ្រើសរើសពូជធន់នឹងមមាចត្នោត កុំដាក់ជីអ៊ុយរ៉ាច្រើនហួសប្រមាណ និងសម្អាតស្មៅជុំវិញភ្លឺស្រែ។",
      treatmentKhmer = "បំផ្លាញដើមស្រូវដែលមានជំងឺចោល បាញ់ថ្នាំកម្ចាត់មមាចត្នោតដែលជាភ្នាក់ងារចម្លង (ដូចជា Pymetrozine ឬ Dinotefuran)។",
      organicSolution = "ប្រើប្រេងស្លឹកស្តៅ ឬផ្សិតកម្ចាត់សត្វល្អិត Beauveria bassiana ដើម្បីកម្ចាត់មមាចត្នោត។"
    ),
    PestDiseaseItem(
      id = 2,
      nameKhmer = "ដង្កូវហ្វូងបំផ្លាញពោត (Fall Armyworm - FAW)",
      nameEnglish = "Fall Armyworm (Spodoptera frugiperda)",
      targetCropOrAnimal = "ដំណាំពោត និងស្មៅចំណីសត្វ (Maize & Pasture)",
      symptomsKhmer = "ដង្កូវចោះស៊ីបណ្តូលពោត និងស្លឹកខ្ចី បន្សល់ទុកកាកសំណល់អាចម៍ដង្កូវដូចកម្ទេចឈើ ស្លឹកដាច់រហែកធ្ងន់ធ្ងរ។",
      preventionKhmer = "ភ្ជួរដីហាលថ្ងៃកម្ចាត់ដង្កូវដក់ ដាំដំណាំឆ្លាស់ និងដាក់អន្ទាក់ពន្លឺ ឬអន្ទាក់ហ្វេរ៉ូម៉ូនចាប់មេអំបៅ។",
      treatmentKhmer = "បាញ់ថ្នាំជីវសាស្ត្រ Bacillus thuringiensis (Bt) ឬ Emamectin benzoate នៅពេលព្រឹកព្រលឹម ឬពេលល្ងាច។",
      organicSolution = "បាញ់ល្បាយទឹក مرេច-ខ្ទឹមស-ម្ទេស ឬដាក់កម្ទេចផេះផង់ចូលក្នុងត្រួយពោត។"
    ),
    PestDiseaseItem(
      id = 3,
      nameKhmer = "ជំងឺរលាកទងសួតឆ្លងលើមាន់ (Infectious Bronchitis - IB)",
      nameEnglish = "Infectious Bronchitis in Poultry",
      targetCropOrAnimal = "មាន់ស្រែ និងមាន់សាច់ (Poultry)",
      symptomsKhmer = "មាន់ដកដង្ហើមញាប់ ក្អក កណ្តាស់ ហៀរសំបោរ ស្ពឹកស្រពន់ ថយចុះការស៊ីចំណី និងទម្លាក់ពងខ្លាំង (សំបកពងមិនស្មើ)។",
      preventionKhmer = "ចាក់វ៉ាក់សាំងការពារជំងឺ IB តាមកាលវិភាគ រក្សាទ្រុងឱ្យមានខ្យល់ចេញចូលល្អ និងបាញ់ថ្នាំសម្លាប់មេរោគជាប្រចាំ។",
      treatmentKhmer = "ផ្តល់ថ្នាំអង់ទីប៊ីយោទិចការពារការឆ្លងបាក់តេរីបន្ទាប់បន្សំ និងបន្ថែមវីតាមីន C / អេឡិចត្រូលីតក្នុងទឹកផឹក។",
      organicSolution = "ផ្តល់ទឹកខ្ញីស្ងោរលាយទឹកឃ្មុំ និងស្លឹកត្រចៀកជ្រូក ដើម្បីជួយសម្រួលដល់ផ្លូវដង្ហើមរបស់សត្វ។"
    )
  )

  val ardbBranches: List<ArdbBranch> = listOf(
    ArdbBranch(
      nameKhmer = "ទីស្នាក់ការកណ្តាល ARDB រាជធានីភ្នំពេញ",
      nameEnglish = "ARDB Head Office Phnom Penh",
      address = "អគារលេខ ៩-១៣ វិថីលេខ ៧ សង្កាត់ចតុមុខ ខណ្ឌដូនពេញ រាជធានីភ្នំពេញ",
      phone = "(+855) 23 210 828 / 012 858 288",
      hours = "ច័ន្ទ - សុក្រ: ៨:០០ ព្រឹក - ៤:៣០ ល្ងាច"
    ),
    ArdbBranch(
      nameKhmer = "សាខាខេត្តបាត់ដំបង",
      nameEnglish = "Battambang Provincial Branch",
      address = "ផ្លូវលេខ ១ ភូមិរំចេក៤ ឃុំរតនៈ ក្រុងបាត់ដំបង",
      phone = "(+855) 53 952 828",
      hours = "ច័ន្ទ - សុក្រ: ៨:០០ ព្រឹក - ៤:៣០ ល្ងាច"
    ),
    ArdbBranch(
      nameKhmer = "សាខាខេត្តសៀមរាប",
      nameEnglish = "Siem Reap Provincial Branch",
      address = "ផ្លូវជាតិលេខ ៦ ភូមិសាលាកន្សែង សង្កាត់ស្វាយដង្គំ ក្រុងសៀមរាប",
      phone = "(+855) 63 963 828",
      hours = "ច័ន្ទ - សុក្រ: ៨:០០ ព្រឹក - ៤:៣០ ល្ងាច"
    ),
    ArdbBranch(
      nameKhmer = "សាខាខេត្តកំពង់ចាម",
      nameEnglish = "Kampong Cham Provincial Branch",
      address = "ផ្លូវព្រះមុនីវង្ស ភូមិទី៣ សង្កាត់វាលវង់ ក្រុងកំពង់ចាម",
      phone = "(+855) 42 941 828",
      hours = "ច័ន្ទ - សុក្រ: ៨:០០ ព្រឹក - ៤:៣០ ល្ងាច"
    )
  )
}
