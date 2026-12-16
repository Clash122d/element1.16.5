// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JsonJdbcType;

public class MySQLCastingJsonJdbcType extends JsonJdbcType
{
    public static final JsonJdbcType INSTANCE;
    
    public MySQLCastingJsonJdbcType(final EmbeddableMappingType embeddableMappingType) {
        super(embeddableMappingType);
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new MySQLCastingJsonJdbcType(mappingType);
    }
    
    @Override
    public void appendWriteExpression(final String writeExpression, final SqlAppender appender, final Dialect dialect) {
        appender.append("cast(");
        appender.append(writeExpression);
        appender.append(" as json)");
    }
    
    static {
        INSTANCE = new MySQLCastingJsonJdbcType(null);
    }
}
