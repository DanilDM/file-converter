package com.example.converter.format.json;

import com.example.converter.format.FormatHandler;
import com.example.converter.model.DataNode;
import com.example.converter.exception.ConversionException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class JsonHandler implements FormatHandler {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public DataNode parse(File file) {
        try {
            Map<String, Object> data = mapper.readValue(file, new TypeReference<Map<String, Object>>() {});
            return new DataNode(data);
        } catch (IOException e) {
            throw new ConversionException("Invalid JSON file: " + e.getMessage());
        }
    }

    @Override
    public void generate(DataNode data, File output) {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                .writeValue(output, data.getData());
        } catch (IOException e) {
            throw new ConversionException("Failed to write JSON: " + e.getMessage());
        }
    }
}