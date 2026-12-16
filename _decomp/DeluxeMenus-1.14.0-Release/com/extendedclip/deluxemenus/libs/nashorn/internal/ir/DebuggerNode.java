// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.annotations.Immutable;

@Immutable
public final class DebuggerNode extends Statement
{
    private static final long serialVersionUID = 1L;
    
    public DebuggerNode(final int lineNumber, final long token, final int finish) {
        super(lineNumber, token, finish);
    }
    
    @Override
    public Node accept(final NodeVisitor<? extends LexicalContext> visitor) {
        if (visitor.enterDebuggerNode(this)) {
            return visitor.leaveDebuggerNode(this);
        }
        return this;
    }
    
    @Override
    public void toString(final StringBuilder sb, final boolean printType) {
        sb.append("debugger");
    }
}
