public class MathOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Matematika
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
         * operator aritmatika dan memahami berbagai operasi numerik.
         */

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");
        //Latihan 1: Berlatih operasi aritmatika dasar"
        // - Deklarasikan dua integer: num1 = 25, num2 = 4
        int num1 = 25;
        int num2 = 4;
        int penjumlahan = num1 + num2;
        int pengurangan = num1 - num2;
        int perkalian = num1 * num2;
        int pembagian = num1 / num2;
        int modulus = num1 % num2;

        System.out.println("num1 =" + num1 + "num2 = " + num2);
        System.out.println("penjumlahan: " + num1 + "+" + num2 + "=" + penjumlahan);
        System.out.println("Pengurangan: " + num1 + "-" + num2 + "=" + pengurangan);
        System.out.println("perkalian: " + num1 + "x" + num2 + "=" + perkalian);
        System.out.println("Pembagian: " + num1 + "-" + num2 + "=" + pembagian);
        System.out.println("modulus: " + num1 + "%" + num2 + "=" + modulus);


        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        int pembagian1 = 17 / 5;
        int angka1 = 17;
        int angka2 = 5;
        int pembagianInteger = angka1/angka2;
        // - Lakukan pembagian floating-point: 17.0 / 5 dan simpan hasilnya
        double a = 17.0;
        double b = 5;
        double pembagianDouble = a/b;
        // - Konversi integer ke double sebelum pembagian: (double)17 / 5 dan simpan hasilnya
        int nilai1 =17;
        double convertnilai = nilai1;
        int nilai2=5;
        double hasil = (double) nilai1 / nilai2;

        // - Print ketiga hasil pembagian dan amati perbedaannya
        System.out.println(" pembagian 17/5 = " + pembagianInteger);
        System.out.println(" hasil bagi floating dari 17.0/5 = " + pembagianDouble);
        System.out.println(" hasil convert 17/5 " + hasil);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\\n=== KALKULASI PRAKTIS ===");

        // Latihan 3: Selesaikan masalah dunia nyata menggunakan operator aritmatika
        // - Hitung luas persegi panjang dengan panjang 12.5 dan lebar 8.3
        double panjang =12.5;
        double lebar = 8.3;
        double luas= panjang*lebar;
        System.out.println("panjang = " +panjang );
        System.out.println("lebar = " + lebar );
        System.out.println("Luas = " + luas  );


        // - Hitung keliling persegi panjang yang sama
         double panjang1 = 12.5;
         double lebar2 = 8.3;
         double kelilingPersegi= 2*(panjang1*lebar2);
        System.out.println("panjang = " +panjang );
        System.out.println("lebar = " + lebar );
        System.out.println("keliling = " + kelilingPersegi  );


        // - Hitung total harga: 3 barang dengan harga $15.99 masing-masing, dengan pajak 8%

        double barang1= 15.99;
        double barang2= 15.99;
        double barang3= 15.99;
        double pajak=8.0;
double hargaTotal= barang1+barang2+barang3;
double hargaSetelahPajak= (hargaTotal*(pajak/100) );

System.out.println("total harga barang = " + hargaTotal);
System.out.println("harga setjalah pajak = " + hargaSetelahPajak);
        // - Konversi suhu dari Celsius ke Fahrenheit menggunakan rumus: F = (C * 9/5) + 32
        // Gunakan Celsius = 25
        System.out.print("Masukan suhu dalam celcius: ");
        double suhufahrenheit = 25;
        double suhucelcius = (suhufahrenheit * 9/5) +32;
        System.out.println(suhufahrenheit + "°F = " +suhucelcius + "°C");

        // - Hitung berapa minggu penuh dalam 50 hari dan berapa hari sisanya
        int totalhari=50;
        int satuminggu=7;
        int totalminggu= totalhari/satuminggu;
        int harisisa=totalhari%totalminggu;
        System.out.println("Total hari= "+totalhari);
        System.out.println("Total Minggu= "+ totalminggu);
        System.out.println("Sisa hari= " + harisisa);



        // - Print semua kalkulasi dengan label dan format yang sesuai

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\\n=== KALKULASI KOMPLEKS ===");

        // Latihan 4: Berlatih ekspresi matematika yang kompleks
        // - Hitung jarak menggunakan rumus: jarak = kecepatan * waktu
        // Gunakan kecepatan = 65.5 km/jam dan waktu = 2.75 jam
        double kecepatan=65.5;
        double waktu=2.75;
        double jarak= kecepatan * waktu;
        System.out.println("Kecepatan= " + kecepatan + "Km/jam");
        System.out.println("waktu= " + waktu+ "jam");
        System.out.println("Jarak= " + jarak+ "Km");


        // - Hitung bunga majemuk menggunakan rumus sederhana: jumlah = pokok * (1 + suku_bunga) ^ waktu
        // Gunakan Math.pow() untuk perpangkatan
        // pokok = 1000, suku_bunga = 0.05 (5%), waktu = 3 tahun
        double pokok=1000;
        double sukuBunga=0.05;
        int waktu1=3;
        double bungamajemuk= pokok* Math.pow((1 + sukuBunga), waktu1);
        System.out.println("Pokok      : Rp " + pokok);
        System.out.println("Suku bunga : " +(sukuBunga*100));
        System.out.println("Waktu      : " + waktu1 +" Tahun");
        System.out.println("Hasil: Rp " + bungamajemuk);



        // - Hitung rata-rata dari lima nilai ujian: 85, 92, 78, 96, 88
        double ujian1=85;
        double ujian2=92;
        double ujian3=78;
        double ujian4=96;
        double ujian5=88;
        double totalnilai= ujian1+ujian2+ujian3+ujian4+ujian5;
        double ratanilaiujian= totalnilai/5;
        System.out.println("Nilai ujian 1= " +ujian1);
        System.out.println("Nilai ujian 2= " +ujian2);
        System.out.println("Nilai ujian 3= " +ujian3);
        System.out.println("Nilai ujian 4= " +ujian4);
        System.out.println("Nilai ujian 5= " +ujian5);
        System.out.println("Rata-rata Nilai ujian= "+String.format("%2f", ratanilaiujian));



        // - Print semua hasil dengan format yang proper (pertimbangkan menggunakan String.format())
    }
}
