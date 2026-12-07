package com.mycompany.hppin.controller;

import static org.junit.jupiter.api.Assertions.*;
import com.mycompany.hppin.model.HppService;
import com.mycompany.hppin.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit test untuk validasi input pada lapisan Controller.
 */
class HppControllerTest {
    private HppController controller;

    @BeforeEach
    void setUp() {
        controller = new HppController(new HppService());
    }

    @Test
    void addsProductFromTextInput() {
        Product product = controller.addProduct("Keripik Pisang", "25");
        assertEquals("Keripik Pisang", product.getName());
        assertEquals(25, product.getProductionQuantity());
    }

    @Test
    void rejectsNonNumericQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> controller.addProduct("Keripik", "dua puluh"));
    }

    @Test
    void acceptsDecimalCommaForCostInput() {
        Product product = controller.addProduct("Keripik", "10");
        assertDoesNotThrow(() -> controller.addMaterialCost(
                product.getId(), "Minyak", "1,5", "10000"));
    }

    @Test
    void rejectsProfitAboveMaximum() {
        Product product = controller.addProduct("Keripik", "10");
        controller.addOperationalCost(product.getId(), "Kemasan", "10000");
        assertThrows(IllegalArgumentException.class,
                () -> controller.calculate(product.getId(), "501"));
    }
}
