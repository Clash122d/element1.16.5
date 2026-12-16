// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class WhileLoop extends Loop
{
    private AstNode condition;
    
    public WhileLoop() {
        this.type = 118;
    }
    
    public WhileLoop(final int pos) {
        super(pos);
        this.type = 118;
    }
    
    public WhileLoop(final int pos, final int len) {
        super(pos, len);
        this.type = 118;
    }
    
    public AstNode getCondition() {
        return this.condition;
    }
    
    public void setCondition(final AstNode condition) {
        this.assertNotNull(condition);
        (this.condition = condition).setParent(this);
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append("while (");
        sb.append(this.condition.toSource(0));
        sb.append(") ");
        if (this.body.getType() == 130) {
            sb.append(this.body.toSource(depth).trim());
            sb.append("\n");
        }
        else {
            sb.append("\n").append(this.body.toSource(depth + 1));
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.condition.visit(v);
            this.body.visit(v);
        }
    }
}
