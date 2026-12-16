// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class TransactionException extends HibernateException
{
    public TransactionException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public TransactionException(final String message) {
        super(message);
    }
}
