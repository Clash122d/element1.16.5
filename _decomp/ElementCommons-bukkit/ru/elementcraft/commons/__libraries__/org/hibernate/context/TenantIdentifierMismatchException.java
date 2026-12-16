// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.context;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class TenantIdentifierMismatchException extends HibernateException
{
    public TenantIdentifierMismatchException(final String message) {
        super(message);
    }
    
    public TenantIdentifierMismatchException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
