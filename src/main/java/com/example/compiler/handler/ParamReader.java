package com.example.compiler.handler;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;

public interface ParamReader {
    String str(String key);

    Optional<String> optStr(String key);

    BigDecimal decimal(String key);

    Map<String, String> channelMap(String prefix, int count);
}
