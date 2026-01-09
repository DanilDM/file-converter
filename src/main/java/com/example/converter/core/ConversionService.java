package com.example.converter.core;

import com.example.converter.format.FormatHandler;
import com.example.converter.factory.FormatHandlerFactory;
import com.example.converter.model.DataNode;
import com.example.converter.utils.FileUtils;

import java.io.File;

public class ConversionService {

    public ConversionResult convertFile(File inputFile, String outputExtension) {
        FileUtils.validateFileExists(inputFile);

        String inputExt = FileUtils.getExtension(inputFile);
        FormatHandler inputHandler = FormatHandlerFactory.getHandler(inputExt);
        FormatHandler outputHandler = FormatHandlerFactory.getHandler(outputExtension);

        DataNode data = inputHandler.parse(inputFile);

        return new ConversionResult(data, outputHandler);
    }

    public void generateOutput(DataNode data, File outputFile, String outputExtension) {
        FormatHandler outputHandler = FormatHandlerFactory.getHandler(outputExtension);
        outputHandler.generate(data, outputFile);
    }

    public record ConversionResult(DataNode data, FormatHandler outputHandler) {}
}