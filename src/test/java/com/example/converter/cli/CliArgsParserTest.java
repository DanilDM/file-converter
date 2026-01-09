package com.example.converter.cli;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CliArgsParserTest {

    @Test
    void shouldParseValidArgs() {
        String[] args = {
            "--input", "input.json",
            "--output", "output.xml"
        };

        CliArgsParser parser = new CliArgsParser(args);

        assertEquals("input.json", parser.getInput());
        assertEquals("output.xml", parser.getOutput());
    }

    @Test
    void shouldFailOnMissingArgs() {
        String[] args = {"--input", "input.json"};

        assertThrows(IllegalArgumentException.class,
            () -> new CliArgsParser(args).getOutput());
    }
}
