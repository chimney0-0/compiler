package com.example.compiler.handler;

import cn.hutool.json.JSONUtil;
import com.example.compiler.ir.StatementOut;
import com.example.compiler.ir.StatementState;
import com.example.compiler.ir.TraceEvent;
import com.example.compiler.processor.Processor;
import com.example.compiler.service.Services;

import java.util.List;

public class PipelineHandler implements StmtHandler {
    public interface StatementAssembler {
        Object assemble(StatementState state);
    }

    private final List<Processor> processors;
    private final StatementAssembler assembler;

    public PipelineHandler(List<Processor> processors, StatementAssembler assembler) {
        this.processors = processors;
        this.assembler = assembler;
    }

    @Override
    public StatementOut handle(StatementState state, Services services) {
        for (Processor processor : processors) {
            runWithTrace(state, services, processor);
        }
        Object stmtParam = assembler.assemble(state);
        JSONUtil.toJsonStr(stmtParam);
        return new StatementOut(state.getIr().getType(), stmtParam);
    }

    private void runWithTrace(StatementState state, Services services, Processor processor) {
        String before = JSONUtil.toJsonStr(state.getWork());
        long start = System.currentTimeMillis();
        processor.process(state, services);
        long elapsed = System.currentTimeMillis() - start;
        String after = JSONUtil.toJsonStr(state.getWork());
        state.getTrace().add(new TraceEvent(processor.getName(), before, after, elapsed));
    }
}
