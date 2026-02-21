package org.delcom.pam_2026_p3_ifs23011_baju.data

// Pastikan import R ini sesuai dengan nama package (namespace) proyek Anda
import org.delcom.pam_2026_p3_ifs23011_baju.R

object DummyData {
    // Mengubah nama fungsi dari getPlantsData menjadi getBajuData
    fun getBajuData(): List<BajuData> {
        return listOf(
            BajuData(
                nama = "Kaos Putih Polos",
                gambar = R.drawable.baju_kaos_putih,
                deskripsi = "Kaos putih lengan pendek dengan desain minimalis, sangat nyaman digunakan untuk gaya kasual sehari-hari.",
                bahan = "Katun Combed 30s",
                perawatan = "Cuci dengan air dingin, jangan gunakan pemutih, setrika pada suhu sedang."
            ),
            BajuData(
                nama = "Kemeja Kotak-Kotak",
                gambar = R.drawable.baju_kemeja_kotak,
                deskripsi = "Kemeja flanel bermotif kotak-kotak klasik. Cocok untuk dipakai sebagai outer atau dikancingkan.",
                bahan = "Kain Flanel",
                perawatan = "Cuci dengan warna senada, jangan dikeringkan dengan mesin putaran tinggi."
            ),
            BajuData(
                nama = "Jaket Denim",
                gambar = R.drawable.baju_jaket_denim,
                deskripsi = "Jaket jeans tebal berwarna biru klasik yang tak lekang oleh waktu. Memberikan kesan maskulin dan stylish.",
                bahan = "Denim Tebal 14oz",
                perawatan = "Jangan terlalu sering dicuci, jemur di tempat teduh, hindari setrika terlalu panas."
            ),
            BajuData(
                nama = "Gaun Motif Bunga",
                gambar = R.drawable.baju_gaun_bunga,
                deskripsi = "Gaun musim panas yang anggun dengan motif bunga (floral) yang ceria. Ringan dan sejuk saat dipakai.",
                bahan = "Sifon (Chiffon)",
                perawatan = "Cuci menggunakan tangan (handwash), jangan diperas terlalu keras, setrika dengan suhu rendah."
            ),
            BajuData(
                nama = "Hoodie Abu-Abu",
                gambar = R.drawable.baju_hoodie_abu,
                deskripsi = "Jaket berkupluk (hoodie) yang hangat dengan saku kanguru di bagian depan.",
                bahan = "Cotton Fleece",
                perawatan = "Cuci dengan cara dibalik (bagian dalam di luar), jangan menyetrika bagian sablon/logo."
            ),
            BajuData(
                nama = "Sweater Rajut",
                gambar = R.drawable.baju_sweater_rajut,
                deskripsi = "Pakaian hangat dengan rajutan tebal, cocok digunakan pada cuaca dingin atau musim hujan.",
                bahan = "Benang Rajut (Knitwear)",
                perawatan = "Jangan digantung menggunakan hanger saat basah, jemur secara mendatar (flat dry)."
            ),
            BajuData(
                nama = "Blouse Wanita",
                gambar = R.drawable.baju_blouse_wanita,
                deskripsi = "Atasan kerja wanita yang elegan dengan detail pita di kerah. Cocok untuk kegiatan formal maupun semi-formal.",
                bahan = "Kain Rayon",
                perawatan = "Pisahkan dari pakaian kasar seperti jeans saat mencuci, mudah kusut sehingga perlu disetrika."
            ),
            BajuData(
                nama = "Jas Formal Hitam",
                gambar = R.drawable.baju_jas_formal,
                deskripsi = "Jas berpotongan slim-fit warna hitam yang elegan. Sempurna untuk acara pernikahan atau rapat bisnis.",
                bahan = "Wool Blend",
                perawatan = "Hanya boleh di-dry clean (cuci kering), simpan menggunakan cover jas."
            ),
            BajuData(
                nama = "Kaos Olahraga",
                gambar = R.drawable.baju_olahraga,
                deskripsi = "Kaos sport yang dirancang khusus untuk menyerap keringat dan cepat kering saat berolahraga.",
                bahan = "Polyester Dry-Fit",
                perawatan = "Jangan gunakan pelembut pakaian (fabric softener) karena dapat merusak serat penyerap keringat."
            ),
            BajuData(
                nama = "Kemeja Batik",
                gambar = R.drawable.baju_batik,
                deskripsi = "Kemeja lengan panjang bermotif batik tradisional nusantara dengan furing di bagian dalam.",
                bahan = "Katun Primissima",
                perawatan = "Cuci menggunakan deterjen khusus batik (lerak), hindari sinar matahari langsung saat menjemur."
            )
        )
    }
}