public class ASD extends MataKuliah {

    public ASD(double tugas, double kuis, double uts, double uas) {
        super(tugas, kuis, uts, uas);
    }

    @Override
    double hitungNilai() {
        return (tugas * 0.1) + (kuis * 0.2) + (uts * 0.35) + (uas * 0.35);
    }
}
