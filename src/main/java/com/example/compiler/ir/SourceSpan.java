package com.example.compiler.ir;

public class SourceSpan {
    private final int startIndex;
    private final int endIndex;
    private final int startLine;
    private final int startColumn;
    private final int endLine;
    private final int endColumn;

    public SourceSpan(int startIndex, int endIndex, int startLine, int startColumn, int endLine, int endColumn) {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.startLine = startLine;
        this.startColumn = startColumn;
        this.endLine = endLine;
        this.endColumn = endColumn;
    }

    public int getStartIndex() {
        return startIndex;
    }

    public int getEndIndex() {
        return endIndex;
    }

    public int getStartLine() {
        return startLine;
    }

    public int getStartColumn() {
        return startColumn;
    }

    public int getEndLine() {
        return endLine;
    }

    public int getEndColumn() {
        return endColumn;
    }
}
