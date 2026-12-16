// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.CharacterStream;
import java.sql.Clob;
import java.sql.NClob;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public abstract class NClobJdbcType implements JdbcType
{
    public static final NClobJdbcType DEFAULT;
    public static final NClobJdbcType STRING_BINDING;
    public static final NClobJdbcType NCLOB_BINDING;
    public static final NClobJdbcType STREAM_BINDING;
    public static final NClobJdbcType MATERIALIZED;
    
    @Override
    public int getJdbcTypeCode() {
        return 2011;
    }
    
    @Override
    public String getFriendlyName() {
        return "NCLOB";
    }
    
    @Override
    public String toString() {
        return "NClobTypeDescriptor";
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                if (options.getDialect().supportsNationalizedMethods()) {
                    return javaType.wrap(rs.getNClob(paramIndex), options);
                }
                return javaType.wrap(rs.getClob(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                if (options.getDialect().supportsNationalizedMethods()) {
                    return javaType.wrap(statement.getNClob(index), options);
                }
                return javaType.wrap(statement.getClob(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                if (options.getDialect().supportsNationalizedMethods()) {
                    return javaType.wrap(statement.getNClob(name), options);
                }
                return javaType.wrap(statement.getClob(name), options);
            }
        };
    }
    
    protected abstract <X> BasicBinder<X> getNClobBinder(final JavaType<X> p0);
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return this.getNClobBinder(javaType);
    }
    
    static {
        DEFAULT = new NClobJdbcType() {
            @Override
            public String toString() {
                return "NClobTypeDescriptor(DEFAULT)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return String.class;
            }
            
            private NClobJdbcType getDescriptor(final Object value, final WrapperOptions options) {
                if (value instanceof String) {
                    return NClobJdbcType$2.STRING_BINDING;
                }
                if (options.useStreamForLobBinding()) {
                    return NClobJdbcType$2.STREAM_BINDING;
                }
                return NClobJdbcType$2.NCLOB_BINDING;
            }
            
            public <X> BasicBinder<X> getNClobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        NClobJdbcType.this.getDescriptor(value, options).getNClobBinder(javaType).doBind(st, value, index, options);
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        NClobJdbcType.this.getDescriptor(value, options).getNClobBinder(javaType).doBind(st, value, name, options);
                    }
                };
            }
        };
        STRING_BINDING = new NClobJdbcType() {
            @Override
            public String toString() {
                return "NClobTypeDescriptor(STRING_BINDING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return String.class;
            }
            
            public <X> BasicBinder<X> getNClobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            st.setNString(index, javaType.unwrap(value, String.class, options));
                        }
                        else {
                            st.setString(index, javaType.unwrap(value, String.class, options));
                        }
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            st.setNString(name, javaType.unwrap(value, String.class, options));
                        }
                        else {
                            st.setString(name, javaType.unwrap(value, String.class, options));
                        }
                    }
                };
            }
            
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new BasicExtractor<X>(javaType, this) {
                    @Override
                    protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            return javaType.wrap(rs.getNString(paramIndex), options);
                        }
                        return javaType.wrap(rs.getString(paramIndex), options);
                    }
                    
                    @Override
                    protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            return javaType.wrap(statement.getNString(index), options);
                        }
                        return javaType.wrap(statement.getString(index), options);
                    }
                    
                    @Override
                    protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            return javaType.wrap(statement.getNString(name), options);
                        }
                        return javaType.wrap(statement.getString(name), options);
                    }
                };
            }
        };
        NCLOB_BINDING = new NClobJdbcType() {
            @Override
            public String toString() {
                return "NClobTypeDescriptor(NCLOB_BINDING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return NClob.class;
            }
            
            public <X> BasicBinder<X> getNClobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            st.setNClob(index, javaType.unwrap(value, NClob.class, options));
                        }
                        else {
                            st.setClob(index, javaType.unwrap(value, NClob.class, options));
                        }
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            st.setNClob(name, javaType.unwrap(value, NClob.class, options));
                        }
                        else {
                            st.setClob(name, javaType.unwrap(value, NClob.class, options));
                        }
                    }
                };
            }
        };
        STREAM_BINDING = new NClobJdbcType() {
            @Override
            public String toString() {
                return "NClobTypeDescriptor(STREAM_BINDING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return CharacterStream.class;
            }
            
            public <X> BasicBinder<X> getNClobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                        if (options.getDialect().supportsNationalizedMethods()) {
                            st.setNCharacterStream(index, characterStream.asReader(), characterStream.getLength());
                        }
                        else {
                            st.setCharacterStream(index, characterStream.asReader(), characterStream.getLength());
                        }
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        final CharacterStream characterStream = javaType.unwrap(value, CharacterStream.class, options);
                        if (options.getDialect().supportsNationalizedMethods()) {
                            st.setNCharacterStream(name, characterStream.asReader(), characterStream.getLength());
                        }
                        else {
                            st.setCharacterStream(name, characterStream.asReader(), characterStream.getLength());
                        }
                    }
                };
            }
        };
        MATERIALIZED = new NClobJdbcType() {
            @Override
            public String toString() {
                return "NClobTypeDescriptor(MATERIALIZED)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return String.class;
            }
            
            public <X> BasicBinder<X> getNClobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            st.setNString(index, javaType.unwrap(value, String.class, options));
                        }
                        else {
                            st.setString(index, javaType.unwrap(value, String.class, options));
                        }
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            st.setNString(name, javaType.unwrap(value, String.class, options));
                        }
                        else {
                            st.setString(name, javaType.unwrap(value, String.class, options));
                        }
                    }
                };
            }
            
            @Override
            public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
                return new BasicExtractor<X>(javaType, this) {
                    @Override
                    protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            return javaType.wrap(rs.getNString(paramIndex), options);
                        }
                        return javaType.wrap(rs.getString(paramIndex), options);
                    }
                    
                    @Override
                    protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            return javaType.wrap(statement.getNString(index), options);
                        }
                        return javaType.wrap(statement.getString(index), options);
                    }
                    
                    @Override
                    protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                        if (options.getDialect().supportsNationalizedMethods()) {
                            return javaType.wrap(statement.getNString(name), options);
                        }
                        return javaType.wrap(statement.getString(name), options);
                    }
                };
            }
        };
    }
}
