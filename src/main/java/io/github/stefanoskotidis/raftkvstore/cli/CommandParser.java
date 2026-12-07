
package io.github.stefanoskotidis.raftkvstore.cli;

import java.util.Locale;

public class CommandParser {

    public Command parse(String input) {

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                "Command must not be empty."
            );
        }

        String[] parts = input.strip().split("\\s+", 3);

        CommandType type;

        try {
            type = CommandType.valueOf(
                parts[0].toUpperCase(Locale.ROOT)
            );
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException(
                "Unknown command: " + parts[0]
            );
        }

        return switch (type) {

            case PUT -> {
                if (parts.length != 3) {
                    throw new IllegalArgumentException(
                        "Usage: PUT <key> <value>"
                    );
                }

                yield new Command(type, parts[1], parts[2]);
            }

            case GET, DELETE -> {
                if (parts.length != 2) {
                    throw new IllegalArgumentException(
                        "Usage: " + type + " <key>"
                    );
                }

                yield new Command(type, parts[1], null);
            }

            case HELP, EXIT -> {
                if (parts.length != 1) {
                    throw new IllegalArgumentException(
                        type + " does not accept arguments."
                    );
                }

                yield new Command(type, null, null);
            }
        };
    }
}
