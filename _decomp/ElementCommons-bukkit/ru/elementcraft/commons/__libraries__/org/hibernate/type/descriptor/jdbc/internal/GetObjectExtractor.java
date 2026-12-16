// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JavaTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;

public class GetObjectExtractor<T> extends BasicExtractor<T>
{
    private final Class<?> baseClass;
    
    public GetObjectExtractor(final JavaType<T> javaType, final JavaTimeJdbcType jdbcType, final Class<?> baseClass) {
        super(javaType, jdbcType);
        this.baseClass = baseClass;
    }
    
    @Override
    protected T doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
        return this.getJavaType().wrap((Object)rs.getObject(paramIndex, this.baseClass), options);
    }
    
    @Override
    protected T doExtract(final CallableStatement statement, final int paramIndex, final WrapperOptions options) throws SQLException {
        return this.getJavaType().wrap((Object)statement.getObject(paramIndex, this.baseClass), options);
    }
    
    @Override
    protected T doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
        return this.getJavaType().wrap((Object)statement.getObject(name, this.baseClass), options);
    }
}
