package com.example.compiler.handler;

import cn.hutool.json.JSONUtil;
import com.example.compiler.ir.StatementState;

import java.util.HashMap;
import java.util.Map;

public class ResistanceAssembler implements PipelineHandler.StatementAssembler {
    @Override
    public Object assemble(StatementState state) {
        Map<String, Object> payload = new HashMap<String, Object>();
        payload.put("channels", state.getWork().get("channels"));
        payload.put("nails", state.getWork().get("nails"));
        return JSONUtil.parseObj(payload);
    }
}
