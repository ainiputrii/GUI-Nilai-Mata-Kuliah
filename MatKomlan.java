public class MatKomlan extends MataKuliah {

    public MatKomlan(double tugas, double kuis, double uts, double uas) {
        super(tugas, kuis, uts, uas);
    }

    @Override
    double hitungNilai() {
        return (tugas * 0.3) + (kuis * 0.3) + (uts * 0.2) + (uas * 0.2);
    }
}
