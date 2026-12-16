// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class UnsupportedLockAttemptException extends HibernateException
{
    public UnsupportedLockAttemptException(final String message) {
        super(message);
    }
    
    public UnsupportedLockAttemptException(final Throwable cause) {
        super(cause);
    }
    
    public UnsupportedLockAttemptException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
