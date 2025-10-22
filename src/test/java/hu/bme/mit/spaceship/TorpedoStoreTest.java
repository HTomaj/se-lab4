package hu.bme.mit.spaceship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class TorpedoStoreTest {
    @Test
    void fire_Success() {
        // Arrange
        TorpedoStore store = new TorpedoStore(1);

        // Act
        boolean result = store.fire(1);

        // Assert
        assertEquals(true, result);
    }
/* 
    @Test
    void fire_exception() {
        
        TorpedoStore store = new TorpedoStore(0);
        
        assertThrows(java.lang.IllegalArgumentException.class,store.fire(1));
    }
*/
    @ParameterizedTest @ValueSource(ints = {2, 3, 5, 10, 15})
    void getTorpedoTest() {
        TorpedoStore store = new TorpedoStore(10);

        assertEquals(10, store.getTorpedoCount());
    }

    @Test
    void fire_fail() {
        TorpedoStore store = new TorpedoStore(2,1);

        boolean result = store.fire(1);

        assertEquals(false, result);
    }
}
