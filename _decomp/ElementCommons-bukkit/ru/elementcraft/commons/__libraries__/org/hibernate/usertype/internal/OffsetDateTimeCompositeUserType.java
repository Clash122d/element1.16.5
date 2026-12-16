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
import java.time.OffsetDateTime;

public class OffsetDateTimeCompositeUserType extends AbstractTimeZoneStorageCompositeUserType<OffsetDateTime>
{
    @Override
    public Object getPropertyValue(final OffsetDateTime component, final int property) throws HibernateException {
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
    public OffsetDateTime instantiate(final ValueAccess values, final SessionFactoryImplementor sessionFactory) {
        final Instant instant = values.getValue(0, Instant.class);
        final ZoneOffset zoneOffset = values.getValue(1, ZoneOffset.class);
        return (instant == null || zoneOffset == null) ? null : OffsetDateTime.ofInstant(instant, zoneOffset);
    }
    
    @Override
    public Class<?> embeddable() {
        return OffsetDateTimeEmbeddable.class;
    }
    
    @Override
    public Class<OffsetDateTime> returnedClass() {
        return OffsetDateTime.class;
    }
    
    public static class OffsetDateTimeEmbeddable
    {
        private Instant instant;
        @JdbcTypeCode(4)
        private ZoneOffset zoneOffset;
    }
}
