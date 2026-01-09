package com.example.converter.cli;

import java.util.HashMap;
import java.util.Map;

public class CliArgsParser {

    private final Map<String, String> argsMap = new HashMap<>();

    public CliArgsParser(String[] args) {
        parse(args);
    }

    private void parse(String[] args) {
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            if (!arg.startsWith("--")) continue;

            if (i + 1 >= args.length || args[i + 1].startsWith("--")) {
                throw new IllegalArgumentException("Missing value for argument: " + arg);
            }

            argsMap.put(arg, args[i + 1]);
            i++;
        }
    }

    public String getInput() {
        return getRequired("--input");
    }

    public String getOutput() {
        return getRequired("--output");
    }

    private String getRequired(String arg) {
        String value = argsMap.get(arg);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing required argument: " + arg);
        }
        return value;
    }
}
