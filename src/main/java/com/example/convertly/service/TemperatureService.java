package com.example.convertly.service;

import com.example.convertly.enums.TemperatureUnit;
import com.example.convertly.model.ConversionRequest;
import com.example.convertly.util.EnumValidator;
import org.springframework.stereotype.Service;

@Service
public class TemperatureService {

    public record ConversionResult(double result, String formula) {}

    public ConversionResult convert(ConversionRequest request) {
        TemperatureUnit from = EnumValidator.parseEnum(TemperatureUnit.class, request.getFromUnit(), request.getCategory());
        TemperatureUnit to = EnumValidator.parseEnum(TemperatureUnit.class, request.getToUnit(), request.getCategory());
        double value = request.getValue();

        double result = 0;
        String formula = "";

        if (from == TemperatureUnit.CELSIUS && to == TemperatureUnit.FAHRENHEIT) {
            result = (value * 9 / 5) + 32;
            formula = "(" + value + " × 9/5) + 32 = " + result + " Fahrenheit";

        } else if (from == TemperatureUnit.CELSIUS && to == TemperatureUnit.KELVIN) {
            result = value + 273.15;
            formula = value + " + 273.15 = " + result + " Kelvin";

        } else if (from == TemperatureUnit.FAHRENHEIT && to == TemperatureUnit.CELSIUS) {
            result = (value - 32) * 5 / 9;
            formula = "(" + value + " - 32) × 5/9 = " + result + " Celsius";

        } else if (from == TemperatureUnit.FAHRENHEIT && to == TemperatureUnit.KELVIN) {
            result = ((value - 32) * 5 / 9) + 273.15;
            formula = "((" + value + " - 32) × 5/9) + 273.15 = " + result + " Kelvin";

        } else if (from == TemperatureUnit.KELVIN && to == TemperatureUnit.CELSIUS) {
            result = value - 273.15;
            formula = value + " - 273.15 = " + result + " Celsius";

        } else if (from == TemperatureUnit.KELVIN && to == TemperatureUnit.FAHRENHEIT) {
            result = (value - 273.15) * 9 / 5 + 32;
            formula = "(" + value + " - 273.15) × 9/5 + 32 = " + result + " Fahrenheit";

        } else {
            result = value;
            formula = value + " " + from.name().charAt(0) + from.name().substring(1).toLowerCase() +
                    " = " + result + " " + to.name().charAt(0) + to.name().substring(1).toLowerCase();
        }

        return new ConversionResult(result, formula);
    }
}
