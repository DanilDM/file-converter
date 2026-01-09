package com.example.converter.factory;

import com.example.converter.format.FormatHandler;
import com.example.converter.format.json.JsonHandler;
import com.example.converter.format.xml.XmlHandler;
import com.example.converter.format.csv.CsvHandler;

public class FormatHandlerFactory {
    public static FormatHandler getHandler(String extension) {
        return switch (extension) {
            case "json" -> new JsonHandler();
            case "xml"  -> new XmlHandler();
            case "csv"  -> new CsvHandler();
            default -> throw new IllegalArgumentException(
                "Unsupported format: " + extension
            );
        };
    }
}
