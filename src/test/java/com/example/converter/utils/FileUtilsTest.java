package com.example.converter.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

class FileUtilsTest {

    @Test
    void shouldExtractExtension() {
        File file = new File("test.json");
        assertEquals("json", FileUtils.getExtension(file));
    }

    @Test
    void shouldFailWithoutExtension() {
        File file = new File("test");
        assertThrows(IllegalArgumentException.class,
            () -> FileUtils.getExtension(file));
    }
}
