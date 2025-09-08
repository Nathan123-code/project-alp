import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MealMate {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String[][] makanan = bacaFile();
        System.out.println(
                " __          __    _                                _           __  __               _  __  __         _         _  _  _ \r\n"
                        + //
                        " \\ \\        / /   | |                              | |         |  \\/  |             | ||  \\/  |       | |       | || || |\r\n"
                        + //
                        "  \\ \\  /\\  / /___ | |  ___  ___   _ __ ___    ___  | |_  ___   | \\  / |  ___   __ _ | || \\  / |  __ _ | |_  ___ | || || |\r\n"
                        + //
                        "   \\ \\/  \\/ // _ \\| | / __|/ _ \\ | '_ ` _ \\  / _ \\ | __|/ _ \\  | |\\/| | / _ \\ / _` || || |\\/| | / _` || __|/ _ \\| || || |\r\n"
                        + //
                        "    \\  /\\  /|  __/| || (__| (_) || | | | | ||  __/ | |_| (_) | | |  | ||  __/| (_| || || |  | || (_| || |_|  __/|_||_||_|\r\n"
                        + //
                        "     \\/  \\/  \\___||_| \\___|\\___/ |_| |_| |_| \\___|  \\__|\\___/  |_|  |_| \\___| \\__,_||_||_|  |_| \\__,_| \\__|\\___|(_)(_)(_)\r\n"
                        + //
                        "                                                                                                                         \r\n"
                        + //
                        "                                                                                                                         ");
        System.out.println(
                "Aplikasi MealMate ini membantu mengatur pola makan Anda munuju target yang diinginkan. Masukkan input agar Aplikasi ini bisa membantu Anda!");
        System.out.println();

        double beratBadan = 0;
        double tinggiBadan = 0;
        int usia = 0;
        String jenisKelamin = "";
        String goal = "";
        String intensitasOlahraga = "";
        int pembagi = 0;

        do {
            try {
                System.out.print("Masukkan berat badan Anda (kg): ");
                beratBadan = s.nextDouble();
            } catch (Exception e) {
                System.out.println("Jawaban tidak valid");
                s.next();

            }
            if (beratBadan < 1 || beratBadan >= 150) {
                System.out.println("Jawaban tidak valid!");
            }
        } while (beratBadan < 1 || beratBadan >= 150);

        do {
            try {
                System.out.print("Masukkan tinggi badan Anda (cm): ");
                tinggiBadan = s.nextDouble();
            } catch (Exception e) {
                System.out.println("Jawaban tidak valid!");
                s.next();
            }
            if (tinggiBadan < 1 || tinggiBadan >= 250) {
                System.out.println("Jawaban tidak valid!");
            }
        } while (tinggiBadan < 1 || tinggiBadan >= 250);

        do {
            try {
                System.out.print("Masukkan usia Anda (tahun): ");
                usia = s.nextInt();
                s.nextLine();
            } catch (Exception e) {
                System.out.println("Jawaban tidak valid");
                s.next();
            }
            if (usia < 1 || usia >= 100) {
                System.out.println("Jawaban tidak valid!");
            }
        } while (usia < 1 || usia >= 100);

        System.out.print("Masukkan jenis kelamin Anda (pria/wanita): ");
        jenisKelamin = s.next() + s.nextLine();

        System.out.print("Masukkan alergi Anda (pisahkan dengan koma jika lebih dari satu, enter bila tidak ada): ");
        String alergi = s.nextLine();

        do {
            try {
                System.out.print("tentukan tujuan anda (naik/turun/pertahankan): ");
                goal = s.next() + s.nextLine();
            } catch (Exception e) {
                System.out.println("Jawaban tidak valid");
                s.next();
            }
            if (!goal.equalsIgnoreCase("naik") && !goal.equalsIgnoreCase("turun")
                    && !goal.equalsIgnoreCase("pertahankan")) {
                System.out.println("Jawaban tidak valid!");
            }
        } while (!goal.equalsIgnoreCase("naik") && !goal.equalsIgnoreCase("turun")
                && !goal.equalsIgnoreCase("pertahankan"));

        do {
            try {
                System.out.print("Masukkan intensitas olahraga Anda (rendah/sedang/tinggi): ");
                intensitasOlahraga = s.next() + s.nextLine();
            } catch (Exception e) {
                System.out.println("Jawaban tidak valid!");
                s.next();
            }
            if (!intensitasOlahraga.equalsIgnoreCase("rendah") && !intensitasOlahraga.equalsIgnoreCase("sedang")
                    && !intensitasOlahraga.equalsIgnoreCase("tinggi")) {
                System.out.println("Jawaban tidak valid!");
            }
        } while (!intensitasOlahraga.equalsIgnoreCase("rendah") && !intensitasOlahraga.equalsIgnoreCase("sedang")
                && !intensitasOlahraga.equalsIgnoreCase("tinggi"));

        do {
            try {
                System.out.print("Mau makan berapa kali/hari? ");
                pembagi = s.nextInt();
                s.nextLine();
            } catch (Exception e) {
                System.out.println("Jawaban tidak valid!");
                s.next();
            }
            if (pembagi < 0 || pembagi > 6) {
                System.out.println("Jawaban tidak valid!");
            }
        } while (pembagi < 0 || pembagi > 6);

        double beratBadanIdeal = hitungBeratBadanIdeal(tinggiBadan, jenisKelamin);
        double bmi = hitungBMI(beratBadan, tinggiBadan);
        double bmr = hitungBMR(beratBadan, tinggiBadan, usia, jenisKelamin, intensitasOlahraga);
        System.out.println();

        double bmr2 = bmr;

        if (goal.equalsIgnoreCase("turun")) {
            bmr2 -= 500;
        } else if (goal.equalsIgnoreCase("naik")) {
            bmr2 += 500;
        }

        System.out.println(
                "   _____                                _      _____                   _  _  _    _                       \r\n"
                        + //
                        "  / ____|                              | |    / ____|                 | |(_)| |  (_)                    _ \r\n"
                        + //
                        " | |     _   _  _ __  _ __  ___  _ __  | |_  | |      ___   _ __    __| | _ | |_  _   ___   _ __   ___ (_)\r\n"
                        + //
                        " | |    | | | || '__|| '__|/ _ \\| '_ \\ | __| | |     / _ \\ | '_ \\  / _` || || __|| | / _ \\ | '_ \\ / __|   \r\n"
                        + //
                        " | |____| |_| || |   | |  |  __/| | | || |_  | |____| (_) || | | || (_| || || |_ | || (_) || | | |\\__ \\ _ \r\n"
                        + //
                        "  \\_____|\\__,_||_|   |_|   \\___||_| |_| \\__|  \\_____|\\___/ |_| |_| \\__,_||_| \\__||_| \\___/ |_| |_||___/(_)\r\n"
                        + //
                        "                                                                                                          \r\n"
                        + //
                        "                                                                                                          ");
        System.out.println();

        Beratbadan(bmi, bmr);

        double kalori = (bmr2 / pembagi);
        if (pembagi == 0) {
            System.out.println("Jumlah makan per hari tidak bisa nol. Menggunakan default satu kali makan per hari");
            ;
            pembagi = 1;
        }

        if (bmi < 18.5) {
            System.out.println("Anda berada dalam kategori Underweight berdasarkan BMI.");
        } else if (bmi >= 18.5 && bmi < 24.9) {
            System.out.println("Anda berada dalam kategori Normal weight berdasarkan BMI.");
        } else if (bmi >= 25 && bmi < 29.9) {
            System.out.println("Anda berada dalam kategori Overweight berdasarkan BMI.");
        } else {
            System.out.println("Anda berada dalam kategori Obesity berdasarkan BMI.");
        }

        if (beratBadan > beratBadanIdeal) {
            System.out.println("Berat badan Anda terlalu berat.");
        } else if (beratBadan < beratBadanIdeal) {
            System.out.println("Berat badan Anda terlalu ringan.");
        } else {
            System.out.println("Berat badan Anda ideal.");
        }
        System.out.println();

        System.out.println(" __     __                    _____                _         \r\n" + //
                " \\ \\   / /                   / ____|              | |      _ \r\n" + //
                "  \\ \\_/ /___   _   _  _ __  | |  __   ___    __ _ | | ___ (_)\r\n" + //
                "   \\   // _ \\ | | | || '__| | | |_ | / _ \\  / _` || |/ __|   \r\n" + //
                "    | || (_) || |_| || |    | |__| || (_) || (_| || |\\__ \\ _ \r\n" + //
                "    |_| \\___/  \\__,_||_|     \\_____| \\___/  \\__,_||_||___/(_)\r\n" + //
                "                                                             \r\n" + //
                "                                                             ");

        System.out.println("Berat badan ideal untukmu: " + beratBadanIdeal + " kg");
        System.out.println("BMI ideal: 18.5 - 24.9");
        System.out.println("Kalori yang harus Anda makan setiap harinya sebanyak " + Math.ceil(bmr2));
        System.out.println("Anda harus makan sebanyak " + Math.ceil(kalori) + " kalori setiap makan");

        showMakronutrisi(bmr);

        System.out.println();

        tampilkanRekomendasiOlahraga(intensitasOlahraga);

        System.out.println();
        while (true) {
            System.out.print("Apakah Anda mau melihat rekomendasi makanan?(Y/N) ");
            String yesno2 = s.next();
            if (yesno2.equalsIgnoreCase("y") || yesno2.equalsIgnoreCase("ya") || yesno2.equalsIgnoreCase("yes")) {
                showMakanan(beratBadan, beratBadanIdeal, s, alergi, bmr, makanan);
                break;
            } else if (yesno2.equalsIgnoreCase("n") || yesno2.equalsIgnoreCase("tidak")
                    || yesno2.equalsIgnoreCase("no")) {
                break;
            } else {
                System.out.println("Jawaban tidak valid!");
                continue;
            }

        }

        System.out.println();
        System.out.println("  _______ _                 _     __     __         _ _ _ \r\n" + //
                " |__   __| |               | |    \\ \\   / /        | | | |\r\n" + //
                "    | |  | |__   __ _ _ __ | | __  \\ \\_/ /__  _   _| | | |\r\n" + //
                "    | |  | '_ \\ / _` | '_ \\| |/ /   \\   / _ \\| | | | | | |\r\n" + //
                "    | |  | | | | (_| | | | |   <     | | (_) | |_| |_|_|_|\r\n" + //
                "    |_|  |_| |_|\\__,_|_| |_|_|\\_\\    |_|\\___/ \\__,_(_|_|_)\r\n" + //
                "                                                          \r\n" + //
                "                                                          ");


                System.out.println("Algorithm and Programming class B");
                System.out.println("informatika UC 2024/2025");
                System.out.println("Made by Nathan & Daniel");;
        s.close();
    }

    public static String[][] bacaFile() {
        String namaFile = "makanan ALP.txt";
        ArrayList<String[]> data = new ArrayList<>();
        try (BufferedReader baca = new BufferedReader(new FileReader(namaFile))) {
            String line;
            while ((line = baca.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    data.add(line.split(","));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        String[][] Array = new String[data.size()][]; 
        data.toArray(Array);
        return Array;
    }

    public static void showMakronutrisi(double bmr) {
        System.out.println();
        System.out.println("--- Makronutrisi yang Anda Perlukan Setiap Makan ---");
        double karbohidrat = Karbohidrat(bmr);
        double protein = Protein(bmr);
        double lemak = Lemak(bmr);
        System.out.println();
        Makronutrisi(karbohidrat, protein, lemak);
        System.out.println();
    }   

    public static double hitungBeratBadanIdeal(double tinggiBadan, String jenisKelamin) {
        if (jenisKelamin.equalsIgnoreCase("pria")) {
            return (tinggiBadan - 100) - ((tinggiBadan - 100) * 0.1);
        } else if (jenisKelamin.equalsIgnoreCase("wanita")) {
            return (tinggiBadan - 100) - ((tinggiBadan - 100) * 0.15);
        } else {
            System.out.println("Jenis kelamin tidak valid, menggunakan default untuk pria.");
            return (tinggiBadan - 100) - ((tinggiBadan - 100) * 0.1);
        }
    }

    public static double hitungBMI(double beratBadan, double tinggiBadan) {
        double tinggiMeter = tinggiBadan / 100;
        return beratBadan / (tinggiMeter * tinggiMeter);
    }

    public static double hitungBMR(double beratBadan, double tinggiBadan, int usia, String jenisKelamin,
            String intensitasOlahraga) {
        double bmr;
        if (jenisKelamin.equalsIgnoreCase("pria")) {
            bmr = 88.362 + (13.397 * beratBadan) + (4.799 * tinggiBadan) - (5.677 * usia);
        } else {
            bmr = 447.593 + (9.247 * beratBadan) + (3.098 * tinggiBadan) - (4.330 * usia);
        }
        switch (intensitasOlahraga.toLowerCase()) {
            case "rendah":
                return bmr * 1.2;
            case "sedang":
                return bmr * 1.55;
            case "tinggi":
                return bmr * 1.725;
            default:
                return bmr * 1.2;
        }
    }

    public static void Beratbadan(double bmi, double bmr) {

        System.out.println("BMI: " + bmi);
        System.out.println("BMR: " + Math.ceil(bmr) + " kalori/hari");
    }

    public static double Karbohidrat(double kalori) {
        double karbohidrat = kalori * 0.65 / 4;
        return karbohidrat;
    }

    public static double Protein(double kalori) {
        double protein = kalori * 0.15 / 4;
        return protein;
    }

    public static double Lemak(double kalori) {
        double lemak = kalori * 0.2 / 9;
        return lemak;
    }

    public static void Makronutrisi(double karbohidrat, double protein, double lemak) {
        System.out.println("Karbohidrat: " + Math.ceil(karbohidrat) + " gram/hari");
        System.out.println("Protein: " + Math.ceil(protein) + " gram/hari");
        System.out.println("Lemak: " + Math.ceil(lemak) + " gram/hari");
    }

    public static void sortKalori(ArrayList<String[]> listMakanan) {
        Collections.sort(listMakanan, new Comparator<String[]>() {

            public int compare(String[] o1, String[] o2) {
                try {

                    int kalori1 = Integer.parseInt(o1[2].trim());
                    int kalori2 = Integer.parseInt(o2[2].trim());
                    return Integer.compare(kalori2, kalori1);

                } catch (NumberFormatException e) {
                    return 0;
                }
            }
        });

        for (int i = 0; i < listMakanan.size(); i++) {
            String[] item = listMakanan.get(i);
            System.out.println(
                    item[2] + " | " + item[3] + " | " + item[4] + " | " + item[5] + " | " + item[6] + " | " + item[0]);
        }
    }

    public static void sortProtein(ArrayList<String[]> listMakanan) {
        Collections.sort(listMakanan, new Comparator<String[]>() {

            public int compare(String[] o1, String[] o2) {
                try {

                    double protein1 = Double.parseDouble(o1[3].trim());
                    double protein2 = Double.parseDouble(o2[3].trim());
                    return Double.compare(protein2, protein1);

                } catch (NumberFormatException e) {
                    System.err.println("Data invalid di kolom protein: " + e.getMessage());
                    return 0;
                }
            }
        });

        for (int i = 0; i < listMakanan.size(); i++) {
            String[] item = listMakanan.get(i);
            System.out.println(
                    item[2] + " | " + item[3] + " | " + item[4] + " | " + item[5] + " | " + item[6] + " | " + item[0]);
        }
    }

    public static void sortKarbohidrat(ArrayList<String[]> listMakanan) {
        Collections.sort(listMakanan, new Comparator<String[]>() {

            public int compare(String[] o1, String[] o2) {
                try {

                    double karbohidrat1 = Double.parseDouble(o1[4].trim());
                    double karbohidrat2 = Double.parseDouble(o2[4].trim());
                    return Double.compare(karbohidrat2, karbohidrat1);

                } catch (NumberFormatException e) {
                    return 0;
                }
            }
        });

        for (int i = 0; i < listMakanan.size(); i++) {
            String[] item = listMakanan.get(i);
            System.out.println(
                    item[2] + " | " + item[3] + " | " + item[4] + " | " + item[5] + " | " + item[6] + " | " + item[0]);
        }
    }

    public static void sortSerat(ArrayList<String[]> listMakanan) {
        Collections.sort(listMakanan, new Comparator<String[]>() {

            public int compare(String[] o1, String[] o2) {
                try {

                    double serat1 = Double.parseDouble(o1[6].trim());
                    double serat2 = Double.parseDouble(o2[6].trim());
                    return Double.compare(serat2, serat1);

                } catch (NumberFormatException e) {
                    return 0;
                }
            }
        });

        for (int i = 0; i < listMakanan.size(); i++) {
            String[] item = listMakanan.get(i);
            System.out.println(
                    item[2] + " | " + item[3] + " | " + item[4] + " | " + item[5] + " | " + item[6] + " | " + item[0]);
        }
    }

    public static void showMakanan(double beratBadan, double beratBadanIdeal, Scanner s, String alergi, double bmr,
            String[][] makanan) {
        boolean check = true;
        while (check == true) {

            System.out.println(
                    "Rekomendasi kandungan makanan apakah yang ingin anda tahu?\n 1. Karbohidrat\n 2. Protein Hewani\n 3. Protein Nabati\n 4. Sayur\n 5. Buah\n 6. Untuk Diet\n 7. Harga Murah");
            System.out.print("Pilih angka (ketik 0 jika tidak ingin spesifik): ");
            int option = s.nextInt();

            System.out.println();
            if (beratBadan > beratBadanIdeal) {
                tampilkanRekomendasiMakanan("berat", alergi, bmr, makanan, option);
            } else if (beratBadan < beratBadanIdeal) {
                tampilkanRekomendasiMakanan("ringan", alergi, bmr, makanan, option);
            } else {
                tampilkanRekomendasiMakanan("ideal", alergi, bmr, makanan, option);
            }
            System.out.println();
            while (true) {
                System.out.print("Apakah Anda ingin melihat rekomendasi yang lain?(Y/N): ");
                String yesno = s.next();
                if (yesno.equalsIgnoreCase("y") || yesno.equalsIgnoreCase("tidak") || yesno.equalsIgnoreCase("no")) {
                    check = true;
                    break;
                } else if (yesno.equalsIgnoreCase("n") || yesno.equalsIgnoreCase("tidak")
                        || yesno.equalsIgnoreCase("no")) {
                    check = false;
                    break;
                } else {
                    System.out.println("Harus antara y/n!");
                    check = true;
                    continue;
                }
            }

        }
    }

    public static void eliminateAlergi(String alergi, String[][] makanan, String gizi) {
        ArrayList<String[]> listMakanan = new ArrayList<>();
        String[] daftarAlergi = alergi.split(",\\s*");

        for (int i = 0; i < makanan.length; i++) {
            boolean containsAllergen = false;

            if (makanan[i][1].contains(gizi)) {
                if (alergi.isEmpty()) {
                    listMakanan.add(makanan[i]);
                } else if (!alergi.isEmpty()) {
                    for (String alr : daftarAlergi) {
                        if (makanan[i][0].toLowerCase().contains(alr.toLowerCase())) {
                            containsAllergen = true;
                            break;
                        }
                    }
                    if (!containsAllergen) {
                        listMakanan.add(makanan[i]);

                    }
                }
            }
        }
        switch (gizi) {
            default:
                sortKalori(listMakanan);
                break;

            case "Karbohidrat":
                sortKarbohidrat(listMakanan);
                break;

            case "Protein Hewani":
                sortProtein(listMakanan);
                break;

            case "Protein Nabati":
                sortProtein(listMakanan);
                break;

            case "Buah":
                sortSerat(listMakanan);
                break;

            case "Sayur":
                sortSerat(listMakanan);
                break;

            case "Diet":
                sortKalori(listMakanan);
                break;

            case "Murah":
                sortKalori(listMakanan);
                break;
        }

    }

    public static void tampilkanRekomendasiMakanan(String kondisi, String alergi, double kalori, String[][] makanan,
            int option) {

        System.out.println();
        System.out.println(
                "  ______              _   _____                                                   _       _   _               \r\n"
                        + //
                        " |  ____|            | | |  __ \\                                                 | |     | | (_)            _ \r\n"
                        + //
                        " | |__ ___   ___   __| | | |__) |___  ___ ___  _ __ ___  _ __ ___   ___ _ __   __| | __ _| |_ _  ___  _ __ (_)\r\n"
                        + //
                        " |  __/ _ \\ / _ \\ / _` | |  _  // _ \\/ __/ _ \\| '_ ` _ \\| '_ ` _ \\ / _ \\ '_ \\ / _` |/ _` | __| |/ _ \\| '_ \\   \r\n"
                        + //
                        " | | | (_) | (_) | (_| | | | \\ \\  __/ (_| (_) | | | | | | | | | | |  __/ | | | (_| | (_| | |_| | (_) | | | |_ \r\n"
                        + //
                        " |_|  \\___/ \\___/ \\__,_| |_|  \\_\\___|\\___\\___/|_| |_| |_|_| |_| |_|\\___|_| |_|\\__,_|\\__,_|\\__|_|\\___/|_| |_(_)\r\n"
                        + //
                        "                                                                                                              \r\n"
                        + //
                        "                                                                                                              ");
        System.out.println();
        System.out
                .println("Kalori (kcal} | Protein (g) | Karbohidrat (g) | Lemak (g) | Serat (g) | Nama Bahan Makanan");
        System.out.println();

        switch (option) {
            case 1:
                eliminateAlergi(alergi, makanan, "Karbohidrat");
                break;

            case 2:
                eliminateAlergi(alergi, makanan, "Protein Hewani");
                break;

            case 3:
                eliminateAlergi(alergi, makanan, "Protein Nabati");
                break;

            case 4:
                eliminateAlergi(alergi, makanan, "Sayur");
                break;

            case 5:
                eliminateAlergi(alergi, makanan, "Buah");
                break;

            case 6:
                eliminateAlergi(alergi, makanan, "Diet");
                break;

            case 7:
                eliminateAlergi(alergi, makanan, "Murah");
                break;

            default:
                eliminateAlergi(alergi, makanan, "");
                break;
        }
    }

    public static void tampilkanRekomendasiOlahraga(String intensitasOlahraga) {
        System.out.println("----- Rekomendasi olahraga dengan intensitas " + intensitasOlahraga + " -----");
        System.out.println();
        switch (intensitasOlahraga.toLowerCase()) {
            case "rendah":
                System.out.println("- Jalan kaki 15 - 20 menit");
                System.out.println("- Peregangan sederhana 10 - 15 menit");
                System.out.println("- Yoga ringan 20 menit");
                break;
            case "sedang":
                System.out.println("- Jogging 20 menit");
                System.out.println("- Sepeda ringan 20 menit");
                System.out.println("- Jalan kaki 40 menit");
                break;
            case "tinggi":
                System.out.println("- Jalan cepat 25 - 30 menit ");
                System.out.println("- Senam aerobik 20 menit");
                System.out.println("- Yoga 30 menit");
                break;
            default:
                System.out.println("- Jalan kaki 20 menit");
                System.out.println("- Yoga ringan 15 menit");
        }
    }
}
