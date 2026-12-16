// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JavaTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.GetObjectExtractor;

public class DB2GetObjectExtractor<T> extends GetObjectExtractor<T>
{
    public DB2GetObjectExtractor(final JavaType<T> javaType, final JavaTimeJdbcType jdbcType, final Class<?> baseClass) {
        super(javaType, jdbcType, baseClass);
    }
    
    @Override
    protected T doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
        try {
            return super.doExtract(rs, paramIndex, options);
        }
        catch (final NullPointerException ex) {
            final Object object = rs.getObject(paramIndex);
            if (object == null) {
                return null;
            }
            throw ex;
        }
    }
    
    @Override
    protected T doExtract(final CallableStatement statement, final int paramIndex, final WrapperOptions options) throws SQLException {
        try {
            return super.doExtract(statement, paramIndex, options);
        }
        catch (final NullPointerException ex) {
            final Object object = statement.getObject(paramIndex);
            if (object == null) {
                return null;
            }
            throw ex;
        }
    }
    
    @Override
    protected T doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
        try {
            return super.doExtract(statement, name, options);
        }
        catch (final NullPointerException ex) {
            final Object object = statement.getObject(name);
            if (object == null) {
                return null;
            }
            throw ex;
        }
    }
}
