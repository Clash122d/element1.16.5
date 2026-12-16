// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LexicalContext;

public abstract class SimpleNodeVisitor extends NodeVisitor<LexicalContext>
{
    public SimpleNodeVisitor() {
        super(new LexicalContext());
    }
}
