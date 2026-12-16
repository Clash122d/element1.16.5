// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterBinary;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class VarbinaryJdbcType implements AdjustableJdbcType
{
    public static final VarbinaryJdbcType INSTANCE;
    public static final VarbinaryJdbcType INSTANCE_WITHOUT_LITERALS;
    private final boolean supportsLiterals;
    
    public VarbinaryJdbcType() {
        this(true);
    }
    
    public VarbinaryJdbcType(final boolean supportsLiterals) {
        this.supportsLiterals = supportsLiterals;
    }
    
    @Override
    public String getFriendlyName() {
        return "VARBINARY";
    }
    
    @Override
    public String toString() {
        return "VarbinaryTypeDescriptor";
    }
    
    @Override
    public int getJdbcTypeCode() {
        return -3;
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(byte[].class);
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return byte[].class;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return this.supportsLiterals ? new JdbcLiteralFormatterBinary<T>(javaType) : null;
    }
    
    @Override
    public JdbcType resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<?> domainJtd) {
        final JdbcTypeRegistry jdbcTypeRegistry = indicators.getTypeConfiguration().getJdbcTypeRegistry();
        if (indicators.isLob()) {
            return jdbcTypeRegistry.getDescriptor(indicators.resolveJdbcTypeCode(2004));
        }
        if (this.shouldUseMaterializedLob(indicators)) {
            return jdbcTypeRegistry.getDescriptor(indicators.resolveJdbcTypeCode(3004));
        }
        return this;
    }
    
    protected boolean shouldUseMaterializedLob(final JdbcTypeIndicators indicators) {
        final Dialect dialect = indicators.getDialect();
        final long length = indicators.getColumnLength();
        final long maxLength = dialect.getMaxVarbinaryCapacity();
        return length > maxLength && dialect.useMaterializedLobWhenCapacityExceeded();
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setBytes(index, javaType.unwrap(value, byte[].class, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setBytes(name, javaType.unwrap(value, byte[].class, options));
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return javaType.wrap(rs.getBytes(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getBytes(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getBytes(name), options);
            }
        };
    }
    
    static {
        INSTANCE = new VarbinaryJdbcType();
        INSTANCE_WITHOUT_LITERALS = new VarbinaryJdbcType(false);
    }
}
