// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkix.jcajce;

class AnnotatedException extends Exception
{
    private Throwable _underlyingException;
    
    public AnnotatedException(final String message, final Throwable underlyingException) {
        super(message);
        this._underlyingException = underlyingException;
    }
    
    public AnnotatedException(final String s) {
        this(s, null);
    }
    
    @Override
    public Throwable getCause() {
        return this._underlyingException;
    }
}
