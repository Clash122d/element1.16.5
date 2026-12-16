// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

public class ParserException extends ExpressionException
{
    public ParserException(final int position) {
        super(position, getPrefix(position));
    }
    
    public ParserException(final int position, final String message, final Throwable cause) {
        super(position, getPrefix(position) + ": " + message, cause);
    }
    
    public ParserException(final int position, final String message) {
        super(position, getPrefix(position) + ": " + message);
    }
    
    public ParserException(final int position, final Throwable cause) {
        super(position, getPrefix(position), cause);
    }
    
    private static String getPrefix(final int position) {
        return (position < 0) ? "Parser error" : ("Parser error at " + (position + 1));
    }
}
