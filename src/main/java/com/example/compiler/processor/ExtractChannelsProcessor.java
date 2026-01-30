package com.example.compiler.processor;

import com.example.compiler.handler.DefaultParamReader;
import com.example.compiler.handler.ParamReader;
import com.example.compiler.ir.StatementState;
import com.example.compiler.service.Services;

import java.util.Map;

public class ExtractChannelsProcessor implements Processor {
    private final String prefix;
    private final int count;

    public ExtractChannelsProcessor(String prefix, int count) {
        this.prefix = prefix;
        this.count = count;
    }

    @Override
    public void process(StatementState state, Services services) {
        ParamReader reader = new DefaultParamReader(state.getIr().getRaw());
        Map<String, String> channels = reader.channelMap(prefix, count);
        state.getWork().put("channels", channels);
    }

    @Override
    public String getName() {
        return "ExtractChannelsProcessor";
    }
}
