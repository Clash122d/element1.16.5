// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class SessionException extends HibernateException
{
    public SessionException(final String message) {
        super(message);
    }
    
    public SessionException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
