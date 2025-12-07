class UjiPengguna {
    public static void main(String[] args) {
        Pengguna p = new Pengguna();
        p.Umur = 25;
        p.Berat = 60.0;
        p.Tinggi = 170.0;
        
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        p.tampilInfo();
        System.out.println("====================================");
    }
}