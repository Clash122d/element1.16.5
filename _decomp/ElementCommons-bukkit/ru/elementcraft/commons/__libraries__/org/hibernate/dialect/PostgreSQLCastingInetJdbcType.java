// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.net.InetAddress;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;

public class PostgreSQLCastingInetJdbcType implements JdbcType
{
    public static final PostgreSQLCastingInetJdbcType INSTANCE;
    
    @Override
    public void appendWriteExpression(final String writeExpression, final SqlAppender appender, final Dialect dialect) {
        appender.append("cast(");
        appender.append(writeExpression);
        appender.append(" as inet)");
    }
    
    @Override
    public int getJdbcTypeCode() {
        return -3;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 3002;
    }
    
    @Override
    public String toString() {
        return "InetSecondJdbcType";
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return null;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setString(index, this.getStringValue(value, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setString(name, this.getStringValue(value, options));
            }
            
            private String getStringValue(final X value, final WrapperOptions options) {
                return this.getJavaType().unwrap(value, InetAddress.class, options).getHostAddress();
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getObject(rs.getString(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getString(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getString(name), options);
            }
            
            private X getObject(final String inetString, final WrapperOptions options) throws SQLException {
                if (inetString == null) {
                    return null;
                }
                return this.getJavaType().wrap(inetString, options);
            }
        };
    }
    
    static {
        INSTANCE = new PostgreSQLCastingInetJdbcType();
    }
}
