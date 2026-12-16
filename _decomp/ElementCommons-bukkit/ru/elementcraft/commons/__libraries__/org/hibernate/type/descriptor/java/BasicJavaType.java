// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AdjustableJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeJavaClassMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;

public interface BasicJavaType<T> extends JavaType<T>
{
    default JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        final int jdbcTypeCode = JdbcTypeJavaClassMappings.INSTANCE.determineJdbcTypeCodeForJavaClass(this.getJavaTypeClass());
        final JdbcType descriptor = indicators.getJdbcType(indicators.resolveJdbcTypeCode(jdbcTypeCode));
        return (descriptor instanceof AdjustableJdbcType) ? ((AdjustableJdbcType)descriptor).resolveIndicatedType(indicators, this) : descriptor;
    }
    
    default T fromString(final CharSequence string) {
        throw new UnsupportedOperationException();
    }
}
