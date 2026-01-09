package com.example.converter.format;

import com.example.converter.format.csv.CsvHandler;
import com.example.converter.model.DataNode;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class CsvHandlerTest {

    @Test
    void shouldParseCsvWithHeaders() {
        CsvHandler handler = new CsvHandler();
        File file = new File("src/test/resources/test.csv");

        DataNode data = handler.parse(file);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> rows =
                (List<Map<String, Object>>) data.getData().get("rows");

        assertEquals(2, rows.size());
        assertEquals("John", rows.get(0).get("name"));
    }
}
