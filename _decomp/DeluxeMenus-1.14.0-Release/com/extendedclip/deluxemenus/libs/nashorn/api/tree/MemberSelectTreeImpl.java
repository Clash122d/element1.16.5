// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.AccessNode;

final class MemberSelectTreeImpl extends ExpressionTreeImpl implements MemberSelectTree
{
    private final String ident;
    private final ExpressionTree expr;
    
    MemberSelectTreeImpl(final AccessNode node, final ExpressionTree expr) {
        super(node);
        this.ident = node.getProperty();
        this.expr = expr;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.MEMBER_SELECT;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public String getIdentifier() {
        return this.ident;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitMemberSelect(this, data);
    }
}
