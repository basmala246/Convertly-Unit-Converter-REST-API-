package com.example.convertly.controller;

import com.example.convertly.model.ConversionRequest;
import com.example.convertly.model.ConversionResponse;
import com.example.convertly.service.*;
import com.example.convertly.exception.InvalidUnitException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/convert")
public class ConverterController {

    @Autowired
    private ConversionService conversionService;

    @PostMapping
    public ConversionResponse convert(@RequestBody ConversionRequest request) {
        Object resultObj = conversionService.convert(request);

        if (resultObj instanceof TemperatureService.ConversionResult temp) {
            return buildResponse(temp.result(), temp.formula(), request);
        } else if (resultObj instanceof LengthService.ConversionResult len) {
            return buildResponse(len.result(), len.formula(), request);
        } else if (resultObj instanceof WeightService.ConversionResult weight) {
            return buildResponse(weight.result(), weight.formula(), request);
        } else if (resultObj instanceof TimeService.ConversionResult time) {
            return buildResponse(time.result(), time.formula(), request);
        } else {
            throw new InvalidUnitException("Unsupported conversion result.");
        }
    }

    private ConversionResponse buildResponse(double result, String formula, ConversionRequest request) {
        return new ConversionResponse(
                result,
                request.getValue(),
                request.getFromUnit(),
                request.getToUnit(),
                request.getCategory(),
                "success",
                formula
        );
    }
}
