package fr.mines.smartbin;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SmartBinServiceTest {

    @Test
    void createdBinCanBeFoundById() {
        SmartBinService service = new SmartBinService();
        SmartBin bin = new SmartBin("BIN-101", 30, 10);

        service.create(bin);

        assertSame(bin, service.findById("BIN-101"));
    }

    @Test
    void duplicateIdCannotBeCreated() {
        SmartBinService service = new SmartBinService();
        service.create(new SmartBin("BIN-102", 30, 10));

        assertThrows(
                IllegalArgumentException.class,
                () -> service.create(new SmartBin("BIN-102", 50, 20))
        );
    }

    @Test
    void unknownIdCannotBeFound() {
        SmartBinService service = new SmartBinService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.findById("BIN-404")
        );
    }

    @Test
    void updateChangesFillLevelAndWeight() {
        SmartBinService service = new SmartBinService();
        service.create(new SmartBin("BIN-103", 30, 10));
        SmartBin updatedBin = new SmartBin("BIN-103", 85, 40);

        SmartBin result = service.update("BIN-103", updatedBin);

        assertEquals(85, result.getFillLevel());
        assertEquals(40, result.getWeight());
        assertEquals("BIN-103", result.getId());
    }

    @Test
    void findAllReturnsCreatedBins() {
        SmartBinService service = new SmartBinService();
        service.create(new SmartBin("BIN-104", 30, 10));
        service.create(new SmartBin("BIN-105", 50, 20));

        assertEquals(2, service.findAll().size());
    }
}
