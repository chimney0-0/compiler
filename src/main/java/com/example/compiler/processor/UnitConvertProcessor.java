package com.example.compiler.processor;

import com.example.compiler.ir.RawValue;
import com.example.compiler.ir.StatementState;
import com.example.compiler.service.Services;

import java.math.BigDecimal;
import java.util.List;

public class UnitConvertProcessor implements Processor {
    private final List<UnitRule> rules;

    public UnitConvertProcessor(List<UnitRule> rules) {
        this.rules = rules;
    }

    @Override
    public void process(StatementState state, Services services) {
        for (UnitRule rule : rules) {
            RawValue rawValue = state.getIr().getRaw().get(rule.getRawKey());
            if (rawValue == null) {
                continue;
            }
            BigDecimal converted = services.getUnitService().convert(rawValue.getText(), rule.getTargetUnit());
            state.getWork().put(rule.getOutKey(), converted);
        }
    }

    @Override
    public String getName() {
        return "UnitConvertProcessor";
    }
}
