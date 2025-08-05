package com.example.convertly.controller;

import com.example.convertly.enums.*;
import com.example.convertly.model.ConversionRequest;
import com.example.convertly.exception.InvalidUnitException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ConverterMetaController {

    @GetMapping("/categories")
    public List<String> getCategories() {
        return List.of("temperature", "length", "weight", "time");
    }

    @GetMapping("/units")
    public List<String> getUnits(@RequestParam String category) {
        return switch (category.toLowerCase()) {
            case "temperature" -> enumToList(TemperatureUnit.class);
            case "length" -> enumToList(LengthUnit.class);
            case "weight" -> enumToList(WeightUnit.class);
            case "time" -> enumToList(TimeUnit.class);
            default -> throw new InvalidUnitException("Invalid category: " + category);
        };
    }

    @GetMapping("/sample-payload")
    public ConversionRequest getSamplePayload() {
        return new ConversionRequest("temperature", "celsius", "fahrenheit", 25);
    }

    private <E extends Enum<E>> List<String> enumToList(Class<E> enumClass) {
        return List.of(enumClass.getEnumConstants()).stream()
                .map(e -> e.name().toLowerCase())
                .toList();
    }
}
