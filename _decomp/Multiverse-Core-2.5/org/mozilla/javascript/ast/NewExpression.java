// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.Iterator;

public class NewExpression extends FunctionCall
{
    private ObjectLiteral initializer;
    
    public NewExpression() {
        this.type = 30;
    }
    
    public NewExpression(final int pos) {
        super(pos);
        this.type = 30;
    }
    
    public NewExpression(final int pos, final int len) {
        super(pos, len);
        this.type = 30;
    }
    
    public ObjectLiteral getInitializer() {
        return this.initializer;
    }
    
    public void setInitializer(final ObjectLiteral initializer) {
        this.initializer = initializer;
        if (initializer != null) {
            initializer.setParent(this);
        }
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append("new ");
        sb.append(this.target.toSource(0));
        sb.append("(");
        if (this.arguments != null) {
            this.printList(this.arguments, sb);
        }
        sb.append(")");
        if (this.initializer != null) {
            sb.append(" ");
            sb.append(this.initializer.toSource(0));
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.target.visit(v);
            for (final AstNode arg : this.getArguments()) {
                arg.visit(v);
            }
            if (this.initializer != null) {
                this.initializer.visit(v);
            }
        }
    }
}
