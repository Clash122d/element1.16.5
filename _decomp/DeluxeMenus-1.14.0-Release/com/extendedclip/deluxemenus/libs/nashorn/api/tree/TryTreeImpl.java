// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TryNode;
import java.util.List;

final class TryTreeImpl extends StatementTreeImpl implements TryTree
{
    private final BlockTree block;
    private final List<? extends CatchTree> catches;
    private final BlockTree finallyBlock;
    
    TryTreeImpl(final TryNode node, final BlockTree block, final List<? extends CatchTree> catches, final BlockTree finallyBlock) {
        super(node);
        this.block = block;
        this.catches = catches;
        this.finallyBlock = finallyBlock;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.TRY;
    }
    
    @Override
    public BlockTree getBlock() {
        return this.block;
    }
    
    @Override
    public List<? extends CatchTree> getCatches() {
        return this.catches;
    }
    
    @Override
    public BlockTree getFinallyBlock() {
        return this.finallyBlock;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitTry(this, data);
    }
}
