// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

public class TransactionalException extends RuntimeException
{
    private static final long serialVersionUID = -8196645329560986417L;
    
    public TransactionalException(final String s, final Throwable throwable) {
        super(s, throwable);
    }
}
