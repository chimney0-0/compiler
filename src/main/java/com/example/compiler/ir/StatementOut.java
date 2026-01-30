package com.example.compiler.ir;

public class StatementOut {
    private final StmtType type;
    private final Object stmtParam;

    public StatementOut(StmtType type, Object stmtParam) {
        this.type = type;
        this.stmtParam = stmtParam;
    }

    public StmtType getType() {
        return type;
    }

    public Object getStmtParam() {
        return stmtParam;
    }
}
