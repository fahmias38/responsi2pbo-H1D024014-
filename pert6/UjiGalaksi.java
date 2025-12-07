package pert6;

public class UjiGalaksi {
    public static void main(String[] args) {
        PesawatTempur astra = new PesawatTempur("Astra-Fury", 2, 8);
        KapalEksplorasi voyager = new KapalEksplorasi("Voyager X", 10, 4);

        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===");
        System.out.println();

        System.out.println("--- PESAWAT TEMPUR ---");
        astra.aktifkanMesin();
        astra.jelajah(10);
        astra.tembakRudal(3);
        astra.tampilStatus();
        System.out.println();

        System.out.println("--- KAPAL EKSPLORASI ---");
        voyager.aktifkanMesin();
        voyager.jelajah(15);
        voyager.scanPlanet("Kepler-442b");
        voyager.tampilStatus();

    }
}
