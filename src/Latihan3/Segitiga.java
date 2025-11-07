package Latihan3;

public class Segitiga extends Bentuk {
    private double alas, tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double hitungLuas() {
        return 0.5 * alas * tinggi;
    }

    @Override
    public double hitungKeliling() {
        // Misal segitiga sama kaki untuk kesederhanaan
        double sisiMiring = Math.sqrt(Math.pow(alas / 2, 2) + Math.pow(tinggi, 2));
        return alas + 2 * sisiMiring;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Bentuk: Segitiga");
        System.out.printf("Luas Segitiga (alas: %.1f, tinggi: %.1f): %.2f%n", alas, tinggi, hitungLuas());
        System.out.printf("Keliling: %.2f%n", hitungKeliling());
    }
}
