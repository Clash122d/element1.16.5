// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class LetNode extends Scope
{
    private VariableDeclaration variables;
    private AstNode body;
    private int lp;
    private int rp;
    
    public LetNode() {
        this.lp = -1;
        this.rp = -1;
        this.type = 159;
    }
    
    public LetNode(final int pos) {
        super(pos);
        this.lp = -1;
        this.rp = -1;
        this.type = 159;
    }
    
    public LetNode(final int pos, final int len) {
        super(pos, len);
        this.lp = -1;
        this.rp = -1;
        this.type = 159;
    }
    
    public VariableDeclaration getVariables() {
        return this.variables;
    }
    
    public void setVariables(final VariableDeclaration variables) {
        this.assertNotNull(variables);
        (this.variables = variables).setParent(this);
    }
    
    public AstNode getBody() {
        return this.body;
    }
    
    public void setBody(final AstNode body) {
        this.body = body;
        if (body != null) {
            body.setParent(this);
        }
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
    
    @Override
    public String toSource(final int depth) {
        final String pad = this.makeIndent(depth);
        final StringBuilder sb = new StringBuilder();
        sb.append(pad);
        sb.append("let (");
        this.printList(this.variables.getVariables(), sb);
        sb.append(") ");
        if (this.body != null) {
            sb.append(this.body.toSource(depth));
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.variables.visit(v);
            if (this.body != null) {
                this.body.visit(v);
            }
        }
    }
}
