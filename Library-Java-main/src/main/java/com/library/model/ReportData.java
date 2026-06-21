package com.library.model;

import java.util.ArrayList;
import java.util.List;

public class ReportData {

    private final String[] columns;
    private final List<Object[]> rows = new ArrayList<>();

    public ReportData(String[] columns) {
        this.columns = columns;
    }

    public String[] getColumns() {
        return columns;
    }

    public List<Object[]> getRows() {
        return rows;
    }

    public void addRow(Object... values) {
        rows.add(values);
    }
}