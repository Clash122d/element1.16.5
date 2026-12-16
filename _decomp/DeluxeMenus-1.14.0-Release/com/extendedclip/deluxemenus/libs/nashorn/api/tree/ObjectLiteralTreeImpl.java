// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ObjectNode;
import java.util.List;

final class ObjectLiteralTreeImpl extends ExpressionTreeImpl implements ObjectLiteralTree
{
    private final List<? extends PropertyTree> props;
    
    ObjectLiteralTreeImpl(final ObjectNode node, final List<? extends PropertyTree> props) {
        super(node);
        this.props = props;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.OBJECT_LITERAL;
    }
    
    @Override
    public List<? extends PropertyTree> getProperties() {
        return this.props;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitObjectLiteral(this, data);
    }
}
