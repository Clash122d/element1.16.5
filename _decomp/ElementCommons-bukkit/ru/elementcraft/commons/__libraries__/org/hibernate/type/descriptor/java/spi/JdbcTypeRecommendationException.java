// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class JdbcTypeRecommendationException extends HibernateException
{
    public JdbcTypeRecommendationException(final String message) {
        super(message);
    }
    
    public JdbcTypeRecommendationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
