// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import org.postgresql.util.PGobject;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JsonJdbcType;

public abstract class AbstractPostgreSQLJsonPGObjectType extends JsonJdbcType
{
    private final boolean jsonb;
    
    protected AbstractPostgreSQLJsonPGObjectType(final EmbeddableMappingType embeddableMappingType, final boolean jsonb) {
        super(embeddableMappingType);
        this.jsonb = jsonb;
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 1111;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                final String stringValue = ((AbstractPostgreSQLJsonPGObjectType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                final PGobject holder = new PGobject();
                holder.setType(AbstractPostgreSQLJsonPGObjectType.this.jsonb ? "jsonb" : "json");
                holder.setValue(stringValue);
                st.setObject(index, holder);
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final String stringValue = ((AbstractPostgreSQLJsonPGObjectType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                final PGobject holder = new PGobject();
                holder.setType(AbstractPostgreSQLJsonPGObjectType.this.jsonb ? "jsonb" : "json");
                holder.setValue(stringValue);
                st.setObject(name, holder);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getObject(rs.getObject(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getObject(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getObject(name), options);
            }
            
            private X getObject(final Object object, final WrapperOptions options) throws SQLException {
                if (object == null) {
                    return null;
                }
                return (X)((AbstractPostgreSQLJsonPGObjectType)this.getJdbcType()).fromString(object.toString(), (JavaType<Object>)this.getJavaType(), options);
            }
        };
    }
}
