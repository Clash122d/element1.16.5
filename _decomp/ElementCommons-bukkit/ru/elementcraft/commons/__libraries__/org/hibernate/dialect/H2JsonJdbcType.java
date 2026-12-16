// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JsonJdbcType;

public class H2JsonJdbcType extends JsonJdbcType
{
    public static final H2JsonJdbcType INSTANCE;
    
    protected H2JsonJdbcType(final EmbeddableMappingType embeddableMappingType) {
        super(embeddableMappingType);
    }
    
    @Override
    public String toString() {
        return "FormatJsonJdbcType";
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new H2JsonJdbcType(mappingType);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                final String json = ((H2JsonJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                st.setBytes(index, json.getBytes(StandardCharsets.UTF_8));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final String json = ((H2JsonJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                st.setBytes(name, json.getBytes(StandardCharsets.UTF_8));
            }
        };
    }
    
    static {
        INSTANCE = new H2JsonJdbcType(null);
    }
}
