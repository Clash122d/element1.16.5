// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface TemporalJavaType<T> extends BasicJavaType<T>
{
    default int resolveJdbcTypeCode(final TemporalType requestedTemporalPrecision) {
        switch (requestedTemporalPrecision) {
            case DATE: {
                return 91;
            }
            case TIME: {
                return 92;
            }
            case TIMESTAMP: {
                return 93;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported precision: " + requestedTemporalPrecision);
            }
        }
    }
    
    default Class<?> resolveJavaTypeClass(final TemporalType requestedTemporalPrecision) {
        switch (requestedTemporalPrecision) {
            case DATE: {
                return Date.class;
            }
            case TIME: {
                return Time.class;
            }
            case TIMESTAMP: {
                return Timestamp.class;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported precision: " + requestedTemporalPrecision);
            }
        }
    }
    
    TemporalType getPrecision();
    
     <X> TemporalJavaType<X> resolveTypeForPrecision(final TemporalType p0, final TypeConfiguration p1);
    
    default boolean isTemporalType() {
        return true;
    }
}
