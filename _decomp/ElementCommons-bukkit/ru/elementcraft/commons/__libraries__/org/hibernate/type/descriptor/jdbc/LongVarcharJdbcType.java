// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class LongVarcharJdbcType extends VarcharJdbcType
{
    public static final LongVarcharJdbcType INSTANCE;
    private final int jdbcTypeCode;
    
    public LongVarcharJdbcType() {
        this(-1);
    }
    
    public LongVarcharJdbcType(final int jdbcTypeCode) {
        this.jdbcTypeCode = jdbcTypeCode;
    }
    
    @Override
    public String toString() {
        return "LongVarcharTypeDescriptor";
    }
    
    @Override
    public int getJdbcTypeCode() {
        return this.jdbcTypeCode;
    }
    
    @Override
    public JdbcType resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<?> domainJtd) {
        assert domainJtd != null;
        final TypeConfiguration typeConfiguration = indicators.getTypeConfiguration();
        final JdbcTypeRegistry jdbcTypeRegistry = typeConfiguration.getJdbcTypeRegistry();
        int jdbcTypeCode;
        if (indicators.isLob()) {
            jdbcTypeCode = (indicators.isNationalized() ? 2011 : 2005);
        }
        else if (this.shouldUseMaterializedLob(indicators)) {
            jdbcTypeCode = (indicators.isNationalized() ? 3006 : 3005);
        }
        else {
            jdbcTypeCode = (indicators.isNationalized() ? -16 : -1);
        }
        return jdbcTypeRegistry.getDescriptor(indicators.resolveJdbcTypeCode(jdbcTypeCode));
    }
    
    static {
        INSTANCE = new LongVarcharJdbcType();
    }
}
