// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.tree;

import com.sk89q.worldedit.antlr4.runtime.Token;

public interface TerminalNode extends ParseTree
{
    Token getSymbol();
}
