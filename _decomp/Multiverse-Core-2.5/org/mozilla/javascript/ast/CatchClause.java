// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class CatchClause extends AstNode
{
    private Name varName;
    private AstNode catchCondition;
    private Block body;
    private int ifPosition;
    private int lp;
    private int rp;
    
    public CatchClause() {
        this.ifPosition = -1;
        this.lp = -1;
        this.rp = -1;
        this.type = 125;
    }
    
    public CatchClause(final int pos) {
        super(pos);
        this.ifPosition = -1;
        this.lp = -1;
        this.rp = -1;
        this.type = 125;
    }
    
    public CatchClause(final int pos, final int len) {
        super(pos, len);
        this.ifPosition = -1;
        this.lp = -1;
        this.rp = -1;
        this.type = 125;
    }
    
    public Name getVarName() {
        return this.varName;
    }
    
    public void setVarName(final Name varName) {
        this.assertNotNull(varName);
        (this.varName = varName).setParent(this);
    }
    
    public AstNode getCatchCondition() {
        return this.catchCondition;
    }
    
    public void setCatchCondition(final AstNode catchCondition) {
        this.catchCondition = catchCondition;
        if (catchCondition != null) {
            catchCondition.setParent(this);
        }
    }
    
    public Block getBody() {
        return this.body;
    }
    
    public void setBody(final Block body) {
        this.assertNotNull(body);
        (this.body = body).setParent(this);
    }
    
    public int getLp() {
        return this.lp;
    }
    
    public void setLp(final int lp) {
        this.lp = lp;
    }
    
    public int getRp() {
        return this.rp;
    }
    
    public void setRp(final int rp) {
        this.rp = rp;
    }
    
    public void setParens(final int lp, final int rp) {
        this.lp = lp;
        this.rp = rp;
    }
    
    public int getIfPosition() {
        return this.ifPosition;
    }
    
    public void setIfPosition(final int ifPosition) {
        this.ifPosition = ifPosition;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append("catch (");
        sb.append(this.varName.toSource(0));
        if (this.catchCondition != null) {
            sb.append(" if ");
            sb.append(this.catchCondition.toSource(0));
        }
        sb.append(") ");
        sb.append(this.body.toSource(0));
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.varName.visit(v);
            if (this.catchCondition != null) {
                this.catchCondition.visit(v);
            }
            this.body.visit(v);
        }
    }
}
