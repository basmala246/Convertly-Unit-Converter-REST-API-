package com.example.convertly.service;

import com.example.convertly.enums.Category;
import com.example.convertly.model.ConversionRequest;
import com.example.convertly.exception.InvalidUnitException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConversionService {

    @Autowired
    private TemperatureService temperatureService;

    @Autowired
    private LengthService lengthService;

    @Autowired
    private WeightService weightService;

    @Autowired
    private TimeService timeService;

    public TemperatureService getTemperatureService() {
        return temperatureService;
    }

    public LengthService getLengthService() {
        return lengthService;
    }

    public WeightService getWeightService() {
        return weightService;
    }

    public TimeService getTimeService() {
        return timeService;
    }

    public Object convert(ConversionRequest request) {

        
        if (request.getCategory() == null || request.getCategory().isBlank()) {
            throw new InvalidUnitException("Category is required.");
        }

        if (request.getFromUnit() == null || request.getFromUnit().isBlank()) {
            throw new InvalidUnitException("From unit is required.");
        }

        if (request.getToUnit() == null || request.getToUnit().isBlank()) {
            throw new InvalidUnitException("To unit is required.");
        }

        if (request.getValue() == 0) {
            throw new InvalidUnitException("Value must be greater than 0.");
        }

        Category category;
        try {
            category = Category.valueOf(request.getCategory().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidUnitException("Invalid category: " + request.getCategory());
        }

        
        if ((category == Category.WEIGHT || category == Category.TIME) && request.getValue() < 0) {
            throw new InvalidUnitException("Negative values are not allowed for " + category.name().toLowerCase() + ".");
        }

        
        return switch (category) {
            case TEMPERATURE -> temperatureService.convert(request);
            case LENGTH -> lengthService.convert(request);
            case WEIGHT -> weightService.convert(request);
            case TIME -> timeService.convert(request);
        };
    }
}
