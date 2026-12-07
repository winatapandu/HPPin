package com.mycompany.hppin.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit test untuk logika bisnis HPP pada lapisan Model.
 */
class HppServiceTest {
    private HppService service;

    @BeforeEach
    void setUp() {
        service = new HppService();
    }

    @Test
    void calculateHppAndSellingPriceSuccessfully() {
        Product product = service.addProduct("Kue Cokelat", 20);
        service.addMaterialCost(product.getId(), "Tepung", 2, 25000);
        service.addLaborCost(product.getId(), "Memasak", 2, 10000);
        service.addOperationalCost(product.getId(), "Kemasan", 30000);

        CalculationResult result = service.calculate(product.getId(), 30);

        assertEquals(100000, result.getTotalCost(), 0.001);
        assertEquals(5000, result.getHpp(), 0.001);
        assertEquals(6500, result.getSellingPrice(), 0.001);
        assertEquals(1, service.getHistory().size());
    }

    @Test
    void rejectsZeroProductionQuantity() {
        assertThrows(IllegalArgumentException.class, () -> service.addProduct("Roti", 0));
    }

    @Test
    void rejectsNegativeMaterialPrice() {
        Product product = service.addProduct("Roti", 10);
        assertThrows(IllegalArgumentException.class,
                () -> service.addMaterialCost(product.getId(), "Tepung", 1, -100));
    }

    @Test
    void rejectsCalculationWithoutCosts() {
        Product product = service.addProduct("Roti", 10);
        assertThrows(IllegalStateException.class, () -> service.calculate(product.getId(), 20));
    }

    @Test
    void rejectsUnknownProduct() {
        assertThrows(IllegalArgumentException.class, () -> service.getProduct(999));
    }

    @Test
    void acceptsZeroProfitAsBoundaryValue() {
        Product product = service.addProduct("Roti", 2);
        service.addOperationalCost(product.getId(), "Biaya produksi", 10000);

        CalculationResult result = service.calculate(product.getId(), 0);

        assertEquals(5000, result.getSellingPrice(), 0.001);
    }
}
