// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BreakNode;

final class BreakTreeImpl extends StatementTreeImpl implements BreakTree
{
    private final String label;
    
    BreakTreeImpl(final BreakNode node) {
        super(node);
        this.label = node.getLabelName();
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.BREAK;
    }
    
    @Override
    public String getLabel() {
        return this.label;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitBreak(this, data);
    }
}
