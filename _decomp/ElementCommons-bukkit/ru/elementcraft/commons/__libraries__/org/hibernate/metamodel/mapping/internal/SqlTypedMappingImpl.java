// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;

public class SqlTypedMappingImpl implements SqlTypedMapping
{
    private final String columnDefinition;
    private final Long length;
    private final Integer precision;
    private final Integer scale;
    private final Integer temporalPrecision;
    private final JdbcMapping jdbcMapping;
    
    public SqlTypedMappingImpl(final String columnDefinition, final Long length, final Integer precision, final Integer scale, final Integer temporalPrecision, final JdbcMapping jdbcMapping) {
        this.columnDefinition = ((columnDefinition == null) ? null : columnDefinition.intern());
        this.length = length;
        this.precision = precision;
        this.scale = scale;
        this.temporalPrecision = temporalPrecision;
        this.jdbcMapping = jdbcMapping;
    }
    
    @Override
    public String getColumnDefinition() {
        return this.columnDefinition;
    }
    
    @Override
    public Long getLength() {
        return this.length;
    }
    
    @Override
    public Integer getPrecision() {
        return this.precision;
    }
    
    @Override
    public Integer getTemporalPrecision() {
        return this.temporalPrecision;
    }
    
    @Override
    public Integer getScale() {
        return this.scale;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
}
