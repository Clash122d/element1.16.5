// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class PropertyGet extends InfixExpression
{
    public PropertyGet() {
        this.type = 33;
    }
    
    public PropertyGet(final int pos) {
        super(pos);
        this.type = 33;
    }
    
    public PropertyGet(final int pos, final int len) {
        super(pos, len);
        this.type = 33;
    }
    
    public PropertyGet(final int pos, final int len, final AstNode target, final Name property) {
        super(pos, len, target, property);
        this.type = 33;
    }
    
    public PropertyGet(final AstNode target, final Name property) {
        super(target, property);
        this.type = 33;
    }
    
    public PropertyGet(final AstNode target, final Name property, final int dotPosition) {
        super(33, target, property, dotPosition);
        this.type = 33;
    }
    
    public AstNode getTarget() {
        return this.getLeft();
    }
    
    public void setTarget(final AstNode target) {
        this.setLeft(target);
    }
    
    public Name getProperty() {
        return (Name)this.getRight();
    }
    
    public void setProperty(final Name property) {
        this.setRight(property);
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.getLeft().toSource(0));
        sb.append(".");
        sb.append(this.getRight().toSource(0));
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.getTarget().visit(v);
            this.getProperty().visit(v);
        }
    }
}
