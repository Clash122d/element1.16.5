// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class IntegrationException extends HibernateException
{
    public IntegrationException(final String message) {
        super(message);
    }
    
    public IntegrationException(final String message, final Throwable root) {
        super(message, root);
    }
}
