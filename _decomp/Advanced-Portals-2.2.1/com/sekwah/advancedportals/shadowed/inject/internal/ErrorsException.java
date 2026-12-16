// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

public class ErrorsException extends Exception
{
    private final Errors errors;
    
    public ErrorsException(final Errors errors) {
        this.errors = errors;
    }
    
    public Errors getErrors() {
        return this.errors;
    }
}
