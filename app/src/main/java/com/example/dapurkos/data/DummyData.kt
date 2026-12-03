package com.example.dapurkos.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EventRepeat
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material.icons.outlined.Savings
import androidx.compose.material.icons.outlined.SoupKitchen
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.ui.graphics.Color
import com.example.dapurkos.model.CategoryItem
import com.example.dapurkos.model.PantryIngredient
import com.example.dapurkos.model.Recipe

val RECIPES_DATA = listOf(
    Recipe(
        id = "nasi-liwet-rc",
        title = "Nasi Liwet Teri Rice Cooker",
        category = "Rice Cooker",
        tags = listOf("Rice Cooker", "Hemat"),
        price = 11000,
        time = "25 mnt",
        tool = "Rice Cooker",
        emoji = "🍚",
        bgTone = Color(0xFFFFFBEB),
        pantryKeys = listOf("Beras", "Bawang Merah", "Bawang Putih", "Cabai", "Teri"),
        ingredients = listOf(
            "2 cup beras, cuci bersih",
            "1 bungkus kecil ikan teri medan (goreng/sangrai)",
            "3 siung bawang merah, iris tipis",
            "2 siung bawang putih, geprek",
            "3 buah cabai rawit utuh",
            "1 sdt kaldu bubuk & sedikit garam"
        ),
        steps = listOf(
            "Masukkan beras dan air seperti memasak nasi biasa ke dalam panci rice cooker.",
            "Tambahkan irisan bawang merah, bawang putih, cabai rawit, kaldu bubuk, dan garam.",
            "Taburkan ikan teri di atasnya, aduk rata perlahan.",
            "Tekan tombol Cook dan tunggu hingga matang (Warm). Aduk nasi selagi hangat dan sajikan!"
        ),
        tips = "Bisa ditambah 1 butir telur ceplok di atas nasi saat nasi hampir matang biar makin kenyang dan berprotein."
    ),
    Recipe(
        id = "omelet-mie-kos",
        title = "Omelet Mie Anak Kos Crispy",
        category = "Akhir Bulan",
        tags = listOf("Akhir Bulan", "Hemat", "Sarapan Cepat"),
        price = 6500,
        time = "10 mnt",
        tool = "Kompor / Wajan",
        emoji = "🍳",
        bgTone = Color(0xFFFFF7ED),
        pantryKeys = listOf("Mie Instan", "Telur", "Daun Bawang"),
        ingredients = listOf(
            "1 bungkus mie instan goreng",
            "1 butir telur ayam",
            "1 batang daun bawang (opsional)",
            "2 sdm minyak goreng"
        ),
        steps = listOf(
            "Rebus mie instan hingga setengah matang, lalu tiriskan airnya.",
            "Kocok telur di mangkuk, masukkan bumbu mie instan dan irisan daun bawang.",
            "Masukkan mie yang sudah tiris ke kocokan telur, aduk rata.",
            "Panaskan sedikit minyak di teflon/wajan, goreng adonan dengan api kecil hingga kedua sisi kecokelatan."
        ),
        tips = "Gunakan api kecil dan tutup wajan sebentar agar bagian dalam matang sempurna dan bagian luar renyah."
    ),
    Recipe(
        id = "tempe-orek-kilat",
        title = "Tempe Orek Kecap Manis Pedas",
        category = "Hemat",
        tags = listOf("Hemat", "Akhir Bulan"),
        price = 7000,
        time = "12 mnt",
        tool = "Kompor / Wajan",
        emoji = "🥘",
        bgTone = Color(0xFFECFDF5),
        pantryKeys = listOf("Tempe", "Kecap Manis", "Bawang Merah", "Bawang Putih", "Cabai"),
        ingredients = listOf(
            "1/2 papan tempe, potong dadu kecil",
            "2 sdm kecap manis",
            "2 siung bawang merah & 1 bawang putih, iris",
            "3 buah cabai rawit, iris serong",
            "Sedikit air & garam/kaldu bubuk"
        ),
        steps = listOf(
            "Goreng potongan tempe dengan sedikit minyak hingga setengah kering, sisihkan di pinggir wajan.",
            "Tumis bawang merah, bawang putih, dan cabai hingga harum.",
            "Aduk rata dengan tempe, lalu tuang kecap manis dan 3 sdm air.",
            "Tambahkan garam/kaldu, masak sampai kuah menyusut dan bumbu meresap."
        ),
        tips = "Cocok banget untuk stok lauk 2 kali makan! Simpan di wadah tertutup biar tetap awet sampai malam."
    ),
    Recipe(
        id = "telur-pontianak",
        title = "Nasi Telur Ceplok Pontianak",
        category = "Sarapan Cepat",
        tags = listOf("Sarapan Cepat", "Hemat", "Akhir Bulan"),
        price = 5500,
        time = "7 mnt",
        tool = "Kompor / Wajan",
        emoji = "🥚",
        bgTone = Color(0xFFFEFCE8),
        pantryKeys = listOf("Telur", "Nasi", "Bawang Putih", "Kecap Manis"),
        ingredients = listOf(
            "1 piring nasi putih hangat",
            "1-2 butir telur ayam",
            "2 siung bawang putih, cincang halus",
            "1 sdm kecap asin / kecap manis",
            "1/2 sdt lada bubuk & sedikit air"
        ),
        steps = listOf(
            "Ceplok telur di wajan hingga pinggirannya garing, angkat dan taruh di atas nasi hangat.",
            "Di minyak sisa, tumis bawang putih cincang hingga harum keemasan.",
            "Tuang kecap, lada, dan 2 sdm air. Biarkan mendidih sebentar saja.",
            "Siram kuah bawang kecap panas langsung di atas telur ceplok."
        ),
        tips = "Menu penyelamat paling cepat sebelum berangkat kuliah pagi. Bawang putih cincang adalah kunci wangi restoran!"
    ),
    Recipe(
        id = "sup-telur-tomat",
        title = "Sup Telur Tomat Panci Listrik",
        category = "Hemat",
        tags = listOf("Hemat", "Sarapan Cepat"),
        price = 8500,
        time = "10 mnt",
        tool = "Panci Listrik",
        emoji = "🍅",
        bgTone = Color(0xFFFEF2F2),
        pantryKeys = listOf("Telur", "Tomat", "Bawang Putih", "Daun Bawang"),
        ingredients = listOf(
            "2 buah tomat merah, potong dadu",
            "1 butir telur, kocok lepas",
            "2 siung bawang putih, geprek",
            "400 ml air bersih",
            "Garam, lada, & kaldu bubuk secukupnya"
        ),
        steps = listOf(
            "Nyalakan panci listrik, tumis bawang putih dengan 1 sdt minyak hingga wangi.",
            "Masukkan potongan tomat, aduk hingga sedikit layu lalu tuang air.",
            "Setelah air mendidih, tuang kocokan telur perlahan sambil diaduk memutar agar berserabut cantik.",
            "Bumbui dengan garam, lada, dan kaldu. Taburi daun bawang dan sajikan hangat."
        ),
        tips = "Pas banget dimakan saat hujan atau sedang kurang enak badan di kos karena hangat dan bergizi."
    ),
    Recipe(
        id = "nasi-goreng-rc",
        title = "Nasi Goreng Sosis Rice Cooker",
        category = "Rice Cooker",
        tags = listOf("Rice Cooker", "Sarapan Cepat"),
        price = 12000,
        time = "15 mnt",
        tool = "Rice Cooker",
        emoji = "🍛",
        bgTone = Color(0xFFFFF7ED),
        pantryKeys = listOf("Nasi", "Sosis", "Telur", "Kecap Manis", "Bawang Putih"),
        ingredients = listOf(
            "1 piring nasi dingin",
            "1 buah sosis siap makan, iris tipis",
            "1 butir telur",
            "2 sdm kecap manis & 1 sdm saus sambal",
            "1 siung bawang putih cincang & margarin"
        ),
        steps = listOf(
            "Tekan tombol Cook pada rice cooker, masukkan 1 sdm margarin dan tumis bawang putih serta sosis.",
            "Masukkan telur, orak-arik cepat hingga matang.",
            "Masukkan nasi, kecap manis, saus sambal, dan sedikit garam. Aduk hingga semua tercampur rata.",
            "Tutup rice cooker selama 3-5 menit agar panas merata dan bumbu meresap, lalu sajikan."
        ),
        tips = "Gunakan sendok nasi plastik/silikon agar lapisan anti lengket panci rice cooker tidak tergores."
    ),
    Recipe(
        id = "tumis-kangkung-baput",
        title = "Tumis Kangkung Bawang Putih",
        category = "Hemat",
        tags = listOf("Hemat"),
        price = 6000,
        time = "8 mnt",
        tool = "Panci Listrik",
        emoji = "🥬",
        bgTone = Color(0xFFF0FDF4),
        pantryKeys = listOf("Sayur", "Bawang Putih", "Cabai", "Saus Tiram"),
        ingredients = listOf(
            "1 ikat kangkung, petik dan cuci bersih",
            "3 siung bawang putih, geprek cincang",
            "3 buah cabai rawit, iris",
            "1 sdm saus tiram sachet",
            "50 ml air"
        ),
        steps = listOf(
            "Panaskan sedikit minyak di panci listrik atau wajan, tumis bawang putih dan cabai hingga wangi.",
            "Masukkan kangkung sekaligus, aduk cepat agar layu merata.",
            "Tuang saus tiram dan sedikit air, aduk selama 2 menit saja agar kangkung tetap hijau renyah.",
            "Angkat segera dan sajikan dengan nasi hangat."
        ),
        tips = "Jangan memasak kangkung terlalu lama agar warnanya tetap hijau segar dan nutrisinya terjaga."
    ),
    Recipe(
        id = "mie-carbonara-kos",
        title = "Indomie Creamy Susu (Carbonara Kos)",
        category = "Akhir Bulan",
        tags = listOf("Akhir Bulan", "Sarapan Cepat"),
        price = 9500,
        time = "10 mnt",
        tool = "Panci Listrik",
        emoji = "🍝",
        bgTone = Color(0xFFFFFBEB),
        pantryKeys = listOf("Mie Instan", "Susu UHT", "Sosis"),
        ingredients = listOf(
            "1 bungkus mie instan goreng / kuah ayam",
            "150 ml susu UHT full cream kemasan kecil",
            "1 buah sosis, potong tipis",
            "Keju parut / bubuk cabai (opsional)"
        ),
        steps = listOf(
            "Rebus mie instan di air biasa hingga 3/4 matang, lalu buang air rebusannya.",
            "Tuang susu UHT ke panci listrik, masukkan sosis dan mie.",
            "Masukkan bumbu mie instan (kecuali kecap manis), aduk perlahan dengan api/suhu sedang.",
            "Masak hingga kuah susu mengental creamy, angkat dan nikmati selagi hangat!"
        ),
        tips = "Rasanya mewah mirip pasta kafe tapi modalnya di bawah Rp 10.000!"
    ),
    Recipe(
        id = "roti-telur-teflon",
        title = "Roti Panggang Telur Keju Kilat",
        category = "Sarapan Cepat",
        tags = listOf("Sarapan Cepat", "Hemat"),
        price = 10000,
        time = "6 mnt",
        tool = "Tanpa Kompor / Teflon",
        emoji = "🥪",
        bgTone = Color(0xFFFEFCE8),
        pantryKeys = listOf("Roti Tawar", "Telur", "Sosis"),
        ingredients = listOf(
            "2 lembar roti tawar",
            "1 butir telur, kocok dengan sedikit garam",
            "1 sdm margarin",
            "Saus tomat / saus sambal secukupnya"
        ),
        steps = listOf(
            "Lelehkan margarin di teflon/panci listrik datar.",
            "Tuang kocokan telur, langsung tempelkan 2 lembar roti tawar di atas telur yang masih basah.",
            "Setelah telur matang, balik roti dan lipat pinggiran telur ke dalam.",
            "Beri saus sambal, tangkupkan roti, panggang 1 menit hingga renyah."
        ),
        tips = "Sangat praktis untuk sarapan sebelum kelas jam 7 pagi, bisa dibungkus tisu dan dibawa!"
    )
)

val CATEGORIES_DATA = listOf(
    CategoryItem("Semua", "Semua", Icons.Outlined.RestaurantMenu),
    CategoryItem("Hemat", "Hemat <10rb", Icons.Outlined.Savings),
    CategoryItem("Akhir Bulan", "Akhir Bulan", Icons.Outlined.EventRepeat),
    CategoryItem("Rice Cooker", "Rice Cooker", Icons.Outlined.SoupKitchen),
    CategoryItem("Sarapan Cepat", "Sarapan Cepat", Icons.Outlined.WbSunny)
)

val TOOLS_DATA = listOf("Semua", "Rice Cooker", "Panci Listrik", "Kompor / Wajan", "Tanpa Kompor / Teflon")

val PANTRY_DATA = listOf(
    PantryIngredient("Telur", "🥚"),
    PantryIngredient("Mie Instan", "🍜"),
    PantryIngredient("Nasi", "🍚"),
    PantryIngredient("Beras", "🌾"),
    PantryIngredient("Tempe", "🟫"),
    PantryIngredient("Sayur", "🥬"),
    PantryIngredient("Sosis", "🌭"),
    PantryIngredient("Tomat", "🍅"),
    PantryIngredient("Bawang Putih", "🧄"),
    PantryIngredient("Bawang Merah", "🧅"),
    PantryIngredient("Cabai", "🌶️"),
    PantryIngredient("Kecap Manis", "🫙"),
    PantryIngredient("Susu UHT", "🥛"),
    PantryIngredient("Roti Tawar", "🍞")
)
