public interface KaryawanKontrak {
    abstract double hitungGaji(int jamKerja);
    abstract void perpanjangKontrak(int durasiBulan);
    default String getStatusCuti() {
        return "Tersedia 12 hari";
    }
}