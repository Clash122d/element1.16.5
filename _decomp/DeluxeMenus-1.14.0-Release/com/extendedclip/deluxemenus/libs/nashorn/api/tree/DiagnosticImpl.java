// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Source;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.Token;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ParserException;

final class DiagnosticImpl implements Diagnostic
{
    private final ParserException exp;
    private final Kind kind;
    
    DiagnosticImpl(final ParserException exp, final Kind kind) {
        this.exp = exp;
        this.kind = kind;
    }
    
    @Override
    public Kind getKind() {
        return this.kind;
    }
    
    @Override
    public long getPosition() {
        return this.exp.getPosition();
    }
    
    @Override
    public String getFileName() {
        return this.exp.getFileName();
    }
    
    @Override
    public long getLineNumber() {
        return this.exp.getLineNumber();
    }
    
    @Override
    public long getColumnNumber() {
        return this.exp.getColumnNumber();
    }
    
    @Override
    public String getCode() {
        final long token = this.exp.getToken();
        return (token < 0L) ? null : Token.toString(null, token, true);
    }
    
    @Override
    public String getMessage() {
        return this.exp.getMessage();
    }
    
    @Override
    public String toString() {
        return this.getMessage();
    }
}
