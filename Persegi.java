class Persegi extends Bentuk {
    double sisi;

    Persegi(double s) {
        this.sisi = s;
    }

    @Override
    double hitungLuas() {
        return sisi * sisi;
    }
}