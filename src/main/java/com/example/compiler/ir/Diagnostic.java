package com.example.compiler.ir;

public class Diagnostic {
    private final String code;
    private final String message;
    private final SourceSpan span;
    private final DiagnosticSeverity severity;

    public Diagnostic(String code, String message, SourceSpan span, DiagnosticSeverity severity) {
        this.code = code;
        this.message = message;
        this.span = span;
        this.severity = severity;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public SourceSpan getSpan() {
        return span;
    }

    public DiagnosticSeverity getSeverity() {
        return severity;
    }
}
