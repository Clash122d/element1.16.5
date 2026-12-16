// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

public class EvaluationException extends ExpressionException
{
    public EvaluationException(final int position) {
        super(position, getPrefix(position));
    }
    
    public EvaluationException(final int position, final String message, final Throwable cause) {
        super(position, getPrefix(position) + ": " + message, cause);
    }
    
    public EvaluationException(final int position, final String message) {
        super(position, getPrefix(position) + ": " + message);
    }
    
    public EvaluationException(final int position, final Throwable cause) {
        super(position, getPrefix(position), cause);
    }
    
    private static String getPrefix(final int position) {
        return (position < 0) ? "Evaluation error" : ("Evaluation error at " + (position + 1));
    }
}
