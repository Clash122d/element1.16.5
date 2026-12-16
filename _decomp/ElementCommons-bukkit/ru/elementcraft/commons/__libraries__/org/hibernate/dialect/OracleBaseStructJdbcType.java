// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public class OracleBaseStructJdbcType extends StructJdbcType
{
    public OracleBaseStructJdbcType() {
        this(null, null, null);
    }
    
    protected OracleBaseStructJdbcType(final EmbeddableMappingType embeddableMappingType, final String typeName, final int[] orderMapping) {
        super(embeddableMappingType, (typeName == null) ? null : typeName.toUpperCase(Locale.ROOT), orderMapping);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setObject(index, OracleBaseStructJdbcType.this.createJdbcValue(value, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setObject(name, OracleBaseStructJdbcType.this.createJdbcValue(value, options));
            }
            
            @Override
            public Object getBindValue(final X value, final WrapperOptions options) throws SQLException {
                return OracleBaseStructJdbcType.this.createJdbcValue(value, options);
            }
        };
    }
    
    @Override
    public String getExtraCreateTableInfo(final JavaType<?> javaType, final String columnName, final String tableName, final Database database) {
        final UserDefinedObjectType udt = database.getDefaultNamespace().locateUserDefinedType(Identifier.toIdentifier(this.getSqlTypeName()));
        StringBuilder sb = null;
        for (Column column : udt.getColumns()) {
            final Type columnType = column.getValue().getType();
            if (columnType instanceof JdbcMapping) {
                final JdbcMapping jdbcMapping = (JdbcMapping)columnType;
                final String extraCreateTableInfo = jdbcMapping.getJdbcType().getExtraCreateTableInfo((JavaType<?>)jdbcMapping.getJavaTypeDescriptor(), columnName + "." + column.getName(), tableName, database);
                if (extraCreateTableInfo.isEmpty()) {
                    continue;
                }
                if (sb == null) {
                    sb = new StringBuilder();
                }
                else {
                    sb.append(',');
                }
                sb.append(extraCreateTableInfo);
            }
        }
        return (sb != null) ? sb.toString() : "";
    }
}
