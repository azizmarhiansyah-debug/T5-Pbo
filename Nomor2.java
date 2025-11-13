package prak5pbo;

    import java.util.Scanner;

public class Nomor2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int jumlah, bilangan;
        double total = 0;

        System.out.print("Masukkan jumlah bilangan yang ingin dijumlahkan: ");
        jumlah = input.nextInt();

        for (int i = 1; i <= jumlah; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            bilangan = input.nextInt();
            total += bilangan;
        }

        System.out.println("Total jumlah bilangan = " + total);
        System.out.println("Rata-rata = " + (total / jumlah));
    }
}
    

