// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator;

public class OperatorException extends Exception
{
    private Throwable cause;
    
    public OperatorException(final String message, final Throwable cause) {
        super(message);
        this.cause = cause;
    }
    
    public OperatorException(final String message) {
        super(message);
    }
    
    @Override
    public Throwable getCause() {
        return this.cause;
    }
}
