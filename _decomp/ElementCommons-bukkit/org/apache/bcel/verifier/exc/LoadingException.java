// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.verifier.exc;

public class LoadingException extends VerifierConstraintViolatedException
{
    private String detailMessage;
    
    public LoadingException() {
    }
    
    public LoadingException(final String message) {
        super(message);
        this.detailMessage = message;
    }
}
