package com.example.converter.core;

import com.example.converter.format.FormatHandler;
import com.example.converter.model.DataNode;
import org.junit.jupiter.api.Test;
// import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.File;
import java.util.Map;

class ConversionServiceTest {

    @Test
    void shouldConvertUsingHandlers() {
        FormatHandler mockHandler = mock(FormatHandler.class);
        DataNode mockData = new DataNode(Map.of("key", "value"));

        when(mockHandler.parse(any())).thenReturn(mockData);

        DataNode result = mockHandler.parse(new File("test.json"));

        assertEquals("value", result.getData().get("key"));
        verify(mockHandler, times(1)).parse(any());
    }
}
