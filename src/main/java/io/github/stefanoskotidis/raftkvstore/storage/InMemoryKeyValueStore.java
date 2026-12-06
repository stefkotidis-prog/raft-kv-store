
package io.github.stefanoskotidis.raftkvstore.storage;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryKeyValueStore {

    private final Map<String, String> data = new HashMap<>();

    public void put(String key, String value) {
        validateKey(key);

        if (value == null) {
            throw new IllegalArgumentException("Value must not be null.");
        }

        data.put(key, value);
    }

    public Optional<String> get(String key) {
        validateKey(key);

        return Optional.ofNullable(data.get(key));
    }

    public boolean delete(String key) {
        validateKey(key);

        return data.remove(key) != null;
    }

    private void validateKey(String key) {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException(
                "Key must not be null or blank."
            );
        }
    }
}
