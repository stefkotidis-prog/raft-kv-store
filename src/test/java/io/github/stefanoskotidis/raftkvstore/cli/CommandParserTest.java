
package io.github.stefanoskotidis.raftkvstore.cli;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandParserTest {

    private CommandParser parser;

    @BeforeEach
    void setUp() {
        parser = new CommandParser();
    }

    // ==============================
    // Valid Commands
    // ==============================

    @Test
    void shouldParsePutCommand() {
        Command command = parser.parse("PUT name John");

        assertEquals(CommandType.PUT, command.type());
        assertEquals("name", command.key());
        assertEquals("John", command.value());
    }

    @Test
    void shouldPreserveMultiWordPutValue() {
        Command command = parser.parse("PUT name John Smith");

        assertEquals(CommandType.PUT, command.type());
        assertEquals("name", command.key());
        assertEquals("John Smith", command.value());
    }

    @Test
    void shouldHandleExtraWhitespace() {
        Command command = parser.parse("   PUT    name    John Smith   ");

        assertEquals(CommandType.PUT, command.type());
        assertEquals("name", command.key());
        assertEquals("John Smith", command.value());
    }

    @Test
    void shouldParseCommandsCaseInsensitively() {
        Command command = parser.parse("put name John");

        assertEquals(CommandType.PUT, command.type());
        assertEquals("name", command.key());
        assertEquals("John", command.value());
    }

    @Test
    void shouldParseGetCommand() {
        Command command = parser.parse("GET age");

        assertEquals(CommandType.GET, command.type());
        assertEquals("age", command.key());
        assertNull(command.value());
    }

    @Test
    void shouldParseDeleteCommand() {
        Command command = parser.parse("DELETE age");

        assertEquals(CommandType.DELETE, command.type());
        assertEquals("age", command.key());
        assertNull(command.value());
    }

    @Test
    void shouldParseHelpCommand() {
        Command command = parser.parse("HELP");

        assertEquals(CommandType.HELP, command.type());
        assertNull(command.key());
        assertNull(command.value());
    }

    @Test
    void shouldParseExitCommand() {
        Command command = parser.parse("EXIT");

        assertEquals(CommandType.EXIT, command.type());
        assertNull(command.key());
        assertNull(command.value());
    }

    // ==============================
    // Invalid Commands
    // ==============================

    @Test
    void shouldRejectNullInput() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse(null)
        );
    }

    @Test
    void shouldRejectBlankInput() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse("   ")
        );
    }

    @Test
    void shouldRejectUnknownCommand() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse("UNKNOWN name")
        );
    }

    @Test
    void shouldRejectPutWithoutKeyAndValue() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse("PUT")
        );
    }

    @Test
    void shouldRejectPutWithoutValue() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse("PUT name")
        );
    }

    @Test
    void shouldRejectGetWithoutKey() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse("GET")
        );
    }

    @Test
    void shouldRejectGetWithExtraArgument() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse("GET name extra")
        );
    }

    @Test
    void shouldRejectDeleteWithExtraArgument() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse("DELETE name extra")
        );
    }

    @Test
    void shouldRejectHelpWithArguments() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse("HELP something")
        );
    }

    @Test
    void shouldRejectExitWithArguments() {
        assertThrows(
            IllegalArgumentException.class,
            () -> parser.parse("EXIT something")
        );
    }
}
