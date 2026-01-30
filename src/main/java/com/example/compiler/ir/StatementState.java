package com.example.compiler.ir;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatementState {
    private final StatementIR ir;
    private final Map<String, Object> work;
    private final List<Diagnostic> diagnostics;
    private final List<TraceEvent> trace;

    public StatementState(StatementIR ir) {
        this.ir = ir;
        this.work = new HashMap<String, Object>();
        this.diagnostics = new ArrayList<Diagnostic>();
        this.trace = new ArrayList<TraceEvent>();
    }

    public StatementIR getIr() {
        return ir;
    }

    public Map<String, Object> getWork() {
        return work;
    }

    public List<Diagnostic> getDiagnostics() {
        return diagnostics;
    }

    public List<TraceEvent> getTrace() {
        return trace;
    }
}
