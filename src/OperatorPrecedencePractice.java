public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operator Precedence
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * operator precedence, associativity, dan cara mengontrol urutan evaluasi.
         */

        // ===== PRECEDENCE OPERATOR ARITMATIKA =====
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        // Latihan 1: Precedence aritmatika dasar
        // - Buat variabel: a = 10, b = 5, c = 2
        int a = 10, b = 5, c = 2;

        // - Hitung hasil dari: a + b * c
        System.out.println("Hasil dari a + b * c= " + a + b * c);
        // - Prediksi hasilnya terlebih dahulu, lalu hitung dan print
        // - Tambahkan komentar dengan prediksi vs hasil aktual
        // prediksi hasilnya adalah 20
        // hasil aktualnya adalah= 1010

        // - Hitung hasil dari: (a + b) * c
        // - Bandingkan dengan hasil sebelumnya
        System.out.println("hasil dari (a + b) * c= " +((a + b) * c));
        System.out.println("perbandingan dengan sebelumnya a + b * c = " +a + b * c);

        // - Hitung hasil dari: a * b + c / 2
        // - Jelaskan urutan operasi dalam komentar
        System.out.println("Hasil dari operasi a * b + c / 2= " +(a * b + c / 2));
        //sesuai dengan urutan dalam operasi pada matematika maka urutannya adlah
        // di kalikan terlebih dahulu, lalu dibagi dan ditambahkan.

        // - Hitung hasil dari: a / b + c * 2
        // - Tunjukkan evaluasi step-by-step dalam komentar
        System.out.println("Hasil dari a / b + c * 2= " + (a / b + c * 2));
        // a/b= 10/5=2
        //c*2=2*2=4
        //2+4=6

        // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
        System.out.println("\\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        // Latihan 2: Mencampur operator aritmatika dan perbandingan
        // - Buat variabel: x = 15, y = 10, z = 20
        int x = 15, y = 10, z = 20;

        // - Evaluasi: x + y > z - 5
        // - Uraikan urutan evaluasi dalam komentar
        System.out.println("Evaluasi x + y > z - 5");
        System.out.println("Hasil= " + (x + y > z - 5));


        // - Evaluasi: x + y > z - 5
        // - Jelaskan operasi mana yang terjadi lebih dulu
        System.out.println("Evaluasi x + y > z - 5");
        System.out.println("hasil= " +(x + y > z - 5));
        System.out.println("1. x + y = 15 + 10 = 25 (operator + dievaluasi dulu)");
        System.out.println("2. z - 5 = 20 - 5 = 15 (operator + dievaluasi dulu)");
        System.out.println("3. 25 > 15 = true        (operator > dievaluasi terakhir)");


        // - Evaluasi: (x + y) > (z - 5) && x < z
        // - Tunjukkan bagaimana tanda kurung mengubah evaluasi
        System.out.println("Evaluasi (x + y) > (z - 5) && x < z ");
        System.out.println("Hasil = " + ((x + y) > (z - 5) && x < z));
        System.out.println("Hasil = " + (x + y > z - 5 && x < z));
        System.out.println("hasil tetap sama");

        // - Buat ekspresi kompleks:(x + y) > (z - 5) && x < z
        // - Prediksi hasilnya, lalu verifikasi
        System.out.println(" ekpresi kompleks (x + y) > (z - 5) && x < z");
        /*
         * Precedence: * > + > > > &&
         *
         * Prediksi step-by-step:
         * 1. x * 2 = 15 * 2 = 30
         * 2. x * 2 + y = 30 + 10 = 40
         * 3. x + 5 = 15 + 5 = 20
         * 4. 40 > 20 = true
         * 5. 10 < 20 = true
         * 6. true && true = true

         */
        System.out.println("  1. x * 2 = " + x + " * 2 = " + (x * 2) + " (perkalian dulu - precedence tertinggi)");
        System.out.println("  2. (x * 2) + y = " + (x * 2) + " + " + y + " = " + (x * 2 + y) + " (penjumlahan)");
        System.out.println("  3. x + 5 = " + x + " + 5 = " + (x + 5) + " (penjumlahan lainnya)");
        System.out.println("  4. " + (x * 2 + y) + " > " + z + " = " + (x * 2 + y > z) + " (perbandingan pertama)");
        System.out.println("  5. " + y + " < " + (x + 5) + " = " + (y < x + 5) + " (perbandingan kedua)");
        System.out.println("  6. " + (x * 2 + y > z) + " && " + (y < x + 5) + " = ? (prediksi: true && true = true)");

        // ===== PRECEDENCE OPERATOR LOGIKA =====
        System.out.println("\\n=== PRECEDENCE OPERATOR LOGIKA ===");

        // Latihan 3: Memahami precedence operator logika
        // - Buat variabel boolean: p = true, q = false, r = true
        boolean p = true;
        boolean q = false;
        boolean r = true;

        // - Evaluasi: p && q || r
        // - Jelaskan mengapa && memiliki precedence lebih tinggi dari ||
        System.out.println("Evalusai p && q || r");
        System.out.println("p && q || r: " + (p && q || r));
        System.out.println("Penjelasan: && memiliki precedence lebih tinggi dari ||");
        System.out.println("Jadi evaluasi menjadi: (p && q) || r = (true && false) || true = false || true = true");


        // - Evaluasi: p || q && r
        // - Bandingkan dengan hasil sebelumnya
        System.out.println("Evaluasi p || q && r");
        System.out.println("p || q && r: " + (p || q && r));
        System.out.println("Evaluasi: p || (q && r) = true || (false && true) = true || false = true");


        // - Evaluasi: !p && q || r
        // - Tunjukkan bagaimana NOT (!) memiliki precedence tertinggi
        System.out.println("Evaluasi !p && q || r");
        System.out.println("!p && q || r: " + (!p && q || r));
        System.out.println("NOT (!) memiliki precedence tertinggi");
        System.out.println("Evaluasi: (!p && q) || r = (!true && false) || true = (false && false) || true = false || true = true");

        // - Gunakan tanda kurung untuk mengubah evaluasi: p && (q || r)
        // - Bandingkan dengan p && q || r
        System.out.println("Evaluasi p && (q || r)");
        System.out.println("p && (q || r): " + (p && (q || r)));
        System.out.println("Dengan kurung: p && (q || r) = true && (false || true) = true && true = true");
        System.out.println("Tanpa kurung: p && q || r = " + (p && q || r) + " (berbeda karena precedence)");

        // ===== TIPE OPERATOR CAMPURAN =====
        System.out.println("\\n=== TIPE OPERATOR CAMPURAN ===");

        // Latihan 4: Menggabungkan operator aritmatika, perbandingan, dan logika
        // - Buat variabel: num1 = 25, num2 = 15, num3 = 30
        int num1 = 25;
        int num2 = 15;
        int num3 = 30;

        // - Evaluasi: num1 > num2 + 5 && num3 / 2 < num1
        // - Uraikan urutan evaluasi lengkap
        System.out.println("Evaluasi num1 > num2 + 5 && num3 / 2 < num1");
        System.out.println("Hasil: " + (num1 > num2 + 5 && num3 / 2 < num1));
        System.out.println("Urutan evaluasi:");
        System.out.println("1. Aritmatika: num2 + 5 = 15 + 5 = 20");
        System.out.println("2. Aritmatika: num3 / 2 = 30 / 2 = 15");
        System.out.println("3. Perbandingan: num1 > 20 = 25 > 20 = true");
        System.out.println("4. Perbandingan: 15 < num1 = 15 < 25 = true");
        System.out.println("5. Logika: true && true = true");

        // - Evaluasi: num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10
        // - Tunjukkan evaluasi step-by-step
        System.out.println("Evaluasi num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10");
        System.out.println("Hasil: " + (num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10));
        System.out.println("Step-by-step:");
        System.out.println("1. Aritmatika: num1 + num2 = 25 + 15 = 40");
        System.out.println("2. Aritmatika: num3 - num1 = 30 - 25 = 5");
        System.out.println("3. Perbandingan: 40 > 30 = true");
        System.out.println("4. Perbandingan: 5 < 10 = true");
        System.out.println("5. Perbandingan: num2 > 10 = 15 > 10 = true");
        System.out.println("6. Logika (AND dulu): true && true = true");
        System.out.println("7. Logika (OR): true || true = true");

        // - Gunakan tanda kurung untuk memaksa evaluasi berbeda: (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10
        // - Bandingkan hasil dan jelaskan perbedaannya
        System.out.println("Dengan kurung: (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10");
        System.out.println("Hasil: " + ((num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10));
        System.out.println("Perbedaan: Kurung memaksa OR dievaluasi dulu, lalu AND");
        System.out.println("Evaluasi: (true || true) && true = true && true = true");

        // ===== UNARY OPERATORS DAN PRECEDENCE =====
        System.out.println("\\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        // Latihan 5: Unary operators dengan operasi lain
        // - Buat variabel: value = 8
        int value = 8;

        // - Evaluasi: ++value * 2
        // - Jelaskan operasi mana yang terjadi lebih dulu
        System.out.println("Evaluasi ++value * 2 (value awal = 8)");
        System.out.println("Hasil: " + (++value * 2));
        System.out.println("Pre-increment (++) memiliki precedence lebih tinggi dari *");
        System.out.println("Operasi: value menjadi 9 dulu, lalu 9 * 2 = 18");
        System.out.println("Value sekarang: " + value);

        // - Reset value ke 8, lalu evaluasi: value++ * 2
        // - Bandingkan dengan hasil sebelumnya
        value = 8;
        System.out.println("Reset value ke 8, evaluasi value++ * 2");
        System.out.println("Hasil: " + (value++ * 2));
        System.out.println("Post-increment terjadi setelah operasi perkalian");
        System.out.println("Operasi: 8 * 2 = 16, lalu value menjadi 9");
        System.out.println("Value sekarang: " + value);

        // - Reset value ke 8, lalu evaluasi: 2 * ++value
        // - Amati urutan evaluasi
        value = 8;
        System.out.println("Reset value ke 8, evaluasi 2 * ++value");
        System.out.println("Hasil: " + (2 * ++value));
        System.out.println("Pre-increment terjadi dulu: value menjadi 9");
        System.out.println("Lalu perkalian: 2 * 9 = 18");
        System.out.println("Value sekarang: " + value);

        // - Reset value ke 8, lalu evaluasi: -value + 10
        // - Tunjukkan bagaimana unary minus memiliki precedence tinggi
        value = 8;
        System.out.println("Reset value ke 8, evaluasi -value + 10");
        System.out.println("Hasil: " + (-value + 10));
        System.out.println("Unary minus (-) memiliki precedence tinggi");
        System.out.println("Operasi: -8 + 10 = 2");
        System.out.println("Value tetap: " + value);

        // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
        System.out.println("\\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        // Latihan 6: Operator assignment dan precedence
        // - Buat variabel: a = 5, b = 10
        int a1 = 5;
        int b2 = 10;

        // - Evaluasi dan jelaskan: a += b * 2
        // - Tunjukkan bahwa aritmatika terjadi sebelum assignment
        System.out.println("Evaluasi a += b * 2 (a=5, b=10)");
        System.out.println(a1 += b2 * 2);
        System.out.println("Hasil a: " + a1);
        System.out.println("Aritmatika terjadi dulu: b * 2 = 10 * 2 = 20");
        System.out.println("Lalu assignment: a = a + 20 = 5 + 20 = 25");

        // - Reset a ke 5, lalu evaluasi: a *= b + 3
        // - Jelaskan urutan evaluasi
        a1 = 5;
        System.out.println("Reset a ke 5, evaluasi a *= b + 3");
       System.out.println( a1 *= b2 + 3);
        System.out.println("Hasil a: " + a1);
        System.out.println("Urutan evaluasi:");
        System.out.println("1. Aritmatika: b + 3 = 10 + 3 = 13");
        System.out.println("2. Assignment: a = a * 13 = 5 * 13 = 65");

        // - Evaluasi: a = b > 5 ? b * 2 : b / 2
        // - Tunjukkan bagaimana ternary operator bekerja dengan assignment
        System.out.println("Evaluasi a = b > 5 ? b * 2 : b / 2");
        a1 = b2 > 5 ? b2 * 2 : b2 / 2;
        System.out.println("Hasil a: " + a1);
        System.out.println("Ternary operator evaluasi:");
        System.out.println("1. Kondisi: b > 5 = 10 > 5 = true");
        System.out.println("2. Karena true, ambil b * 2 = 10 * 2 = 20");
        System.out.println("3. Assignment: a = 20");

        // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
        System.out.println("\\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        // Latihan 7: Menggunakan tanda kurung untuk mengontrol evaluasi
        // - Buat variabel: a = 8, b = 4, c = 2, d = 6
        int a0 = 8, b1 = 4, c2 = 2, d = 6;

        // - Bandingkan hasil dari: a + b * c - d dan (a + b) * (c - d)
        // - Tunjukkan langkah kalkulasi untuk keduanya
        System.out.println("Perbandingan: a + b * c - d vs (a + b) * (c - d)");
        System.out.println("Tanpa kurung: a + b * c - d = " + (a0 + b1 * c2 - d));
        System.out.println("Langkah: 8 + (4 * 2) - 6 = 8 + 8 - 6 = 10");

        System.out.println("Dengan kurung: (a + b) * (c - d) = " + ((a0 + b1) * (c2 - d)));
        System.out.println("Langkah: (8 + 4) * (2 - 6) = 12 * (-4) = -48");

        // - Bandingkan hasil dari: a > b && c < d || a == b dan a > b && (c < d || a == b)
        // - Jelaskan bagaimana tanda kurung mengubah logika
        System.out.println("Perbandingan logika:");
        System.out.println("Tanpa kurung: a > b && c < d || a == b = " + (a0 > b1 && c2 < d || a0 == b1));
        System.out.println("Evaluasi: (8 > 4) && (2 < 6) || (8 == 4) = true && true || false = true || false = true");

        System.out.println("Dengan kurung: a > b && (c < d || a == b) = " + (a0 > b1 && (c2 < d || a0 == b1)));
        System.out.println("Evaluasi: (8 > 4) && ((2 < 6) || (8 == 4)) = true && (true || false) = true && true = true");
        System.out.println("Dalam kasus ini hasilnya sama, tapi logika evaluasi berbeda");

        // - Buat ekspresi nested kompleks menggunakan beberapa level tanda kurung
        // - Contoh: ((a + b) * c) / (d - 2) > (a - b)
        // - Tunjukkan evaluasi step-by-step
        System.out.println("Ekspresi nested kompleks: ((a + b) * c) / (d - 2) > (a - b)");
        boolean result = ((a0 + b1) * c2) / (d - 2) > (a0 - b1);
        System.out.println("Hasil: " + result);
        System.out.println("Step-by-step evaluasi:");
        System.out.println("1. Kurung dalam: (a + b) = (8 + 4) = 12");
        System.out.println("2. Kurung dalam: (d - 2) = (6 - 2) = 4");
        System.out.println("3. Kurung dalam: (a - b) = (8 - 4) = 4");
        System.out.println("4. Perkalian: 12 * c = 12 * 2 = 24");
        System.out.println("5. Pembagian: 24 / 4 = 6");
        System.out.println("6. Perbandingan: 6 > 4 = true");
    }
}