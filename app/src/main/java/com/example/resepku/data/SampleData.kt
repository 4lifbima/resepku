package com.example.resepku.data

import com.example.resepku.data.model.Category
import com.example.resepku.data.model.CookingStep
import com.example.resepku.data.model.Difficulty
import com.example.resepku.data.model.Ingredient
import com.example.resepku.data.model.Recipe
import java.util.UUID

object SampleData {
    
    val sampleRecipes = listOf(
        Recipe(
            id = UUID.randomUUID().toString(),
            title = "Nasi Goreng Spesial",
            description = "Nasi goreng khas Indonesia dengan bumbu rahasia dan topping lengkap. Cocok untuk sarapan, makan siang, atau makan malam.",
            prepTime = 15,
            cookTime = 20,
            servings = 2,
            difficulty = Difficulty.EASY,
            category = Category.TRADITIONAL,
            ingredients = listOf(
                Ingredient("Nasi putih", "2", "piring"),
                Ingredient("Telur", "2", "butir"),
                Ingredient("Bawang merah", "4", "siung"),
                Ingredient("Bawang putih", "3", "siung"),
                Ingredient("Cabai merah", "3", "buah"),
                Ingredient("Kecap manis", "2", "sdm"),
                Ingredient("Garam", "1/2", "sdt"),
                Ingredient("Minyak goreng", "3", "sdm"),
                Ingredient("Daun bawang", "2", "batang"),
                Ingredient("Ayam suwir", "100", "gram")
            ),
            steps = listOf(
                CookingStep(1, "Siapkan semua bahan. Iris tipis bawang merah, bawang putih, dan cabai."),
                CookingStep(2, "Panaskan minyak di wajan. Tumis bawang merah dan bawang putih hingga harum."),
                CookingStep(3, "Masukkan cabai, aduk sebentar. Tambahkan telur, orak-arik hingga matang."),
                CookingStep(4, "Masukkan nasi, aduk rata dengan bumbu. Tambahkan kecap manis dan garam.", timerDuration = 300),
                CookingStep(5, "Aduk terus hingga nasi panas merata dan berwarna kecoklatan.", timerDuration = 180),
                CookingStep(6, "Masukkan ayam suwir dan daun bawang. Aduk sebentar, angkat dan sajikan.")
            ),
            imageUrl = "https://images.unsplash.com/photo-1512058564366-18510be2db19?w=800",
            authorName = "Chef Budi",
            rating = 4.8f,
            isFavorite = true
        ),
        Recipe(
            id = UUID.randomUUID().toString(),
            title = "Rendang Daging Sapi",
            description = "Rendang daging sapi khas Padang yang empuk dan kaya rempah. Masakan Indonesia yang mendunia!",
            prepTime = 30,
            cookTime = 180,
            servings = 6,
            difficulty = Difficulty.HARD,
            category = Category.TRADITIONAL,
            ingredients = listOf(
                Ingredient("Daging sapi", "1", "kg"),
                Ingredient("Santan", "1", "liter"),
                Ingredient("Cabai merah keriting", "15", "buah"),
                Ingredient("Bawang merah", "10", "siung"),
                Ingredient("Bawang putih", "6", "siung"),
                Ingredient("Lengkuas", "3", "cm"),
                Ingredient("Serai", "2", "batang"),
                Ingredient("Daun jeruk", "5", "lembar"),
                Ingredient("Daun kunyit", "2", "lembar"),
                Ingredient("Garam", "2", "sdt")
            ),
            steps = listOf(
                CookingStep(1, "Potong daging sapi ukuran kotak 3-4 cm."),
                CookingStep(2, "Haluskan cabai, bawang merah, bawang putih, dan lengkuas."),
                CookingStep(3, "Tumis bumbu halus bersama serai dan daun jeruk hingga harum."),
                CookingStep(4, "Masukkan daging, aduk hingga berubah warna."),
                CookingStep(5, "Tuang santan, masak dengan api sedang sambil terus diaduk.", timerDuration = 3600),
                CookingStep(6, "Setelah santan menyusut dan bumbu meresap, kecilkan api.", timerDuration = 3600),
                CookingStep(7, "Masak hingga daging empuk, berminyak, dan berwarna gelap kecoklatan.")
            ),
            imageUrl = "https://images.unsplash.com/photo-1574653853027-5382a3d23a15?w=800",
            authorName = "Chef Siti",
            rating = 4.9f,
            isFavorite = false
        ),
        Recipe(
            id = UUID.randomUUID().toString(),
            title = "Sate Ayam Madura",
            description = "Sate ayam dengan bumbu kacang khas Madura yang gurih dan lezat. Sempurna untuk acara keluarga!",
            prepTime = 45,
            cookTime = 30,
            servings = 4,
            difficulty = Difficulty.MEDIUM,
            category = Category.APPETIZER,
            ingredients = listOf(
                Ingredient("Daging ayam fillet", "500", "gram"),
                Ingredient("Tusuk sate", "20", "buah"),
                Ingredient("Kacang tanah goreng", "200", "gram"),
                Ingredient("Cabai rawit", "5", "buah"),
                Ingredient("Bawang putih", "3", "siung"),
                Ingredient("Kecap manis", "3", "sdm"),
                Ingredient("Air asam jawa", "2", "sdm"),
                Ingredient("Gula merah", "50", "gram"),
                Ingredient("Garam", "1", "sdt")
            ),
            steps = listOf(
                CookingStep(1, "Potong ayam dadu kecil, tusuk dengan tusuk sate, 5-6 potong per tusuk."),
                CookingStep(2, "Buat bumbu olesan: campur kecap manis dengan sedikit air."),
                CookingStep(3, "Haluskan kacang tanah, cabai, bawang putih, gula merah, dan garam untuk bumbu kacang."),
                CookingStep(4, "Tambahkan air secukupnya ke bumbu kacang hingga konsistensi pas."),
                CookingStep(5, "Bakar sate di atas arang sambil dioles bumbu kecap.", timerDuration = 600),
                CookingStep(6, "Balik sate secara berkala hingga matang merata.", timerDuration = 600),
                CookingStep(7, "Sajikan sate dengan bumbu kacang dan lontong.")
            ),
            imageUrl = "https://images.unsplash.com/photo-1529563021893-cc83c992d75d?w=800",
            authorName = "Chef Ahmad",
            rating = 4.7f,
            isFavorite = true
        ),
        Recipe(
            id = UUID.randomUUID().toString(),
            title = "Es Cendol",
            description = "Minuman tradisional Indonesia yang segar dengan cendol, santan, dan gula merah.",
            prepTime = 20,
            cookTime = 30,
            servings = 4,
            difficulty = Difficulty.EASY,
            category = Category.DRINK,
            ingredients = listOf(
                Ingredient("Tepung hunkwe", "100", "gram"),
                Ingredient("Air daun suji", "500", "ml"),
                Ingredient("Santan kental", "400", "ml"),
                Ingredient("Gula merah", "200", "gram"),
                Ingredient("Air", "200", "ml"),
                Ingredient("Garam", "1/4", "sdt"),
                Ingredient("Es batu", "secukupnya", "")
            ),
            steps = listOf(
                CookingStep(1, "Buat cendol: campur tepung hunkwe dengan air daun suji, masak hingga kental."),
                CookingStep(2, "Cetak cendol dengan saringan ke dalam air es."),
                CookingStep(3, "Buat sirup gula merah: rebus gula merah dengan air hingga larut.", timerDuration = 300),
                CookingStep(4, "Buat santan: campur santan dengan sedikit garam, panaskan sebentar."),
                CookingStep(5, "Siapkan gelas, masukkan cendol, es batu, santan, dan sirup gula merah."),
                CookingStep(6, "Sajikan dingin.")
            ),
            imageUrl = "https://images.unsplash.com/photo-1558857563-b371033873b8?w=800",
            authorName = "Chef Dewi",
            rating = 4.6f,
            isFavorite = false
        ),
        Recipe(
            id = UUID.randomUUID().toString(),
            title = "Pancake Fluffy",
            description = "Pancake lembut dan fluffy ala Jepang, sempurna untuk sarapan spesial bersama keluarga.",
            prepTime = 15,
            cookTime = 20,
            servings = 4,
            difficulty = Difficulty.MEDIUM,
            category = Category.BREAKFAST,
            ingredients = listOf(
                Ingredient("Tepung terigu", "150", "gram"),
                Ingredient("Susu cair", "120", "ml"),
                Ingredient("Telur", "2", "butir"),
                Ingredient("Gula pasir", "2", "sdm"),
                Ingredient("Baking powder", "1", "sdt"),
                Ingredient("Vanila ekstrak", "1/2", "sdt"),
                Ingredient("Mentega cair", "2", "sdm"),
                Ingredient("Maple syrup", "secukupnya", ""),
                Ingredient("Buah segar", "secukupnya", "")
            ),
            steps = listOf(
                CookingStep(1, "Pisahkan kuning dan putih telur. Kocok putih telur hingga kaku."),
                CookingStep(2, "Campur tepung, baking powder, dan gula. Sisihkan."),
                CookingStep(3, "Kocok kuning telur dengan susu, vanila, dan mentega cair."),
                CookingStep(4, "Masukkan campuran basah ke campuran kering, aduk rata."),
                CookingStep(5, "Lipat putih telur kocok ke dalam adonan dengan gerakan melipat."),
                CookingStep(6, "Panaskan pan anti lengket dengan api kecil. Tuang adonan.", timerDuration = 180),
                CookingStep(7, "Masak hingga muncul gelembung, balik dan masak sisi lainnya.", timerDuration = 120),
                CookingStep(8, "Sajikan dengan maple syrup dan buah segar.")
            ),
            imageUrl = "https://images.unsplash.com/photo-1567620905732-2d1ec7ab7445?w=800",
            authorName = "Chef Lisa",
            rating = 4.5f,
            isFavorite = true
        ),
        Recipe(
            id = UUID.randomUUID().toString(),
            title = "Gado-Gado Jakarta",
            description = "Salad sayuran Indonesia dengan bumbu kacang yang kaya rasa dan bergizi.",
            prepTime = 30,
            cookTime = 20,
            servings = 4,
            difficulty = Difficulty.EASY,
            category = Category.VEGETARIAN,
            ingredients = listOf(
                Ingredient("Kacang panjang", "100", "gram"),
                Ingredient("Tauge", "100", "gram"),
                Ingredient("Kentang", "2", "buah"),
                Ingredient("Tahu goreng", "200", "gram"),
                Ingredient("Tempe goreng", "200", "gram"),
                Ingredient("Telur rebus", "4", "butir"),
                Ingredient("Timun", "1", "buah"),
                Ingredient("Kol", "1/4", "buah"),
                Ingredient("Lontong", "4", "potong")
            ),
            steps = listOf(
                CookingStep(1, "Rebus kacang panjang dan kentang hingga matang."),
                CookingStep(2, "Rebus tauge sebentar, tiriskan."),
                CookingStep(3, "Iris timun dan kol tipis-tipis."),
                CookingStep(4, "Potong tahu, tempe, dan telur rebus."),
                CookingStep(5, "Buat bumbu kacang: haluskan kacang goreng, cabai, bawang putih, gula merah, dan tambahkan air secukupnya."),
                CookingStep(6, "Tata semua sayuran dan lauk di piring, siram dengan bumbu kacang."),
                CookingStep(7, "Sajikan dengan kerupuk dan emping.")
            ),
            imageUrl = "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=800",
            authorName = "Chef Wati",
            rating = 4.6f,
            isFavorite = false
        )
    )
}
