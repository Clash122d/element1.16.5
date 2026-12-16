// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.tree;

import com.sk89q.worldedit.antlr4.runtime.Token;

public class ErrorNodeImpl extends TerminalNodeImpl implements ErrorNode
{
    public ErrorNodeImpl(final Token token) {
        super(token);
    }
    
    @Override
    public <T> T accept(final ParseTreeVisitor<? extends T> visitor) {
        return (T)visitor.visitErrorNode(this);
    }
}
