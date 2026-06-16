package com.sudoku.io;

import com.sudoku.model.Command;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CommandParserTest {

    private final CommandParser cp = new CommandParser();

    @Test
    void shouldParseRowColValForValidPlaceCommand() {
        Command command = cp.parse("A1 1");
        assertInstanceOf(Command.Place.class, command);
        Command.Place place = (Command.Place) command;
        assertEquals(0, place.row);
        assertEquals(0, place.col);
        assertEquals(1, place.value);
    }

    @Test
    void shouldParseRowColValForValidPlaceCommand_lowerCase() {
        Command command = cp.parse("b2 2");
        assertInstanceOf(Command.Place.class, command);
        Command.Place place = (Command.Place) command;
        assertEquals(1, place.row);
        assertEquals(1, place.col);
        assertEquals(2, place.value);
    }

    @Test
    void shouldThrowErrorForInvalidPlaceCommand_invalidRow() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> cp.parse("Z1 1"));
        assertEquals("Invalid Command. Row must be A-I.", e.getMessage());
    }

    @Test
    void shouldThrowErrorForInvalidPlaceCommand_invalidCol() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> cp.parse("A0 1"));
        assertEquals("Invalid Command. Column must be 1-9.", e.getMessage());
    }

    @Test
    void shouldThrowErrorForInvalidPlaceCommand_invalidVal() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> cp.parse("A1 10"));
        assertEquals("Invalid Command. Value must be 1-9.", e.getMessage());
    }

    @Test
    void shouldThrowErrorForInvalidPlaceCommand_invalidFormat() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> cp.parse("ABC123 1"));
        assertEquals("Invalid Command. Format must be e.g. A1 1 or A1 clear.", e.getMessage());
    }

    @Test
    void shouldParseRowColForValidClearCommand() {
        Command command = cp.parse("I9 clear");
        assertInstanceOf(Command.Clear.class, command);
        Command.Clear clear = (Command.Clear) command;
        assertEquals(8, clear.row);
        assertEquals(8, clear.col);
    }

    @Test
    void shouldParseRowColForValidClearCommand_upperCase() {
        Command command = cp.parse("H8 CLEAR");
        assertInstanceOf(Command.Clear.class, command);
        Command.Clear clear = (Command.Clear) command;
        assertEquals(7, clear.row);
        assertEquals(7, clear.col);
    }

    @Test
    void shouldParseHintCommand() {
        assertInstanceOf(Command.Hint.class, cp.parse("hint"));
    }

    @Test
    void shouldParseHintCommand_upperCase() {
        assertInstanceOf(Command.Hint.class, cp.parse("HINT"));
    }

    @Test
    void shouldParseCheckCommand() {
        assertInstanceOf(Command.Check.class, cp.parse("check"));
    }

    @Test
    void shouldParseCheckCommand_upperCase() {
        assertInstanceOf(Command.Check.class, cp.parse("CHECK"));
    }

    @Test
    void shouldParseQuitCommand() {
        assertInstanceOf(Command.Quit.class, cp.parse("quit"));
    }

    @Test
    void shouldParseQuitCommand_upperCase() {
        assertInstanceOf(Command.Quit.class, cp.parse("QUIT"));
    }
}
