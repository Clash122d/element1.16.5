// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ErrorNode;

final class ErroneousTreeImpl extends ExpressionTreeImpl implements ErroneousTree
{
    ErroneousTreeImpl(final ErrorNode errorNode) {
        super(errorNode);
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.ERROR;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitErroneous(this, data);
    }
}
