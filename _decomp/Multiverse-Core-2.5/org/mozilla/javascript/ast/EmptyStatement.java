// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class EmptyStatement extends AstNode
{
    public EmptyStatement() {
        this.type = 129;
    }
    
    public EmptyStatement(final int pos) {
        super(pos);
        this.type = 129;
    }
    
    public EmptyStatement(final int pos, final int len) {
        super(pos, len);
        this.type = 129;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth)).append(";\n");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
