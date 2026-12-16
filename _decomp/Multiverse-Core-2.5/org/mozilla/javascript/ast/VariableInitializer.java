// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class VariableInitializer extends AstNode
{
    private AstNode target;
    private AstNode initializer;
    
    public void setNodeType(final int nodeType) {
        if (nodeType != 123 && nodeType != 155 && nodeType != 154) {
            throw new IllegalArgumentException("invalid node type");
        }
        this.setType(nodeType);
    }
    
    public VariableInitializer() {
        this.type = 123;
    }
    
    public VariableInitializer(final int pos) {
        super(pos);
        this.type = 123;
    }
    
    public VariableInitializer(final int pos, final int len) {
        super(pos, len);
        this.type = 123;
    }
    
    public boolean isDestructuring() {
        return !(this.target instanceof Name);
    }
    
    public AstNode getTarget() {
        return this.target;
    }
    
    public void setTarget(final AstNode target) {
        if (target == null) {
            throw new IllegalArgumentException("invalid target arg");
        }
        (this.target = target).setParent(this);
    }
    
    public AstNode getInitializer() {
        return this.initializer;
    }
    
    public void setInitializer(final AstNode initializer) {
        this.initializer = initializer;
        if (initializer != null) {
            initializer.setParent(this);
        }
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.target.toSource(0));
        if (this.initializer != null) {
            sb.append(" = ");
            sb.append(this.initializer.toSource(0));
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.target.visit(v);
            if (this.initializer != null) {
                this.initializer.visit(v);
            }
        }
    }
}
