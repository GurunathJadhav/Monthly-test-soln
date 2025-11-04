package com.aseuro.payload;

public class ValidationError {
    private int rowNumber;
    private String message;

    public ValidationError(int rowNumber, String message) {
        this.rowNumber = rowNumber;
        this.message = message;
    }

    public int getRowNumber() { return rowNumber; }
    public String getMessage() { return message; }
}
