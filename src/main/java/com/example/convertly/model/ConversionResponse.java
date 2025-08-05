package com.example.convertly.model;

public class ConversionResponse {
    private double result;
    private double originalValue;
    private String fromUnit;
    private String toUnit;
    private String category;
    private String status;
    private String formula;

    public ConversionResponse(double result, double originalValue, String fromUnit, String toUnit, String category, String status, String formula) {
        this.result = result;
        this.originalValue = originalValue;
        this.fromUnit = fromUnit;
        this.toUnit = toUnit;
        this.category = category;
        this.status = status;
        this.formula = formula;
    }

    public double getResult() {
        return result;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public double getOriginalValue() {
        return originalValue;
    }

    public void setOriginalValue(double originalValue) {
        this.originalValue = originalValue;
    }

    public String getFromUnit() {
        return fromUnit;
    }

    public void setFromUnit(String fromUnit) {
        this.fromUnit = fromUnit;
    }

    public String getToUnit() {
        return toUnit;
    }

    public void setToUnit(String toUnit) {
        this.toUnit = toUnit;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        this.formula = formula;
    }
}
