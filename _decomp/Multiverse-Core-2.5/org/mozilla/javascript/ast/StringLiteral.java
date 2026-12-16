// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import org.mozilla.javascript.ScriptRuntime;

public class StringLiteral extends AstNode
{
    private String value;
    private char quoteChar;
    
    public StringLiteral() {
        this.type = 41;
    }
    
    public StringLiteral(final int pos) {
        super(pos);
        this.type = 41;
    }
    
    public StringLiteral(final int pos, final int len) {
        super(pos, len);
        this.type = 41;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public String getValue(final boolean includeQuotes) {
        if (!includeQuotes) {
            return this.value;
        }
        return String.valueOf(this.quoteChar) + this.value + this.quoteChar;
    }
    
    public void setValue(final String value) {
        this.assertNotNull(value);
        this.value = value;
    }
    
    public char getQuoteCharacter() {
        return this.quoteChar;
    }
    
    public void setQuoteCharacter(final char c) {
        this.quoteChar = c;
    }
    
    @Override
    public String toSource(final int depth) {
        return this.makeIndent(depth) + this.quoteChar + ScriptRuntime.escapeString(this.value, this.quoteChar) + this.quoteChar;
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
