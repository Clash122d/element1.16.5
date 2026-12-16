// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.PropertyNode;

final class PropertyTreeImpl extends TreeImpl implements PropertyTree
{
    private final ExpressionTree key;
    private final ExpressionTree value;
    private final FunctionExpressionTree getter;
    private final FunctionExpressionTree setter;
    private final boolean isStatic;
    private final boolean isComputed;
    
    PropertyTreeImpl(final PropertyNode node, final ExpressionTree key, final ExpressionTree value, final FunctionExpressionTree getter, final FunctionExpressionTree setter) {
        super(node);
        this.key = key;
        this.value = value;
        this.getter = getter;
        this.setter = setter;
        this.isStatic = node.isStatic();
        this.isComputed = node.isComputed();
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.PROPERTY;
    }
    
    @Override
    public ExpressionTree getKey() {
        return this.key;
    }
    
    @Override
    public ExpressionTree getValue() {
        return this.value;
    }
    
    @Override
    public FunctionExpressionTree getGetter() {
        return this.getter;
    }
    
    @Override
    public FunctionExpressionTree getSetter() {
        return this.setter;
    }
    
    @Override
    public boolean isStatic() {
        return this.isStatic;
    }
    
    @Override
    public boolean isComputed() {
        return this.isComputed;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitProperty(this, data);
    }
}
