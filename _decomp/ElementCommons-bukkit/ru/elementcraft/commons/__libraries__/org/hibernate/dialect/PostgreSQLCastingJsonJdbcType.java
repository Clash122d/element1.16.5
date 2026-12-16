// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JsonJdbcType;

public class PostgreSQLCastingJsonJdbcType extends JsonJdbcType
{
    public static final PostgreSQLCastingJsonJdbcType JSON_INSTANCE;
    public static final PostgreSQLCastingJsonJdbcType JSONB_INSTANCE;
    private final boolean jsonb;
    
    public PostgreSQLCastingJsonJdbcType(final boolean jsonb, final EmbeddableMappingType embeddableMappingType) {
        super(embeddableMappingType);
        this.jsonb = jsonb;
    }
    
    @Override
    public int getDdlTypeCode() {
        return 3001;
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new PostgreSQLCastingJsonJdbcType(this.jsonb, mappingType);
    }
    
    @Override
    public void appendWriteExpression(final String writeExpression, final SqlAppender appender, final Dialect dialect) {
        appender.append("cast(");
        appender.append(writeExpression);
        appender.append(" as ");
        if (this.jsonb) {
            appender.append("jsonb)");
        }
        else {
            appender.append("json)");
        }
    }
    
    static {
        JSON_INSTANCE = new PostgreSQLCastingJsonJdbcType(false, null);
        JSONB_INSTANCE = new PostgreSQLCastingJsonJdbcType(true, null);
    }
}
