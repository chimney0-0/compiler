package com.example.compiler.ir;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class StatementIR {
    private final StmtType type;
    private final Map<String, RawValue> raw;
    private final SourceSpan span;

    public StatementIR(StmtType type, Map<String, RawValue> raw, SourceSpan span) {
        this.type = type;
        this.raw = raw == null ? new HashMap<String, RawValue>() : new HashMap<String, RawValue>(raw);
        this.span = span;
    }

    public StmtType getType() {
        return type;
    }

    public Map<String, RawValue> getRaw() {
        return Collections.unmodifiableMap(raw);
    }

    public SourceSpan getSpan() {
        return span;
    }
}
