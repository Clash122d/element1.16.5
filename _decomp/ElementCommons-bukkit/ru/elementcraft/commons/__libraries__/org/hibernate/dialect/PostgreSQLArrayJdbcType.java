// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import java.sql.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcType;

public class PostgreSQLArrayJdbcType extends ArrayJdbcType
{
    public PostgreSQLArrayJdbcType(final JdbcType elementJdbcType) {
        super(elementJdbcType);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaTypeDescriptor) {
        final ValueBinder<Object> elementBinder = this.getElementJdbcType().getBinder(((BasicPluralJavaType)javaTypeDescriptor).getElementJavaType());
        return new BasicBinder<X>(javaTypeDescriptor, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setArray(index, this.getArray(value, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final Array arr = this.getArray(value, options);
                try {
                    st.setObject(name, arr, 2003);
                }
                catch (final SQLException ex) {
                    throw new HibernateException("JDBC driver does not support named parameters for setArray. Use positional.", ex);
                }
            }
            
            @Override
            public Object getBindValue(final X value, final WrapperOptions options) throws SQLException {
                return ((PostgreSQLArrayJdbcType)this.getJdbcType()).getArray(this, elementBinder, value, options);
            }
            
            private Array getArray(final X value, final WrapperOptions options) throws SQLException {
                final PostgreSQLArrayJdbcType arrayJdbcType = (PostgreSQLArrayJdbcType)this.getJdbcType();
                final JdbcType elementJdbcType = arrayJdbcType.getElementJdbcType();
                Object[] objects;
                if (elementJdbcType instanceof AggregateJdbcType) {
                    final AggregateJdbcType aggregateJdbcType = (AggregateJdbcType)elementJdbcType;
                    final Object[] domainObjects = this.getJavaType().unwrap(value, Object[].class, options);
                    objects = new Object[domainObjects.length];
                    for (int i = 0; i < domainObjects.length; ++i) {
                        objects[i] = aggregateJdbcType.createJdbcValue(domainObjects[i], options);
                    }
                }
                else {
                    objects = arrayJdbcType.getArray(this, elementBinder, value, options);
                }
                final SharedSessionContractImplementor session = options.getSession();
                final String typeName = arrayJdbcType.getElementTypeName(this.getJavaType(), session);
                return session.getJdbcCoordinator().getLogicalConnection().getPhysicalConnection().createArrayOf(typeName, objects);
            }
        };
    }
    
    @Override
    public String toString() {
        return "PostgreSQLArrayTypeDescriptor(" + this.getElementJdbcType().toString();
    }
}
