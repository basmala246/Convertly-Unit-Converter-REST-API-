package com.example.convertly.util;

import com.example.convertly.exception.InvalidUnitException;

public class EnumValidator {
    public static <E extends Enum<E>> E parseEnum(Class<E> enumClass, String value, String category) {
        try {
            return Enum.valueOf(enumClass, value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidUnitException("Unit '" + value + "' is not valid for category '" + category + "'");
        }
    }
}
