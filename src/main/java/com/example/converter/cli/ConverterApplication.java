package com.example.converter.cli;

import com.example.converter.core.ConverterFacade;

public class ConverterApplication {

    public static void main(String[] args) {
        try {
            CliArgsParser parser = new CliArgsParser(args);

            ConverterFacade facade = new ConverterFacade();
            facade.convert(
                parser.getInput(),
                parser.getOutput()
            );

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.err.println("Usage: java -jar file-converter.jar --input input.json --output output.xml");
        }
    }
}