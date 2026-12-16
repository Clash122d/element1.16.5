// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class PropertyAccessBuildingException extends HibernateException
{
    public PropertyAccessBuildingException(final String message) {
        super(message);
    }
    
    public PropertyAccessBuildingException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
