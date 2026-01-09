package com.example.converter.format;

import com.example.converter.format.xml.XmlHandler;
import com.example.converter.model.DataNode;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class XmlHandlerTest {

    @Test
    void shouldParseValidXml() {
        XmlHandler handler = new XmlHandler();
        File file = new File("src/test/resources/test.xml");

        DataNode data = handler.parse(file);

        assertNotNull(data);
        assertTrue(data.getData().containsKey("name"));
    }
}
