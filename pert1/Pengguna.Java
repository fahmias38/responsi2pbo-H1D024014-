public class Pengguna {
    int Umur;
    double Berat;
    double Tinggi;
    final double faktor = 1.2;
    
    double hitungBMI() {
        double TinggiMeter = this.Tinggi/100;
        return this.Berat/(TinggiMeter*TinggiMeter);
    }

    void tampilKategori() {
        if (this.hitungBMI() < 18.5){
            System.out.println("Kategori: Kurus");
        } else if (this.hitungBMI() < 25) {
            System.out.println("Kategori: Normal");
        } else {
            System.out.println("Kategori: Obesitas");
        }
    }

    double hitungKalori() {
        return this.Berat*faktor*10;
    }

    void tampilInfo() {
        System.out.println("Umur: "+this.Umur+" tahun");
        System.out.println("Berat: "+this.Berat+" kg");
        System.out.println("Tinggi: "+this.Tinggi+" cm");
        System.out.println("BMI: "+this.hitungBMI());
        this.tampilKategori();
        System.out.println("Kebutuhan Kalori: "+this.hitungKalori()+" kal/hari");
    }
}