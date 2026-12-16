// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.exception.ExtException;

public class AnnotatedException extends Exception implements ExtException
{
    private Throwable _underlyingException;
    
    public AnnotatedException(final String message, final Throwable underlyingException) {
        super(message);
        this._underlyingException = underlyingException;
    }
    
    public AnnotatedException(final String s) {
        this(s, null);
    }
    
    Throwable getUnderlyingException() {
        return this._underlyingException;
    }
    
    @Override
    public Throwable getCause() {
        return this._underlyingException;
    }
}
