package prak5pbo;
public class Nomor7 {
    public static void main(String[] args) {
        int i = 0;

        System.out.println("Menggunakan i++ :");
        while (i < 5) {
            System.out.println("Nilai i: " + i++);
        }

        int j = 0;
        System.out.println("\nMenggunakan ++i :");
        while (j < 5) {
            System.out.println("Nilai j: " + ++j);
        }
    }
}
