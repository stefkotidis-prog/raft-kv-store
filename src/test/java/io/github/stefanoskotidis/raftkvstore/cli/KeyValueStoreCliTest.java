
package io.github.stefanoskotidis.raftkvstore.cli;

import io.github.stefanoskotidis.raftkvstore.storage.InMemoryKeyValueStore;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class KeyValueStoreCliTest {

    private InMemoryKeyValueStore store;

    @BeforeEach
    void setUp() {
        store = new InMemoryKeyValueStore();
    }

    private String runCli(String input) {

        StringWriter output = new StringWriter();

        KeyValueStoreCli cli = new KeyValueStoreCli(
            store,
            new CommandParser(),
            new StringReader(input),
            output
        );

        cli.run();

        return output.toString();
    }

    @Test
    void shouldExecutePutAndGetCommands() {

        String output = runCli(
            "PUT name John\n" +
            "GET name\n" +
            "EXIT\n"
        );

        assertEquals(Optional.of("John"), store.get("name"));

        assertTrue(output.contains("OK: Key stored successfully."));
        assertTrue(output.contains("John"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void shouldReportWhenKeyDoesNotExist() {

        String output = runCli(
            "GET unknown\n" +
            "EXIT\n"
        );

        assertTrue(output.contains("NOT FOUND"));
    }

    @Test
    void shouldDeleteExistingKey() {

        String output = runCli(
            "PUT name John\n" +
            "DELETE name\n" +
            "GET name\n" +
            "EXIT\n"
        );

        assertTrue(output.contains("OK: Key deleted."));
        assertTrue(output.contains("NOT FOUND"));
        assertEquals(Optional.empty(), store.get("name"));
    }

    @Test
    void shouldContinueAfterInvalidCommand() {

        String output = runCli(
            "UNKNOWN\n" +
            "PUT age 20\n" +
            "GET age\n" +
            "EXIT\n"
        );

        assertTrue(output.contains("ERROR: Unknown command: UNKNOWN"));
        assertTrue(output.contains("OK: Key stored successfully."));
        assertTrue(output.contains("20"));
        assertEquals(Optional.of("20"), store.get("age"));
    }

    @Test
    void shouldDisplayHelp() {

        String output = runCli(
            "HELP\n" +
            "EXIT\n"
        );

        assertTrue(output.contains("Available commands:"));
        assertTrue(output.contains("PUT <key> <value>"));
        assertTrue(output.contains("GET <key>"));
        assertTrue(output.contains("DELETE <key>"));
    }

    @Test
    void shouldExitWithoutProcessingFurtherCommands() {

        String output = runCli(
            "EXIT\n" +
            "PUT age 20\n"
        );

        assertTrue(output.contains("Goodbye!"));
        assertEquals(Optional.empty(), store.get("age"));
    }

    @Test
    void shouldIgnoreBlankLines() {

        String output = runCli(
            "\n" +
            "   \n" +
            "PUT name John\n" +
            "GET name\n" +
            "EXIT\n"
        );

        assertTrue(output.contains("John"));
        assertEquals(Optional.of("John"), store.get("name"));
    }

    @Test
    void shouldExitWhenInputEnds() {

        String output = runCli("");

        assertTrue(output.contains("Goodbye!"));
    }
}
