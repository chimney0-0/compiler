package com.example.compiler.processor;

public class UnitRule {
    private final String rawKey;
    private final String targetUnit;
    private final String outKey;

    public UnitRule(String rawKey, String targetUnit, String outKey) {
        this.rawKey = rawKey;
        this.targetUnit = targetUnit;
        this.outKey = outKey;
    }

    public String getRawKey() {
        return rawKey;
    }

    public String getTargetUnit() {
        return targetUnit;
    }

    public String getOutKey() {
        return outKey;
    }
}
