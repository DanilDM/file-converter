package com.example.converter.format.xml;

import com.example.converter.format.FormatHandler;
import com.example.converter.model.DataNode;
import com.example.converter.exception.ConversionException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class XmlHandler implements FormatHandler {

    private final XmlMapper xmlMapper = new XmlMapper();

    @Override
    public DataNode parse(File file) {
        try {
            Map<String, Object> data = xmlMapper.readValue(file, new TypeReference<Map<String, Object>>() {});
            return new DataNode(data);
        } catch (IOException e) {
            throw new ConversionException("Invalid XML file: " + e.getMessage());
        }
    }

    @Override
    public void generate(DataNode data, File output) {
        try {
            xmlMapper.writerWithDefaultPrettyPrinter()
                .writeValue(output, new RootWrapper(data.getData()));
        } catch (IOException e) {
            throw new ConversionException("Failed to write XML: " + e.getMessage());
        }
    }
}

