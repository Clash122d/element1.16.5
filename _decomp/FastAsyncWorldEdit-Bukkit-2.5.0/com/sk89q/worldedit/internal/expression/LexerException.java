// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

public class LexerException extends ExpressionException
{
    public LexerException(final int position) {
        super(position, getPrefix(position));
    }
    
    public LexerException(final int position, final String message, final Throwable cause) {
        super(position, getPrefix(position) + ": " + message, cause);
    }
    
    public LexerException(final int position, final String message) {
        super(position, getPrefix(position) + ": " + message);
    }
    
    public LexerException(final int position, final Throwable cause) {
        super(position, getPrefix(position), cause);
    }
    
    private static String getPrefix(final int position) {
        return (position < 0) ? "Lexer error" : ("Lexer error at " + (position + 1));
    }
}
