package com.example.compiler.handler;

import com.example.compiler.ir.RawValue;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class DefaultParamReader implements ParamReader {
    private final Map<String, RawValue> raw;

    public DefaultParamReader(Map<String, RawValue> raw) {
        this.raw = raw;
    }

    @Override
    public String str(String key) {
        RawValue value = raw.get(key);
        if (value == null) {
            return null;
        }
        return value.getText();
    }

    @Override
    public Optional<String> optStr(String key) {
        return Optional.ofNullable(str(key));
    }

    @Override
    public BigDecimal decimal(String key) {
        String text = str(key);
        if (text == null) {
            return null;
        }
        return new BigDecimal(text);
    }

    @Override
    public Map<String, String> channelMap(String prefix, int count) {
        Map<String, String> map = new HashMap<String, String>();
        for (int i = 1; i <= count; i++) {
            String key = prefix + i;
            String value = str(key);
            if (value != null) {
                map.put(key, value);
            }
        }
        return map;
    }
}
