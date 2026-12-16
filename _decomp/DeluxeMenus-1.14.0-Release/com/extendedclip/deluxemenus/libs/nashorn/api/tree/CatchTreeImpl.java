// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CatchNode;

final class CatchTreeImpl extends TreeImpl implements CatchTree
{
    private final ExpressionTree param;
    private final BlockTree block;
    private final ExpressionTree condition;
    
    CatchTreeImpl(final CatchNode node, final ExpressionTree param, final BlockTree block, final ExpressionTree condition) {
        super(node);
        this.param = param;
        this.block = block;
        this.condition = condition;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.CATCH;
    }
    
    @Override
    public ExpressionTree getParameter() {
        return this.param;
    }
    
    @Override
    public BlockTree getBlock() {
        return this.block;
    }
    
    @Override
    public ExpressionTree getCondition() {
        return this.condition;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitCatch(this, data);
    }
}
