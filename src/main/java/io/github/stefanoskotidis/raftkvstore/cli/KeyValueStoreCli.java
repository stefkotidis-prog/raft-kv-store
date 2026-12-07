
package io.github.stefanoskotidis.raftkvstore.cli;

import io.github.stefanoskotidis.raftkvstore.storage.InMemoryKeyValueStore;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.Objects;

public class KeyValueStoreCli {

    private static final String PROMPT = "raft-kv-store> ";

    private final InMemoryKeyValueStore store;
    private final CommandParser parser;
    private final BufferedReader input;
    private final PrintWriter output;

    public KeyValueStoreCli(
            InMemoryKeyValueStore store,
            CommandParser parser,
            Reader input,
            Writer output
    ) {
        this.store = Objects.requireNonNull(store);
        this.parser = Objects.requireNonNull(parser);
        this.input = new BufferedReader(
                Objects.requireNonNull(input)
        );
        this.output = new PrintWriter(
                Objects.requireNonNull(output),
                true
        );
    }

    public void run() {

        output.println("Welcome to Raft KV Store!");
        output.println("Type HELP to see available commands.");

        while (true) {

            output.print(PROMPT);
            output.flush();

            String line;

            try {
                line = input.readLine();
            } catch (IOException exception) {
                output.println();
                output.println("ERROR: Unable to read input.");
                return;
            }

            if (line == null) {
                output.println();
                output.println("Goodbye!");
                return;
            }

            if (line.isBlank()) {
                continue;
            }

            try {
                Command command = parser.parse(line);

                boolean shouldExit = execute(command);

                if (shouldExit) {
                    return;
                }

            } catch (IllegalArgumentException exception) {
                output.println("ERROR: " + exception.getMessage());
            }
        }
    }

    private boolean execute(Command command) {

        switch (command.type()) {

            case PUT -> {
                store.put(command.key(), command.value());

                output.println("OK: Key stored successfully.");
            }

            case GET -> {
                var result = store.get(command.key());

                if (result.isPresent()) {
                    output.println(result.get());
                } else {
                    output.println("NOT FOUND");
                }
            }

            case DELETE -> {
                boolean deleted = store.delete(command.key());

                if (deleted) {
                    output.println("OK: Key deleted.");
                } else {
                    output.println("NOT FOUND: Key does not exist.");
                }
            }

            case HELP -> printHelp();

            case EXIT -> {
                output.println("Goodbye!");
                return true;
            }
        }

        return false;
    }

    private void printHelp() {

        output.println();
        output.println("Available commands:");
        output.println("  PUT <key> <value>  - Store a value");
        output.println("  GET <key>          - Retrieve a value");
        output.println("  DELETE <key>       - Delete a key");
        output.println("  HELP               - Show available commands");
        output.println("  EXIT               - Exit the application");
        output.println();
    }
}
