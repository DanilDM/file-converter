package com.example.converter.format.csv;

import com.example.converter.format.FormatHandler;
import com.example.converter.model.DataNode;
import com.example.converter.exception.ConversionException;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class CsvHandler implements FormatHandler {

    @Override
    public DataNode parse(File file) {
        try (CSVReader reader = new CSVReader(new FileReader(file))) {
            List<String[]> allRows = reader.readAll();
            if (allRows.isEmpty()) {
                return new DataNode(Collections.emptyMap());
            }

            // headers
            String[] headers = allRows.get(0);
            List<Map<String, String>> dataList = new ArrayList<>();

            for (int i = 1; i < allRows.size(); i++) {
                String[] row = allRows.get(i);
                Map<String, String> rowMap = new LinkedHashMap<>();
                for (int j = 0; j < headers.length; j++) {
                    rowMap.put(headers[j], j < row.length ? row[j] : "");
                }
                dataList.add(rowMap);
            }

            Map<String, Object> data = new HashMap<>();
            data.put("rows", dataList);
            return new DataNode(data);

        } catch (IOException | com.opencsv.exceptions.CsvException e) {
            throw new ConversionException("Invalid CSV file: " + e.getMessage());
        }
    }

    @Override
    public void generate(DataNode data, File output) {
        try (CSVWriter writer = new CSVWriter(new FileWriter(output))) {
            Object rawRows = data.getData().get("rows");
            if (!(rawRows instanceof List)) {
                throw new ConversionException("Invalid data format for CSV generation");
            } else if ( rawRows == null || ((List<?>) rawRows).isEmpty() ) {
                return;
            }

            List<Map<String, String>> rows = new ArrayList<>();
            for (Object rowObj : (List<?>) rawRows) {
                if (!(rowObj instanceof Map)) {
                    throw new ConversionException("Invalid row format for CSV generation");
                }
                Map<?, ?> map = (Map<?, ?>) rowObj;
                Map<String, String> safeMap = new LinkedHashMap<>();
                for (Map.Entry<?, ?> entry : map.entrySet()) {
                    safeMap.put(entry.getKey().toString(), entry.getValue() == null ? "" : entry.getValue().toString());
                }
                rows.add(safeMap);
            }

            // headers
            Set<String> headersSet = rows.get(0).keySet();
            String[] headers = headersSet.toArray(new String[0]);
            writer.writeNext(headers);

            // data
            for (Map<String, String> row : rows) {
                String[] line = Arrays.stream(headers)
                    .map(h -> row.getOrDefault(h, ""))
                    .toArray(String[]::new);
                writer.writeNext(line);
            }

        } catch (IOException e) {
            throw new ConversionException("Failed to write CSV: " + e.getMessage());
        }
    }
}