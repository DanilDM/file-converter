package com.example.converter.format;

import com.example.converter.model.DataNode;
import java.io.File;

public interface FormatHandler {
    DataNode parse(File file);
    void generate(DataNode data, File output);
}