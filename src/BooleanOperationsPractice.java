public class BooleanOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator boolean, operasi logika, dan evaluasi short-circuit.
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: Berlatih operator AND (&&)
        // - Buat variabel boolean: isLoggedIn = true, hasPermission = false
        boolean isLoggedIn = true;
        boolean hasPermission = false;

        // - Gunakan operator AND untuk mengecek apakah user bisa akses admin panel (kedua kondisi harus true)
        boolean aksesadminpanel= isLoggedIn && hasPermission;
        System.out.println(" User bisa akses: " +aksesadminpanel );

        // - Test keempat kombinasi operator AND:
        // true && true, true && false, false && true, false && false
        System.out.println("true && true = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false = " + (false && false));

        // Latihan 2: Berlatih operator OR (||)
        // - Buat variabel boolean: isWeekend = false, isHoliday = true

        boolean isWeekend = false;
        boolean isHoliday = true;

        // - Gunakan operator OR untuk mengecek apakah hari libur (salah satu kondisi bisa true)
        boolean harilibur = isWeekend || isHoliday;
        System.out.println("Apakah hari libur: " + harilibur);

        // - Test keempat kombinasi operator OR:
        // true || true, true || false, false || true, false || false
        System.out.println("true || true = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false = " + (false || false));


        // Latihan 3: Berlatih operator NOT (!)
        // - Buat variabel boolean: isRaining = true
        boolean isRaining =true;
        // - Gunakan operator NOT untuk membuat variabel 'isSunny'
        boolean isSunny = ! isRaining;

        // - Terapkan operator NOT dua kali (!(!isRaining)) dan amati hasilnya
        boolean doubleNot = !(!isRaining);
        System.out.println("Double NOT (!(!isRaining)): " + doubleNot + " (sama dengan nilai asli)");


        // - Gunakan NOT dengan perbandingan: !(5 > 3) dan jelaskan hasilnya
        boolean banding = !(5 > 3);
        System.out.println("!(5 > 3) = " + banding + " (karena 5 > 3 adalah true, maka NOT-nya adalah false)");

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        // Latihan 4: Gabungkan beberapa operator boolean
        // - Buat variabel untuk evaluasi siswa
        // attendanceGood = true, gradesHigh = false, behaviorGood = true
        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;


        // - Buat ekspresi untuk "siswa outstanding": attendanceGood && gradesHigh && behaviorGood
        boolean studentOutstanding = attendanceGood && gradesHigh && behaviorGood;
        System.out.println("Siswa outstanding: " + studentOutstanding);

        // - Buat ekspresi untuk "siswa memuaskan": attendanceGood && (gradesHigh || behaviorGood)
        boolean studentSatisfactory = attendanceGood && (gradesHigh || behaviorGood);
        System.out.println("Siswa memuaskan: " + studentSatisfactory);

        // - Buat ekspresi untuk "perlu perbaikan": !attendanceGood || !behaviorGood
        boolean needsImprovement = !attendanceGood || !behaviorGood;
        System.out.println("Perlu perbaikan: " + needsImprovement);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Sistem kontrol akses
        // - Buat variabel untuk sistem keamanan
        // hasKeyCard = true, knowsPassword = false, isAuthorizedTime = true, isEmergency = false
        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        // - Buat logika untuk akses normal: hasKeyCard && knowsPassword && isAuthorizedTime
        boolean normal = hasKeyCard && knowsPassword && isAuthorizedTime;
        System.out.println("Akses normal: " + normal);


        // - Buat logika untuk akses darurat: isEmergency || (hasKeyCard && isAuthorizedTime)
        boolean aksesdarurat = isEmergency || (hasKeyCard && isAuthorizedTime);
        System.out.println("Akses darurat: " + aksesdarurat);

        // - Buat logika untuk akses ditolak: !(akses normal OR akses darurat)
        boolean aksesDitolak = !(normal || aksesdarurat);
        System.out.println("Akses ditolak: " + aksesDitolak);

        // Latihan 6: Pengambilan keputusan berdasarkan cuaca
        // - Buat variabel kondisi cuaca
        // isRaining = false, isSnowing = true, temperature = -5, isCloudy = true
        boolean isRainingWeather = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        // - Tentukan apakah cuaca bagus untuk aktivitas outdoor
        // Cuaca bagus: tidak hujan AND tidak salju AND suhu > 0
        boolean bagusuntukkOutdoor = !isRainingWeather && !isSnowing && temperature > 0;
        System.out.println("Cuaca bagus untuk outdoor: " + bagusuntukkOutdoor);

        // - Tentukan apakah Anda butuh payung: isRaining OR (isCloudy AND temperature > 20)
        boolean butuhpayung = isRainingWeather || (isCloudy && temperature > 20);
        System.out.println("Butuh payung: " + butuhpayung);

        // - Tentukan apakah jalan mungkin berbahaya: isSnowing OR (isRaining AND temperature < 5)
        boolean jalanbahaya = isSnowing || (isRainingWeather && temperature < 5);
        System.out.println("Jalan berbahaya: " + jalanbahaya);
        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\\n=== EVALUASI SHORT-CIRCUIT ===");

        // Latihan 7: Demonstrasikan perilaku short-circuit dengan AND
        // - Buat variabel: a = 5, b = 0
        int a = 5;
        int b = 0;

        // - Buat ekspresi boolean: (b != 0) && (a / b > 2)
        // Ini TIDAK seharusnya menyebabkan division by zero karena evaluasi short-circuit
        boolean safeAndExpression = (b != 0) && (a / b > 2);
        System.out.println("Ekspresi AND aman: " + safeAndExpression);
        System.out.println("// Karena (b != 0) adalah false, bagian kedua (a / b > 2) tidak dievaluasi");

        // - Buat ekspresi lain: (b == 0) || (a / b > 2)
        // Ini juga TIDAK seharusnya menyebabkan division by zero karena evaluasi short-circuit
        boolean safeOrExpression = (b == 0) || (a / b > 2);
        System.out.println("Ekspresi OR aman: " + safeOrExpression);
        System.out.println("// Karena (b == 0) adalah true, bagian kedua (a / b > 2) tidak dievaluasi");

        // - Jelaskan dalam komentar mengapa ekspresi ini aman
        /*
         * Ekspresi ini aman karena evaluasi short-circuit:
         * - Pada operator AND (&&): jika kondisi pertama false, kondisi kedua tidak dievaluasi
         * - Pada operator OR (||): jika kondisi pertama true, kondisi kedua tidak dievaluasi
         * Hal ini mencegah terjadinya division by zero error
         */

        // Latihan 8: Short-circuit dengan pemanggilan method (simulasi)
        // - Buat variabel untuk simulasi operasi mahal
        // expensiveCheck1 = false, expensiveCheck2 = true
        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        // - Simulasikan AND short-circuit: expensiveCheck1 && expensiveCheck2
        // Tambahkan komentar tentang "method" mana yang akan dipanggil
        boolean andShortCircuit = expensiveCheck1 && expensiveCheck2;
        System.out.println("AND short-circuit: " + andShortCircuit);
        System.out.println("// Hanya expensiveCheck1 yang dievaluasi (false), expensiveCheck2 tidak dievaluasi");

        // - Simulasikan OR short-circuit: expensiveCheck2 || expensiveCheck1
        // Tambahkan komentar tentang "method" mana yang akan dipanggil
        boolean orShortCircuit = expensiveCheck2 || expensiveCheck1;
        System.out.println("OR short-circuit: " + orShortCircuit);
        System.out.println("// Hanya expensiveCheck2 yang dievaluasi (true), expensiveCheck1 tidak dievaluasi");

        // ===== RINGKASAN HASIL =====
        System.out.println("\n=== RINGKASAN HASIL ===");
        System.out.println("Praktik operasi Boolean telah selesai!");
        System.out.println("Short-circuit evaluation membantu meningkatkan efisiensi dan mencegah error.");
    }
}