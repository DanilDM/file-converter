package com.example.converter.utils;

import java.io.File;

public class FileUtils {
    public static String getExtension(File file) {
        String name = file.getName();
        int lastDot = name.lastIndexOf(".");
        if (lastDot == -1 || lastDot == name.length() - 1) {
            throw new IllegalArgumentException("File has no extension: " + name);
        }
        return name.substring(lastDot + 1).toLowerCase();
    }

    public static void validateFileExists(File file) {
        if (!file.exists() || !file.isFile()) {
            throw new IllegalArgumentException("File not found: " + file.getPath());
        }
    }
}