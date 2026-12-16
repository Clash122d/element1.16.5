// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

@Deprecated(forRemoval = true, since = "6.5")
public class H2FormatJsonJdbcType extends JsonJdbcType
{
    public static final H2FormatJsonJdbcType INSTANCE;
    
    protected H2FormatJsonJdbcType(final EmbeddableMappingType embeddableMappingType) {
        super(embeddableMappingType);
    }
    
    @Override
    public String toString() {
        return "FormatJsonJdbcType";
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new H2FormatJsonJdbcType(mappingType);
    }
    
    @Override
    public void appendWriteExpression(final String writeExpression, final SqlAppender appender, final Dialect dialect) {
        appender.append(writeExpression);
        appender.append(" format json");
    }
    
    static {
        INSTANCE = new H2FormatJsonJdbcType(null);
    }
}
