package com.example.converter.core;

import com.example.converter.model.DataNode;

import java.io.File;

public class ConverterFacade {
    private final ConversionService conversionService = new ConversionService();

    public void convert(String inputPath, String outputPath) {
        File inputFile = new File(inputPath);
        File outputFile = new File(outputPath);
        String outputExt = getExtension(outputFile);

        DataNode data = conversionService.convertFile(inputFile, outputExt).data();
        conversionService.generateOutput(data, outputFile, outputExt);

        System.out.println("Conversion complete: " + outputPath);
    }

    private String getExtension(File file) {
        String name = file.getName();
        int lastDot = name.lastIndexOf(".");
        if (lastDot == -1 || lastDot == name.length() - 1) {
            throw new IllegalArgumentException("Output file must have extension: " + name);
        }
        return name.substring(lastDot + 1).toLowerCase();
    }
}