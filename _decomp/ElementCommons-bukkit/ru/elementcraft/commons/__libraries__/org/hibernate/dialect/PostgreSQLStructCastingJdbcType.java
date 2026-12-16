// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public class PostgreSQLStructCastingJdbcType extends AbstractPostgreSQLStructJdbcType
{
    public static final PostgreSQLStructCastingJdbcType INSTANCE;
    
    public PostgreSQLStructCastingJdbcType() {
        this(null, null, null);
    }
    
    private PostgreSQLStructCastingJdbcType(final EmbeddableMappingType embeddableMappingType, final String typeName, final int[] orderMapping) {
        super(embeddableMappingType, typeName, orderMapping);
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new PostgreSQLStructCastingJdbcType(mappingType, sqlType, creationContext.getBootModel().getDatabase().getDefaultNamespace().locateUserDefinedType(Identifier.toIdentifier(sqlType)).getOrderMapping());
    }
    
    @Override
    public void appendWriteExpression(final String writeExpression, final SqlAppender appender, final Dialect dialect) {
        appender.append("cast(");
        appender.append(writeExpression);
        appender.append(" as ");
        appender.append(this.getStructTypeName());
        appender.append(')');
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                final String stringValue = ((PostgreSQLStructCastingJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                st.setString(index, stringValue);
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final String stringValue = ((PostgreSQLStructCastingJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                st.setString(name, stringValue);
            }
            
            @Override
            public Object getBindValue(final X value, final WrapperOptions options) throws SQLException {
                return ((PostgreSQLStructCastingJdbcType)this.getJdbcType()).getBindValue(value, options);
            }
        };
    }
    
    static {
        INSTANCE = new PostgreSQLStructCastingJdbcType();
    }
}
