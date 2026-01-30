package com.example.compiler.handler;

import com.example.compiler.ir.StatementOut;
import com.example.compiler.ir.StatementState;
import com.example.compiler.service.Services;

public interface StmtHandler {
    StatementOut handle(StatementState state, Services services);
}
