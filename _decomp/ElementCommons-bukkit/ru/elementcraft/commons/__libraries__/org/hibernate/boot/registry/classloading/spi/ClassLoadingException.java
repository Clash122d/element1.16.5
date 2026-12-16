// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class ClassLoadingException extends HibernateException
{
    public ClassLoadingException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public ClassLoadingException(final String message) {
        super(message);
    }
}
