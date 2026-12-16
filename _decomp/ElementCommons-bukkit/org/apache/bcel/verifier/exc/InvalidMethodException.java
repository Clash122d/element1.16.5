// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.verifier.exc;

public class InvalidMethodException extends RuntimeException
{
    private InvalidMethodException() {
    }
    
    public InvalidMethodException(final String message) {
        super(message);
    }
}
