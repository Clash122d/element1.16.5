// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class ServiceException extends HibernateException
{
    public ServiceException(final String message, final Throwable root) {
        super(message, root);
    }
    
    public ServiceException(final String message) {
        super(message);
    }
}
