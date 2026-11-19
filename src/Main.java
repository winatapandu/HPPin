import javafx.application.Application;

/**
 * Titik masuk aplikasi GUI HPPin.
 * Dibuat terpisah dari HPPinApp (turunan Application) agar aplikasi
 * dapat dijalankan dengan mudah dari IDE maupun terminal.
 */
public class Main {
    public static void main(String[] args) {
        Application.launch(HPPinApp.class, args);
    }
}
