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
import org.postgresql.util.PGobject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.UnknownBasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;

public class PostgreSQLStructPGObjectJdbcType extends AbstractPostgreSQLStructJdbcType
{
    private final ValueExtractor<Object[]> objectArrayExtractor;
    
    public PostgreSQLStructPGObjectJdbcType() {
        this(null, null, null);
    }
    
    private PostgreSQLStructPGObjectJdbcType(final EmbeddableMappingType embeddableMappingType, final String typeName, final int[] orderMapping) {
        super(embeddableMappingType, typeName, orderMapping);
        this.objectArrayExtractor = super.getExtractor(new UnknownBasicJavaType<Object[]>(Object[].class));
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new PostgreSQLStructPGObjectJdbcType(mappingType, sqlType, creationContext.getBootModel().getDatabase().getDefaultNamespace().locateUserDefinedType(Identifier.toIdentifier(sqlType)).getOrderMapping());
    }
    
    @Override
    protected String getRawStructFromJdbcValue(final Object rawJdbcValue) {
        if (rawJdbcValue instanceof PGobject) {
            return ((PGobject)rawJdbcValue).getValue();
        }
        return (String)rawJdbcValue;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                final String stringValue = ((AbstractPostgreSQLStructJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                final PGobject holder = new PGobject();
                holder.setType(PostgreSQLStructPGObjectJdbcType.this.getStructTypeName());
                holder.setValue(stringValue);
                st.setObject(index, holder);
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final String stringValue = ((AbstractPostgreSQLStructJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                final PGobject holder = new PGobject();
                holder.setType(PostgreSQLStructPGObjectJdbcType.this.getStructTypeName());
                holder.setValue(stringValue);
                st.setObject(name, holder);
            }
            
            @Override
            public Object getBindValue(final X value, final WrapperOptions options) throws SQLException {
                return ((PostgreSQLStructPGObjectJdbcType)this.getJdbcType()).getBindValue(value, options);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        if (javaType.getJavaTypeClass() == Object[].class) {
            return (ValueExtractor<X>)this.objectArrayExtractor;
        }
        return super.getExtractor(javaType);
    }
}
