// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.OracleJsonBlobJdbcType;

public class OracleJsonJdbcType extends OracleJsonBlobJdbcType
{
    public static final OracleJsonJdbcType INSTANCE;
    
    private OracleJsonJdbcType(final EmbeddableMappingType embeddableMappingType) {
        super(embeddableMappingType);
    }
    
    @Override
    public String toString() {
        return "OracleJsonJdbcType";
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new OracleJsonJdbcType(mappingType);
    }
    
    @Override
    public String getCheckCondition(final String columnName, final JavaType<?> javaType, final BasicValueConverter<?, ?> converter, final Dialect dialect) {
        return null;
    }
    
    static {
        INSTANCE = new OracleJsonJdbcType(null);
    }
}
