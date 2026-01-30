package com.example.compiler.service;

import java.math.BigDecimal;

public interface UnitService {
    BigDecimal convert(String text, String targetUnit);
}
