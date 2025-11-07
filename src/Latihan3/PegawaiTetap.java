package Latihan3;

public class PegawaiTetap extends Pegawai {
    private double bonus;

    public PegawaiTetap(String nama, double gajiPokok, double bonus) {
        super(nama, gajiPokok);
        this.bonus = bonus;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf("Bonus Tahunan: Rp %.1f%n", bonus);
        System.out.printf("Total Gaji: Rp %.1f%n", gajiPokok + bonus);
    }
}
