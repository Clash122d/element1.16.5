// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class JtaPlatformInaccessibleException extends HibernateException
{
    public JtaPlatformInaccessibleException(final String message) {
        super(message);
    }
    
    public JtaPlatformInaccessibleException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
