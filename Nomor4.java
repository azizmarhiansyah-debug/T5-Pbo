package prak5pbo;

    import java.util.Scanner;

public class Nomor4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, angka = 1, total = 0;

        System.out.print("Masukkan banyak angka: ");
        n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(angka + " ");
            total += angka;
            angka += 2;
        }

        System.out.println("\nTotal penjumlahan = " + total);
    }
}

