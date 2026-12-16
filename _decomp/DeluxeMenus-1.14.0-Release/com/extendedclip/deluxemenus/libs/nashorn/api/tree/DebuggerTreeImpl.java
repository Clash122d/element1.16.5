// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.DebuggerNode;

final class DebuggerTreeImpl extends StatementTreeImpl implements DebuggerTree
{
    DebuggerTreeImpl(final DebuggerNode node) {
        super(node);
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.DEBUGGER;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitDebugger(this, data);
    }
}
