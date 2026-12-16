// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class ServiceDependencyException extends HibernateException
{
    public ServiceDependencyException(final String string, final Throwable root) {
        super(string, root);
    }
    
    public ServiceDependencyException(final String s) {
        super(s);
    }
}
