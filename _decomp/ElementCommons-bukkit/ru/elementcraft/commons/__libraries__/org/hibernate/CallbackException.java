// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class CallbackException extends HibernateException
{
    public CallbackException(final Exception cause) {
        this("An exception occurred in a callback", cause);
    }
    
    public CallbackException(final String message) {
        super(message);
    }
    
    public CallbackException(final String message, final Exception cause) {
        super(message, cause);
    }
}
