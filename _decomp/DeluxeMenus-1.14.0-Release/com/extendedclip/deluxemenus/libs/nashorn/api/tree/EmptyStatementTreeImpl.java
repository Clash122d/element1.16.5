// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.EmptyNode;

final class EmptyStatementTreeImpl extends StatementTreeImpl implements EmptyStatementTree
{
    EmptyStatementTreeImpl(final EmptyNode node) {
        super(node);
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.EMPTY_STATEMENT;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitEmptyStatement(this, data);
    }
}
