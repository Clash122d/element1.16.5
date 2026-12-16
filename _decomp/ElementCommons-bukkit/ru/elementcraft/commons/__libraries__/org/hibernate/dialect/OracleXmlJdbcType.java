// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.XmlJdbcType;

public class OracleXmlJdbcType extends XmlJdbcType
{
    public static final OracleXmlJdbcType INSTANCE;
    
    private OracleXmlJdbcType(final EmbeddableMappingType embeddableMappingType) {
        super(embeddableMappingType);
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new OracleXmlJdbcType(mappingType);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new XmlValueBinder<X>(javaType, this) {
            @Override
            protected void doBindNull(final PreparedStatement st, final int index, final WrapperOptions options) throws SQLException {
                st.setNull(index, 12);
            }
            
            @Override
            protected void doBindNull(final CallableStatement st, final String name, final WrapperOptions options) throws SQLException {
                st.setNull(name, 12);
            }
        };
    }
    
    static {
        INSTANCE = new OracleXmlJdbcType(null);
    }
}
