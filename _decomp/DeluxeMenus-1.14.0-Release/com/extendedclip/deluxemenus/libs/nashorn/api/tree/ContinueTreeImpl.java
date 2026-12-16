// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ContinueNode;

final class ContinueTreeImpl extends StatementTreeImpl implements ContinueTree
{
    private final String label;
    
    ContinueTreeImpl(final ContinueNode node) {
        super(node);
        this.label = node.getLabelName();
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.CONTINUE;
    }
    
    @Override
    public String getLabel() {
        return this.label;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitContinue(this, data);
    }
}
