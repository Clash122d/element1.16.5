// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

public class ExpressionException extends RuntimeException
{
    private final int position;
    
    public ExpressionException(final int position) {
        this.position = position;
    }
    
    public ExpressionException(final int position, final String message, final Throwable cause) {
        super(message, cause);
        this.position = position;
    }
    
    public ExpressionException(final int position, final String message) {
        super(message);
        this.position = position;
    }
    
    public ExpressionException(final int position, final Throwable cause) {
        super(cause);
        this.position = position;
    }
    
    public int getPosition() {
        return this.position;
    }
}
