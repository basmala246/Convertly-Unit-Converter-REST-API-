package com.example.convertly.service;

import com.example.convertly.enums.TimeUnit;
import com.example.convertly.model.ConversionRequest;
import com.example.convertly.util.EnumValidator;
import org.springframework.stereotype.Service;

@Service
public class TimeService {

    public record ConversionResult(double result, String formula) {}

    public ConversionResult convert(ConversionRequest request) {
        TimeUnit from = EnumValidator.parseEnum(TimeUnit.class, request.getFromUnit(), request.getCategory());
        TimeUnit to = EnumValidator.parseEnum(TimeUnit.class, request.getToUnit(), request.getCategory());
        double value = request.getValue();

        double inSeconds = switch (from) {
            case SECOND -> value;
            case MINUTE -> value * 60;
            case HOUR -> value * 3600;
            case DAY -> value * 86400;
        };

        double result = switch (to) {
            case SECOND -> inSeconds;
            case MINUTE -> inSeconds / 60;
            case HOUR -> inSeconds / 3600;
            case DAY -> inSeconds / 86400;
        };

        String formula = "";

        if (from == TimeUnit.SECOND && to == TimeUnit.MINUTE) {
            formula = "(" + value + " ÷ 60) = " + result + " Minute";
        } else if (from == TimeUnit.MINUTE && to == TimeUnit.SECOND) {
            formula = "(" + value + " × 60) = " + result + " Second";

        } else if (from == TimeUnit.SECOND && to == TimeUnit.HOUR) {
            formula = "(" + value + " ÷ 3600) = " + result + " Hour";
        } else if (from == TimeUnit.HOUR && to == TimeUnit.SECOND) {
            formula = "(" + value + " × 3600) = " + result + " Second";

        } else if (from == TimeUnit.SECOND && to == TimeUnit.DAY) {
            formula = "(" + value + " ÷ 86400) = " + result + " Day";
        } else if (from == TimeUnit.DAY && to == TimeUnit.SECOND) {
            formula = "(" + value + " × 86400) = " + result + " Second";

        } else if (from == TimeUnit.MINUTE && to == TimeUnit.HOUR) {
            formula = "(" + value + " × 60 ÷ 3600) = " + result + " Hour";
        } else if (from == TimeUnit.HOUR && to == TimeUnit.MINUTE) {
            formula = "(" + value + " × 3600 ÷ 60) = " + result + " Minute";

        } else if (from == TimeUnit.MINUTE && to == TimeUnit.DAY) {
            formula = "(" + value + " × 60 ÷ 86400) = " + result + " Day";
        } else if (from == TimeUnit.DAY && to == TimeUnit.MINUTE) {
            formula = "(" + value + " × 86400 ÷ 60) = " + result + " Minute";

        } else if (from == TimeUnit.HOUR && to == TimeUnit.DAY) {
            formula = "(" + value + " × 3600 ÷ 86400) = " + result + " Day";
        } else if (from == TimeUnit.DAY && to == TimeUnit.HOUR) {
            formula = "(" + value + " × 86400 ÷ 3600) = " + result + " Hour";

        } else {
            formula = value + " " + from.name() + " = " + result + " " + to.name();
        }

        return new ConversionResult(result, formula);
    }
}
