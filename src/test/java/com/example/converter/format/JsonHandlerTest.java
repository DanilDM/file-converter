package com.example.converter.format;

import com.example.converter.format.json.JsonHandler;
import com.example.converter.model.DataNode;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class JsonHandlerTest {

    @Test
    void shouldParseValidJson() {
        JsonHandler handler = new JsonHandler();
        File file = new File("src/test/resources/test.json");

        DataNode data = handler.parse(file);

        assertNotNull(data);
        assertEquals("John", data.getData().get("name"));
    }

    @Test
    void shouldThrowExceptionForInvalidJson() {
        JsonHandler handler = new JsonHandler();
        File file = new File("src/test/resources/invalid.json");

        Exception ex = assertThrows(RuntimeException.class, () -> handler.parse(file));
        assertTrue(ex.getMessage().contains("Invalid JSON"));
    }
}