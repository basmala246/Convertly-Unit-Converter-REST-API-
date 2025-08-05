package com.example.convertly.service;

import com.example.convertly.enums.LengthUnit;
import com.example.convertly.model.ConversionRequest;
import com.example.convertly.util.EnumValidator;
import org.springframework.stereotype.Service;

@Service
public class LengthService {

    public record ConversionResult(double result, String formula) {}

    public ConversionResult convert(ConversionRequest request) {
        LengthUnit from = EnumValidator.parseEnum(LengthUnit.class, request.getFromUnit(), request.getCategory());
        LengthUnit to = EnumValidator.parseEnum(LengthUnit.class, request.getToUnit(), request.getCategory());
        double value = request.getValue();

        double inMeters = switch (from) {
            case METER -> value;
            case KILOMETER -> value * 1000;
            case MILE -> value * 1609.34;
            case INCH -> value * 0.0254;
            case FOOT -> value * 0.3048;
        };

        double result = switch (to) {
            case METER -> inMeters;
            case KILOMETER -> inMeters / 1000;
            case MILE -> inMeters / 1609.34;
            case INCH -> inMeters / 0.0254;
            case FOOT -> inMeters / 0.3048;
        };

        String formula = "";

        if (from == LengthUnit.METER && to == LengthUnit.KILOMETER) {
            formula = "(" + value + " ÷ 1000) = " + result + " Kilometer";
        } else if (from == LengthUnit.KILOMETER && to == LengthUnit.METER) {
            formula = "(" + value + " × 1000) = " + result + " Meter";

        } else if (from == LengthUnit.METER && to == LengthUnit.MILE) {
            formula = "(" + value + " ÷ 1609.34) = " + result + " Mile";
        } else if (from == LengthUnit.MILE && to == LengthUnit.METER) {
            formula = "(" + value + " × 1609.34) = " + result + " Meter";

        } else if (from == LengthUnit.METER && to == LengthUnit.INCH) {
            formula = "(" + value + " ÷ 0.0254) = " + result + " Inch";
        } else if (from == LengthUnit.INCH && to == LengthUnit.METER) {
            formula = "(" + value + " × 0.0254) = " + result + " Meter";

        } else if (from == LengthUnit.METER && to == LengthUnit.FOOT) {
            formula = "(" + value + " ÷ 0.3048) = " + result + " Foot";
        } else if (from == LengthUnit.FOOT && to == LengthUnit.METER) {
            formula = "(" + value + " × 0.3048) = " + result + " Meter";

        } else if (from == LengthUnit.KILOMETER && to == LengthUnit.MILE) {
            formula = "(" + value + " × 1000 ÷ 1609.34) = " + result + " Mile";
        } else if (from == LengthUnit.MILE && to == LengthUnit.KILOMETER) {
            formula = "(" + value + " × 1609.34 ÷ 1000) = " + result + " Kilometer";

        } else if (from == LengthUnit.KILOMETER && to == LengthUnit.INCH) {
            formula = "(" + value + " × 1000 ÷ 0.0254) = " + result + " Inch";
        } else if (from == LengthUnit.INCH && to == LengthUnit.KILOMETER) {
            formula = "(" + value + " × 0.0254 ÷ 1000) = " + result + " Kilometer";

        } else if (from == LengthUnit.KILOMETER && to == LengthUnit.FOOT) {
            formula = "(" + value + " × 1000 ÷ 0.3048) = " + result + " Foot";
        } else if (from == LengthUnit.FOOT && to == LengthUnit.KILOMETER) {
            formula = "(" + value + " × 0.3048 ÷ 1000) = " + result + " Kilometer";

        } else if (from == LengthUnit.MILE && to == LengthUnit.INCH) {
            formula = "(" + value + " × 1609.34 ÷ 0.0254) = " + result + " Inch";
        } else if (from == LengthUnit.INCH && to == LengthUnit.MILE) {
            formula = "(" + value + " × 0.0254 ÷ 1609.34) = " + result + " Mile";

        } else if (from == LengthUnit.MILE && to == LengthUnit.FOOT) {
            formula = "(" + value + " × 1609.34 ÷ 0.3048) = " + result + " Foot";
        } else if (from == LengthUnit.FOOT && to == LengthUnit.MILE) {
            formula = "(" + value + " × 0.3048 ÷ 1609.34) = " + result + " Mile";

        } else if (from == LengthUnit.INCH && to == LengthUnit.FOOT) {
            formula = "(" + value + " × 0.0254 ÷ 0.3048) = " + result + " Foot";
        } else if (from == LengthUnit.FOOT && to == LengthUnit.INCH) {
            formula = "(" + value + " × 0.3048 ÷ 0.0254) = " + result + " Inch";

        } else {
            formula = value + " " + from.name() + " = " + result + " " + to.name();
        }

        return new ConversionResult(result, formula);
    }
}
