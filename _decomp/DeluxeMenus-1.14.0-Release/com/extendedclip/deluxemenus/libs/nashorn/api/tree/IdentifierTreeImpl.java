// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IdentNode;

final class IdentifierTreeImpl extends ExpressionTreeImpl implements IdentifierTree
{
    private final String name;
    
    IdentifierTreeImpl(final IdentNode node) {
        super(node);
        this.name = node.getName();
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.IDENTIFIER;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public boolean isRestParameter() {
        return ((IdentNode)this.node).isRestParameter();
    }
    
    @Override
    public boolean isSuper() {
        final IdentNode ident = (IdentNode)this.node;
        return ident.isDirectSuper() || "super".equals(ident.getName());
    }
    
    @Override
    public boolean isThis() {
        return "this".equals(((IdentNode)this.node).getName());
    }
    
    @Override
    public boolean isStar() {
        return "*".equals(((IdentNode)this.node).getName());
    }
    
    @Override
    public boolean isDefault() {
        return "default".equals(((IdentNode)this.node).getName());
    }
    
    @Override
    public boolean isStarDefaultStar() {
        return "*default*".equals(((IdentNode)this.node).getName());
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitIdentifier(this, data);
    }
}
