// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.VarNode;

final class VariableTreeImpl extends StatementTreeImpl implements VariableTree
{
    private final IdentifierTree ident;
    private final ExpressionTree init;
    
    VariableTreeImpl(final VarNode node, final IdentifierTree ident, final ExpressionTree init) {
        super(node);
        this.ident = ident;
        this.init = init;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.VARIABLE;
    }
    
    @Override
    public ExpressionTree getBinding() {
        return this.ident;
    }
    
    @Override
    public ExpressionTree getInitializer() {
        return this.init;
    }
    
    @Override
    public boolean isConst() {
        return ((VarNode)this.node).isConst();
    }
    
    @Override
    public boolean isLet() {
        return ((VarNode)this.node).isLet();
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitVariable(this, data);
    }
}
