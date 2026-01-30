package com.example.compiler.registry;

import com.example.compiler.handler.PipelineHandler;
import com.example.compiler.handler.ResistanceAssembler;
import com.example.compiler.handler.SimpleHandler;
import com.example.compiler.handler.StmtHandler;
import com.example.compiler.ir.StmtType;
import com.example.compiler.processor.ExtractChannelsProcessor;
import com.example.compiler.processor.NailMappingProcessor;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class HandlerRegistry {
    private final Map<StmtType, StmtHandler> registry = new HashMap<StmtType, StmtHandler>();
    private final StmtHandler defaultHandler = new SimpleHandler();

    public HandlerRegistry() {
        registry.put(StmtType.RESISTANCE,
                new PipelineHandler(
                        Arrays.asList(
                                new ExtractChannelsProcessor("CH", 8),
                                new NailMappingProcessor()
                        ),
                        new ResistanceAssembler()
                ));
    }

    public StmtHandler getHandler(StmtType type) {
        StmtHandler handler = registry.get(type);
        if (handler == null) {
            return defaultHandler;
        }
        return handler;
    }

    public Map<StmtType, StmtHandler> getRegistry() {
        return registry;
    }
}
