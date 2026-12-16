// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public class PostgreSQLJsonPGObjectJsonbType extends AbstractPostgreSQLJsonPGObjectType
{
    public PostgreSQLJsonPGObjectJsonbType() {
        this(null, true);
    }
    
    protected PostgreSQLJsonPGObjectJsonbType(final EmbeddableMappingType embeddableMappingType, final boolean jsonb) {
        super(embeddableMappingType, jsonb);
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new PostgreSQLJsonPGObjectJsonbType(mappingType, true);
    }
}
