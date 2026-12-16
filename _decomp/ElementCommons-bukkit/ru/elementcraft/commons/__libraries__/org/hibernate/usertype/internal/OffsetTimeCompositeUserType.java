// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TimeZoneStorageType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TimeZoneStorage;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.time.ZoneOffset;
import java.time.OffsetTime;

public class OffsetTimeCompositeUserType extends AbstractTimeZoneStorageCompositeUserType<OffsetTime>
{
    public static final String LOCAL_TIME_NAME = "utcTime";
    
    @Override
    public Object getPropertyValue(final OffsetTime component, final int property) throws HibernateException {
        switch (property) {
            case 0: {
                return component.withOffsetSameInstant(ZoneOffset.UTC);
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
    public OffsetTime instantiate(final ValueAccess values, final SessionFactoryImplementor sessionFactory) {
        final OffsetTime utcTime = values.getValue(0, OffsetTime.class);
        final ZoneOffset zoneOffset = values.getValue(1, ZoneOffset.class);
        return (utcTime == null || zoneOffset == null) ? null : utcTime.withOffsetSameInstant(zoneOffset);
    }
    
    @Override
    public Class<?> embeddable() {
        return OffsetTimeEmbeddable.class;
    }
    
    @Override
    public Class<OffsetTime> returnedClass() {
        return OffsetTime.class;
    }
    
    public static class OffsetTimeEmbeddable
    {
        @TimeZoneStorage(TimeZoneStorageType.NORMALIZE_UTC)
        private OffsetTime utcTime;
        @JdbcTypeCode(4)
        private ZoneOffset zoneOffset;
    }
}
