package com.example.compiler.processor;

import com.example.compiler.ir.StatementState;
import com.example.compiler.service.Services;

import java.util.Map;

public class NailMappingProcessor implements Processor {
    @Override
    public void process(StatementState state, Services services) {
        Object value = state.getWork().get("channels");
        if (!(value instanceof Map)) {
            return;
        }
        @SuppressWarnings("unchecked")
        Map<String, String> channels = (Map<String, String>) value;
        Map<String, String> nails = services.getNailMappingService().map(channels);
        state.getWork().put("nails", nails);
    }

    @Override
    public String getName() {
        return "NailMappingProcessor";
    }
}
