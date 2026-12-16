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
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterCharacterData;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class VarcharJdbcType implements AdjustableJdbcType
{
    public static final VarcharJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 12;
    }
    
    @Override
    public String getFriendlyName() {
        return "VARCHAR";
    }
    
    @Override
    public String toString() {
        return "VarcharTypeDescriptor";
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor((Type)((length != null && length == 1) ? Character.class : String.class));
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterCharacterData<T>(javaType);
    }
    
    @Override
    public JdbcType resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<?> domainJtd) {
        assert domainJtd != null;
        return indicators.getTypeConfiguration().getJdbcTypeRegistry().getDescriptor(indicators.resolveJdbcTypeCode(this.resolveIndicatedJdbcTypeCode(indicators)));
    }
    
    protected int resolveIndicatedJdbcTypeCode(final JdbcTypeIndicators indicators) {
        if (indicators.isLob()) {
            return indicators.isNationalized() ? 2011 : 2005;
        }
        if (this.shouldUseMaterializedLob(indicators)) {
            return indicators.isNationalized() ? 3006 : 3005;
        }
        return indicators.isNationalized() ? -9 : 12;
    }
    
    protected boolean shouldUseMaterializedLob(final JdbcTypeIndicators indicators) {
        final Dialect dialect = indicators.getDialect();
        final long length = indicators.getColumnLength();
        final long maxLength = indicators.isNationalized() ? dialect.getMaxNVarcharCapacity() : ((long)dialect.getMaxVarcharCapacity());
        return length > maxLength && dialect.useMaterializedLobWhenCapacityExceeded();
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return String.class;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setString(index, javaType.unwrap(value, String.class, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setString(name, javaType.unwrap(value, String.class, options));
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return javaType.wrap(rs.getString(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getString(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getString(name), options);
            }
        };
    }
    
    static {
        INSTANCE = new VarcharJdbcType();
    }
}
