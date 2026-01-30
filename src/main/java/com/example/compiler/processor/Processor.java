package com.example.compiler.processor;

import com.example.compiler.ir.StatementState;
import com.example.compiler.service.Services;

public interface Processor {
    void process(StatementState state, Services services);

    String getName();
}
