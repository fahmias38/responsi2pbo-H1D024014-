class analisisMesin {
    public static void main(String[] args) {
        defaultMesin[] mesinList = new defaultMesin[5];
        mesinList[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        mesinList[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        mesinList[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        mesinList[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        mesinList[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);
            
        System.out.println("=== DATA MESIN MEGATECH ===");

        for (defaultMesin mesin : mesinList) {
            mesin.tampilInfo();
            System.out.println("Kategori: " + mesin.kategoriMesin());
            System.out.println("Performa: " + mesin.nilaiPerforma());
            System.out.println();
        }

        System.out.println("=== SUARA MESIN ===");
        for (defaultMesin mesin : mesinList) {
            if (mesin instanceof mesinMotor) {
                ((mesinMotor) mesin).suaraMesin();
            } else if (mesin instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) mesin).suaraMesin();
            } else if (mesin instanceof mesinTraktor) {
                ((mesinTraktor) mesin).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");
        double max = 0.0;
        String nama = "";
        for (defaultMesin mesin : mesinList) {
            double performa = mesin.nilaiPerforma();
            if (performa > max) {
                max = performa;
                nama = mesin.namaMesin;
            }
        }
        System.out.println(nama + " -> " + max);

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");
        double max1 = 0.0;
        double max2 = 0.0;
        double max3 = 0.0;
        String nama1 = "";
        String nama2 = "";
        String nama3 = "";
        for (defaultMesin mesin : mesinList) {
            double p = mesin.nilaiPerforma();
            if (p > max1){
                max3 = max2;
                nama3 = nama2;
                max2 = max1;
                nama2 = nama1;
                max1 = p;
                nama1 = mesin.namaMesin;
            } else if (p > max2 && p < max1) {
                max3 = max2;
                nama3 = nama2;
                max2 = p;
                nama2 = mesin.namaMesin;
            } else if (p > max3 && p < max2) {
                max3 = p;
                nama3 = mesin.namaMesin;
            }
        }
        System.out.println("1. " + nama1 + " -> " + max1);
        System.out.println("2. " + nama2 + " -> " + max2);
        System.out.println("3. " + nama3 + " -> " + max3);
    }
}
