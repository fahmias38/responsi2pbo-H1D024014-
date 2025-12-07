public class UjiSDM {
    public static void main(String[] args) {
        ProgrammerMagang andi = new  ProgrammerMagang("Andi", 50000.0, "1234");
        System.out.println("=== PENGUJIAN PROGRAMMER MAGANG ===");
        System.out.println("Gaji "+andi.nama+" (160 jam) adalah: Rp "+andi.hitungGaji(160));
        System.out.println("Status cuti: " + andi.getStatusCuti());
        andi.login("9999");
        andi.login("1234");
        System.out.println("Role akses: " + andi.getRoleAkses());
        andi.perpanjangKontrak(6);
        andi.logout();
    }
}