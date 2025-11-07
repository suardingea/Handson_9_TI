package Latihan3;

public class Pegawai {
    protected String nama;
    protected double gajiPokok;

    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public void tampilkanInfo() {
        System.out.printf("Pegawai: %s%nGaji Pokok: Rp %.1f%n", nama, gajiPokok);
    }
}

