// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Lexer;

public interface LexerAction
{
    LexerActionType getActionType();
    
    boolean isPositionDependent();
    
    void execute(final Lexer p0);
}
