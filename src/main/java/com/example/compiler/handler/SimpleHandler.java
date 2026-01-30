package com.example.compiler.handler;

import cn.hutool.json.JSONUtil;
import com.example.compiler.ir.RawValue;
import com.example.compiler.ir.StatementIR;
import com.example.compiler.ir.StatementOut;
import com.example.compiler.ir.StatementState;
import com.example.compiler.service.Services;

import java.util.HashMap;
import java.util.Map;

public class SimpleHandler implements StmtHandler {
    public enum Mode {
        DIRECT_JSON,
        POJO
    }

    public interface ParamFiller<T> {
        void fill(ParamReader reader, T target);
    }

    private final Mode mode;
    private final Object dto;
    private final ParamFiller<Object> filler;

    public SimpleHandler() {
        this.mode = Mode.DIRECT_JSON;
        this.dto = null;
        this.filler = null;
    }

    public SimpleHandler(Object dto, ParamFiller<Object> filler) {
        this.mode = Mode.POJO;
        this.dto = dto;
        this.filler = filler;
    }

    @Override
    public StatementOut handle(StatementState state, Services services) {
        StatementIR ir = state.getIr();
        ParamReader reader = new DefaultParamReader(ir.getRaw());
        Object stmtParam;
        if (mode == Mode.POJO) {
            Object target = dto;
            if (filler != null) {
                filler.fill(reader, target);
            }
            stmtParam = target;
        } else {
            Map<String, Object> rawText = new HashMap<String, Object>();
            for (Map.Entry<String, RawValue> entry : ir.getRaw().entrySet()) {
                rawText.put(entry.getKey(), entry.getValue().getText());
            }
            stmtParam = JSONUtil.parseObj(rawText);
        }
        return new StatementOut(ir.getType(), stmtParam);
    }
}
