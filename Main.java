import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulang = 'y';

        do {
            Bentuk bentuk;

            System.out.println("\n=== PROGRAM HITUNG LUAS ===");
            System.out.println("1. Lingkaran");
            System.out.println("2. Persegi");
            System.out.print("Pilih bentuk (1/2): ");
            int pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.print("Masukkan jari-jari: ");
                double r = input.nextDouble();
                bentuk = new Lingkaran(r);
            } else if (pilihan == 2) {
                System.out.print("Masukkan sisi: ");
                double s = input.nextDouble();
                bentuk = new Persegi(s);
            } else {
                System.out.println("Pilihan tidak valid!");
                continue;
            }

            System.out.printf("Luas = %.2f\n", bentuk.hitungLuas());

            System.out.print("Hitung lagi? (y/n): ");
            ulang = input.next().charAt(0);

        } while (ulang == 'y' || ulang == 'Y');

        System.out.println("Terima kasih!");
        input.close();
    }
}