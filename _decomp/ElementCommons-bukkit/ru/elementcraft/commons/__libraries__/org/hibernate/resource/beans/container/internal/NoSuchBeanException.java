// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class NoSuchBeanException extends HibernateException
{
    public NoSuchBeanException(final Throwable cause) {
        super(cause);
    }
    
    public NoSuchBeanException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
