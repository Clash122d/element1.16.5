// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Block;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BlockStatement;
import java.util.List;

final class BlockTreeImpl extends StatementTreeImpl implements BlockTree
{
    private final List<? extends StatementTree> statements;
    
    BlockTreeImpl(final BlockStatement node, final List<? extends StatementTree> statements) {
        super(node);
        this.statements = statements;
    }
    
    BlockTreeImpl(final Block node, final List<? extends StatementTree> statements) {
        super(node);
        this.statements = statements;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.BLOCK;
    }
    
    @Override
    public List<? extends StatementTree> getStatements() {
        return this.statements;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitBlock(this, data);
    }
}
