// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class XmlElemRef extends XmlRef
{
    private AstNode indexExpr;
    private int lb;
    private int rb;
    
    public XmlElemRef() {
        this.lb = -1;
        this.rb = -1;
        this.type = 78;
    }
    
    public XmlElemRef(final int pos) {
        super(pos);
        this.lb = -1;
        this.rb = -1;
        this.type = 78;
    }
    
    public XmlElemRef(final int pos, final int len) {
        super(pos, len);
        this.lb = -1;
        this.rb = -1;
        this.type = 78;
    }
    
    public AstNode getExpression() {
        return this.indexExpr;
    }
    
    public void setExpression(final AstNode expr) {
        this.assertNotNull(expr);
        (this.indexExpr = expr).setParent(this);
    }
    
    public int getLb() {
        return this.lb;
    }
    
    public void setLb(final int lb) {
        this.lb = lb;
    }
    
    public int getRb() {
        return this.rb;
    }
    
    public void setRb(final int rb) {
        this.rb = rb;
    }
    
    public void setBrackets(final int lb, final int rb) {
        this.lb = lb;
        this.rb = rb;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        if (this.isAttributeAccess()) {
            sb.append("@");
        }
        if (this.namespace != null) {
            sb.append(this.namespace.toSource(0));
            sb.append("::");
        }
        sb.append("[");
        sb.append(this.indexExpr.toSource(0));
        sb.append("]");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            if (this.namespace != null) {
                this.namespace.visit(v);
            }
            this.indexExpr.visit(v);
        }
    }
}
