
package io.github.stefanoskotidis.raftkvstore.storage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryKeyValueStoreTest {

    private InMemoryKeyValueStore store;

    @BeforeEach
    void setUp() {
        store = new InMemoryKeyValueStore();
    }

    @Test
    void shouldStoreAndRetrieveValue() {
        store.put("name", "John");

        assertEquals(Optional.of("John"), store.get("name"));
    }

    @Test
    void shouldReturnEmptyWhenKeyDoesNotExist() {
        assertEquals(Optional.empty(), store.get("unknown"));
    }

    @Test
    void shouldOverwriteExistingValue() {
        store.put("age", "20");
        store.put("age", "21");

        assertEquals(Optional.of("21"), store.get("age"));
    }

    @Test
    void shouldDeleteExistingKey() {
        store.put("city", "Athens");

        assertTrue(store.delete("city"));
        assertEquals(Optional.empty(), store.get("city"));
    }

    @Test
    void shouldReturnFalseWhenDeletingNonExistingKey() {
        assertFalse(store.delete("unknown"));
    }

    @Test
    void shouldRejectNullKeyForPut() {
        assertThrows(
            IllegalArgumentException.class,
            () -> store.put(null, "John")
        );
    }

    @Test
    void shouldRejectBlankKeyForGet() {
        assertThrows(
            IllegalArgumentException.class,
            () -> store.get("   ")
        );
    }

    @Test
    void shouldRejectNullKeyForDelete() {
        assertThrows(
            IllegalArgumentException.class,
            () -> store.delete(null)
        );
    }

    @Test
    void shouldRejectNullValue() {
        assertThrows(
            IllegalArgumentException.class,
            () -> store.put("name", null)
        );
    }

    @Test
    void shouldAllowEmptyValue() {
        store.put("nickname", "");

        assertEquals(Optional.of(""), store.get("nickname"));
    }
}
