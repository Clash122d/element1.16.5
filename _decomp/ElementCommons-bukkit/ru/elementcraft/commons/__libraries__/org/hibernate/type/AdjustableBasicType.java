// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AdjustableJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;

public interface AdjustableBasicType<J> extends BasicType<J>
{
    default <X> BasicType<X> resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<X> domainJtd) {
        final JdbcType jdbcType = this.getJdbcType();
        if (jdbcType instanceof AdjustableJdbcType) {
            final JdbcType resolvedJdbcType = ((AdjustableJdbcType)jdbcType).resolveIndicatedType(indicators, domainJtd);
            if (resolvedJdbcType != jdbcType) {
                return indicators.getTypeConfiguration().getBasicTypeRegistry().resolve(domainJtd, resolvedJdbcType, this.getName());
            }
        }
        else {
            final int resolvedJdbcTypeCode = indicators.resolveJdbcTypeCode(jdbcType.getDefaultSqlTypeCode());
            if (resolvedJdbcTypeCode != jdbcType.getDefaultSqlTypeCode()) {
                return indicators.getTypeConfiguration().getBasicTypeRegistry().resolve(domainJtd, indicators.getJdbcType(resolvedJdbcTypeCode), this.getName());
            }
        }
        return (BasicType<X>)this;
    }
}
