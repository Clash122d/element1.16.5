// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class CoercionException extends HibernateException
{
    public CoercionException(final String message) {
        super(message);
    }
    
    public CoercionException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
