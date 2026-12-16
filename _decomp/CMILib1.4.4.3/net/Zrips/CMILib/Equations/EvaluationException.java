// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Equations;

public class EvaluationException extends RuntimeException
{
    private static final long serialVersionUID = -1297776708634902362L;
    
    public EvaluationException() {
    }
    
    public EvaluationException(final String message) {
        super(message);
    }
    
    public EvaluationException(final Throwable cause) {
        super(cause);
    }
    
    public EvaluationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
