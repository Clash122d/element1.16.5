// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class PropertyAccessSerializationException extends HibernateException
{
    public PropertyAccessSerializationException(final String message) {
        super(message);
    }
    
    public PropertyAccessSerializationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
