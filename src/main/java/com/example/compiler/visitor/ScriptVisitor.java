package com.example.compiler.visitor;

import com.example.compiler.ir.RawValue;
import com.example.compiler.ir.SourceSpan;
import com.example.compiler.ir.StatementIR;
import com.example.compiler.ir.StmtType;

import java.util.HashMap;
import java.util.Map;

public class ScriptVisitor {
    public StatementIR visitResistanceStatement(String ch1, String ch2, int startIndex, int endIndex) {
        Map<String, RawValue> raw = new HashMap<String, RawValue>();
        raw.put("CH1", new RawValue(ch1));
        raw.put("CH2", new RawValue(ch2));
        SourceSpan span = new SourceSpan(startIndex, endIndex, 0, 0, 0, 0);
        return new StatementIR(StmtType.RESISTANCE, raw, span);
    }
}
