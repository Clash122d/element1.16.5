// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class Yield extends AstNode
{
    private AstNode value;
    
    public Yield() {
        this.type = 73;
    }
    
    public Yield(final int pos) {
        super(pos);
        this.type = 73;
    }
    
    public Yield(final int pos, final int len) {
        super(pos, len);
        this.type = 73;
    }
    
    public Yield(final int pos, final int len, final AstNode value) {
        super(pos, len);
        this.type = 73;
        this.setValue(value);
    }
    
    public AstNode getValue() {
        return this.value;
    }
    
    public void setValue(final AstNode expr) {
        this.value = expr;
        if (expr != null) {
            expr.setParent(this);
        }
    }
    
    @Override
    public String toSource(final int depth) {
        return (this.value == null) ? "yield" : ("yield " + this.value.toSource(0));
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this) && this.value != null) {
            this.value.visit(v);
        }
    }
}
