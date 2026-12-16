// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.verifier.exc;

public abstract class VerificationException extends VerifierConstraintViolatedException
{
    VerificationException() {
    }
    
    VerificationException(final String message) {
        super(message);
    }
}
