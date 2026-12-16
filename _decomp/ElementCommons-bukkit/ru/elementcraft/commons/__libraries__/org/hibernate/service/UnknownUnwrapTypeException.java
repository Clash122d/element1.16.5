// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class UnknownUnwrapTypeException extends HibernateException
{
    public UnknownUnwrapTypeException(final Class unwrapType) {
        super("Cannot unwrap to requested type [" + unwrapType.getName());
    }
    
    public UnknownUnwrapTypeException(final Class unwrapType, final Throwable root) {
        this(unwrapType);
        super.initCause(root);
    }
}
