package pert6;

public class PesawatTempur extends KendaraanGalaksi {
    private int jumlahRudal;

    public PesawatTempur(String namaKendaraan, int kapasitasPenumpang, int jumlahRudal) {
        super(namaKendaraan, kapasitasPenumpang);
        this.jumlahRudal = jumlahRudal;
    }

    @Override
    public void aktifkanMesin() {
        if (getLevelEnergi() < 20) {
            System.out.println("Energi terlalu rendah! Mesin tidak dapat diaktifkan.");
        } else {
            System.out.println("Mesin pesawat tempur diaktifkan.");
        }
    }

    @Override
    public void jelajah(int jarak){
        double konsumsiEnergi = jarak*3;
        if (getLevelEnergi() < konsumsiEnergi) {
            System.out.println("Energi tidak cukup! Jelajah gagal.");
        } else {
            setLevelEnergi(super.getLevelEnergi() - (int) konsumsiEnergi);
            System.out.println("Pesawat tempur menjelajah sejauh " + jarak + " km.");
        }
    }

    @Override
    public void isiEnergi(int jumlah){
        setLevelEnergi(getLevelEnergi() + jumlah);
        System.out.println("Menambahkan energi sebanyak " + jumlah + "%.");
    }

    public void tembakRudal(int jumlah){
        if (jumlahRudal < jumlah) {
            System.out.println("Rudal tidak cukup! Penembakan gagal.");
        } else {
            jumlahRudal -= jumlah;
            System.out.println("Menembakkan " + jumlah + " rudal!");
        }
    }
}
