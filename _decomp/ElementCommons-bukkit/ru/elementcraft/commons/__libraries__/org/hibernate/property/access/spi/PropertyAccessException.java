// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class PropertyAccessException extends HibernateException
{
    public PropertyAccessException(final String message) {
        super(message);
    }
    
    public PropertyAccessException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
