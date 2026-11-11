import java.util.Scanner;

/**
 * Main class: membuat object sistem dan menjalankan aplikasi.
 */
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HPPinSystem sistem = new HPPinSystem(input);

        System.out.println("Selamat datang di Sistem HPPin!");
        sistem.jalankan();

        input.close();
    }
}
