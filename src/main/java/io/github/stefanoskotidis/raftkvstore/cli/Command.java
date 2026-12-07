
package io.github.stefanoskotidis.raftkvstore.cli;

public record Command(
    CommandType type,
    String key,
    String value
) {
}
