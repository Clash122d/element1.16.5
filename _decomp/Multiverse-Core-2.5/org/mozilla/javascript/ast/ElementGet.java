// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ElementGet extends AstNode
{
    private AstNode target;
    private AstNode element;
    private int lb;
    private int rb;
    
    public ElementGet() {
        this.lb = -1;
        this.rb = -1;
        this.type = 36;
    }
    
    public ElementGet(final int pos) {
        super(pos);
        this.lb = -1;
        this.rb = -1;
        this.type = 36;
    }
    
    public ElementGet(final int pos, final int len) {
        super(pos, len);
        this.lb = -1;
        this.rb = -1;
        this.type = 36;
    }
    
    public ElementGet(final AstNode target, final AstNode element) {
        this.lb = -1;
        this.rb = -1;
        this.type = 36;
        this.setTarget(target);
        this.setElement(element);
    }
    
    public AstNode getTarget() {
        return this.target;
    }
    
    public void setTarget(final AstNode target) {
        this.assertNotNull(target);
        (this.target = target).setParent(this);
    }
    
    public AstNode getElement() {
        return this.element;
    }
    
    public void setElement(final AstNode element) {
        this.assertNotNull(element);
        (this.element = element).setParent(this);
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
    
    public void setParens(final int lb, final int rb) {
        this.lb = lb;
        this.rb = rb;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.target.toSource(0));
        sb.append("[");
        sb.append(this.element.toSource(0));
        sb.append("]");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.target.visit(v);
            this.element.visit(v);
        }
    }
}
