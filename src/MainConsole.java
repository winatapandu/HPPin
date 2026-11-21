import java.util.Scanner;

public class MainConsole {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HPPinSystem sistem = new HPPinSystem(input);

        System.out.println("Selamat datang di Sistem HPPin!");
        sistem.jalankan();

        input.close();
    }
}
