// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.CharacterStream;
import java.sql.Clob;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public abstract class ClobJdbcType implements AdjustableJdbcType
{
    public static final ClobJdbcType DEFAULT;
    public static final ClobJdbcType STRING_BINDING;
    public static final ClobJdbcType CLOB_BINDING;
    public static final ClobJdbcType STREAM_BINDING;
    public static final ClobJdbcType STREAM_BINDING_EXTRACTING;
    public static final ClobJdbcType MATERIALIZED;
    
    @Override
    public int getJdbcTypeCode() {
        return 2005;
    }
    
    @Override
    public String getFriendlyName() {
        return "CLOB";
    }
    
    @Override
    public String toString() {
        return "ClobTypeDescriptor";
    }
    
    @Override
    public JdbcType resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<?> domainJtd) {
        final int jdbcTypeCode = indicators.resolveJdbcTypeCode(indicators.isNationalized() ? 2011 : 2005);
        return indicators.getTypeConfiguration().getJdbcTypeRegistry().getDescriptor(jdbcTypeCode);
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return javaType.wrap(rs.getClob(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getClob(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getClob(name), options);
            }
        };
    }
    
    protected abstract <X> BasicBinder<X> getClobBinder(final JavaType<X> p0);
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return this.getClobBinder(javaType);
    }
    
    static {
        DEFAULT = new ClobJdbcType() {
            @Override
            public String toString() {
                return "ClobTypeDescriptor(DEFAULT)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return String.class;
            }
            
            private ClobJdbcType getDescriptor(final Object value, final WrapperOptions options) {
                if (value instanceof String) {
                    return ClobJdbcType$2.STRING_BINDING;
                }
                if (options.useStreamForLobBinding()) {
                    return ClobJdbcType$2.STREAM_BINDING;
                }
                return ClobJdbcType$2.CLOB_BINDING;
            }
            
            public <X> BasicBinder<X> getClobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        ClobJdbcType.this.getDescriptor(value, options).getClobBinder(javaType).doBind(st, value, index, options);
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        ClobJdbcType.this.getDescriptor(value, options).getClobBinder(javaType).doBind(st, value, name, options);
                    }
                };
            }
        };
        STRING_BINDING = new ClobJdbcType() {
            @Override
            public String toString() {
                return "ClobTypeDescriptor(STRING_BINDING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return String.class;
            }
            
            public <X> BasicBinder<X> getClobBinder(final JavaType<X> javaType) {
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
        };
        CLOB_BINDING = new ClobJdbcType() {
            @Override
            public String toString() {
                return "ClobTypeDescriptor(CLOB_BINDING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return Clob.class;
            }
            
            public <X> BasicBinder<X> getClobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        st.setClob(index, javaType.unwrap(value, Clob.class, options));
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        st.setClob(name, javaType.unwrap(value, Clob.class, options));
                    }
                };
            }
        };
        STREAM_BINDING = new ClobJdbcType() {
            @Override
            public String toString() {
                return "ClobTypeDescriptor(STREAM_BINDING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return CharacterStream.class;
            }
            
            public <X> BasicBinder<X> getClobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                        st.setCharacterStream(index, characterStream.asReader(), characterStream.getLength());
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                        st.setCharacterStream(name, characterStream.asReader(), characterStream.getLength());
                    }
                };
            }
        };
        STREAM_BINDING_EXTRACTING = new ClobJdbcType() {
            @Override
            public String toString() {
                return "ClobTypeDescriptor(STREAM_BINDING_EXTRACTING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return CharacterStream.class;
            }
            
            public <X> BasicBinder<X> getClobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                        st.setCharacterStream(index, characterStream.asReader(), characterStream.getLength());
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                        st.setCharacterStream(name, characterStream.asReader(), characterStream.getLength());
                    }
                };
            }
            
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new BasicExtractor<X>(javaType, this) {
                    @Override
                    protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                        return javaType.wrap(rs.getCharacterStream(paramIndex), options);
                    }
                    
                    @Override
                    protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                        return javaType.wrap(statement.getCharacterStream(index), options);
                    }
                    
                    @Override
                    protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                        return javaType.wrap(statement.getCharacterStream(name), options);
                    }
                };
            }
        };
        MATERIALIZED = new ClobJdbcType() {
            @Override
            public String toString() {
                return "ClobTypeDescriptor(MATERIALIZED)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return String.class;
            }
            
            public <X> BasicBinder<X> getClobBinder(final JavaType<X> javaType) {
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
        };
    }
}
