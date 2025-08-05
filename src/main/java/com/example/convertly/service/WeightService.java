package com.example.convertly.service;

import com.example.convertly.enums.WeightUnit;
import com.example.convertly.model.ConversionRequest;
import com.example.convertly.util.EnumValidator;
import org.springframework.stereotype.Service;

@Service
public class WeightService {

    public record ConversionResult(double result, String formula) {}

    public ConversionResult convert(ConversionRequest request) {
        WeightUnit from = EnumValidator.parseEnum(WeightUnit.class, request.getFromUnit(), request.getCategory());
        WeightUnit to = EnumValidator.parseEnum(WeightUnit.class, request.getToUnit(), request.getCategory());
        double value = request.getValue();

        double inGrams = switch (from) {
            case GRAM -> value;
            case KILOGRAM -> value * 1000;
            case POUND -> value * 453.592;
            case OUNCE -> value * 28.3495;
        };

        double result = switch (to) {
            case GRAM -> inGrams;
            case KILOGRAM -> inGrams / 1000;
            case POUND -> inGrams / 453.592;
            case OUNCE -> inGrams / 28.3495;
        };

        String formula = "";

        if (from == WeightUnit.GRAM && to == WeightUnit.KILOGRAM) {
            formula = "(" + value + " × 1/1000) = " + result + " Kilogram";
        } else if (from == WeightUnit.KILOGRAM && to == WeightUnit.GRAM) {
            formula = "(" + value + " × 1000) = " + result + " Gram";

        } else if (from == WeightUnit.GRAM && to == WeightUnit.POUND) {
            formula = "(" + value + " ÷ 453.592) = " + result + " Pound";
        } else if (from == WeightUnit.POUND && to == WeightUnit.GRAM) {
            formula = "(" + value + " × 453.592) = " + result + " Gram";

        } else if (from == WeightUnit.GRAM && to == WeightUnit.OUNCE) {
            formula = "(" + value + " ÷ 28.3495) = " + result + " Ounce";
        } else if (from == WeightUnit.OUNCE && to == WeightUnit.GRAM) {
            formula = "(" + value + " × 28.3495) = " + result + " Gram";

        } else if (from == WeightUnit.KILOGRAM && to == WeightUnit.POUND) {
            formula = "(" + value + " × 1000 ÷ 453.592) = " + result + " Pound";
        } else if (from == WeightUnit.POUND && to == WeightUnit.KILOGRAM) {
            formula = "(" + value + " × 453.592 ÷ 1000) = " + result + " Kilogram";

        } else if (from == WeightUnit.KILOGRAM && to == WeightUnit.OUNCE) {
            formula = "(" + value + " × 1000 ÷ 28.3495) = " + result + " Ounce";
        } else if (from == WeightUnit.OUNCE && to == WeightUnit.KILOGRAM) {
            formula = "(" + value + " × 28.3495 ÷ 1000) = " + result + " Kilogram";

        } else if (from == WeightUnit.POUND && to == WeightUnit.OUNCE) {
            formula = "(" + value + " × 453.592 ÷ 28.3495) = " + result + " Ounce";
        } else if (from == WeightUnit.OUNCE && to == WeightUnit.POUND) {
            formula = "(" + value + " × 28.3495 ÷ 453.592) = " + result + " Pound";

        } else {
            formula = value + " " + from.name() + " = " + result + " " + to.name();
        }

        return new ConversionResult(result, formula);
    }
}
