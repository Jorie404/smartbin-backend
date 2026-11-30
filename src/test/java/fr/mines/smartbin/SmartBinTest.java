package fr.mines.smartbin;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SmartBinTest {

    @Test
    void binNeedsCollectionWhenFillLevelReaches80Percent() {
        SmartBin bin = new SmartBin("BIN-001", 80, 10);

        assertTrue(bin.isNeedsCollection());
    }

    @Test
    void binNeedsCollectionWhenWeightReaches48Kg() {
        SmartBin bin = new SmartBin("BIN-002", 50, 48);

        assertTrue(bin.isNeedsCollection());
    }

    @Test
    void binDoesNotNeedCollectionBelowBothThresholds() {
        SmartBin bin = new SmartBin("BIN-003", 40, 20);

        assertFalse(bin.isNeedsCollection());
    }

    @Test
    void fillLevelCannotExceed100Percent() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new SmartBin("BIN-004", 120, 10)
        );
    }

    @Test
    void binIdCannotBeEmpty() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new SmartBin(" ", 20, 10)
        );
    }
}
