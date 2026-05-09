class Lingkaran extends Bentuk {
    double jariJari;

    Lingkaran(double r) {
        this.jariJari = r;
    }

    @Override
    double hitungLuas() {
        return Math.PI * jariJari * jariJari;
    }
}