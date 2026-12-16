// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class ConversionException extends HibernateException
{
    public ConversionException(final String message) {
        super(message);
    }
    
    public ConversionException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
