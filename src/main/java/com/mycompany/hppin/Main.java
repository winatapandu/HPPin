package com.mycompany.hppin;

import com.mycompany.hppin.view.HppView;
import javafx.application.Application;

/**
 * Titik masuk aplikasi desktop HPPin.
 */
public final class Main {
    private Main() {
        // Kelas peluncur tidak perlu dibuat menjadi objek.
    }

    /**
     * Menjalankan antarmuka JavaFX HPPin.
     *
     * @param args argumen command line
     */
    public static void main(String[] args) {
        Application.launch(HppView.class, args);
    }
}
