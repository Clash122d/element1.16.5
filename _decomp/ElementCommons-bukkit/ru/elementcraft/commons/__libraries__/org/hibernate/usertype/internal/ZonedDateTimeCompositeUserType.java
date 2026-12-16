// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcTypeCode;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.time.ZonedDateTime;

public class ZonedDateTimeCompositeUserType extends AbstractTimeZoneStorageCompositeUserType<ZonedDateTime>
{
    @Override
    public Object getPropertyValue(final ZonedDateTime component, final int property) throws HibernateException {
        switch (property) {
            case 0: {
                return component.toInstant();
            }
            case 1: {
                return component.getOffset();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public ZonedDateTime instantiate(final ValueAccess values, final SessionFactoryImplementor sessionFactory) {
        final Instant instant = values.getValue(0, Instant.class);
        final ZoneOffset zoneOffset = values.getValue(1, ZoneOffset.class);
        return (instant == null || zoneOffset == null) ? null : ZonedDateTime.ofInstant(instant, zoneOffset);
    }
    
    @Override
    public Class<?> embeddable() {
        return ZonedDateTimeEmbeddable.class;
    }
    
    @Override
    public Class<ZonedDateTime> returnedClass() {
        return ZonedDateTime.class;
    }
    
    public static class ZonedDateTimeEmbeddable
    {
        private Instant instant;
        @JdbcTypeCode(4)
        private ZoneOffset zoneOffset;
    }
}
