// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.lang.reflect.Type;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public abstract class BlobJdbcType implements JdbcType
{
    public static final BlobJdbcType DEFAULT;
    public static final BlobJdbcType PRIMITIVE_ARRAY_BINDING;
    public static final BlobJdbcType BLOB_BINDING;
    public static final BlobJdbcType STREAM_BINDING;
    public static final BlobJdbcType MATERIALIZED;
    
    private BlobJdbcType() {
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2004;
    }
    
    @Override
    public String getFriendlyName() {
        return "BLOB";
    }
    
    @Override
    public String toString() {
        return "BlobTypeDescriptor";
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(Blob.class);
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return javaType.wrap(rs.getBlob(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getBlob(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getBlob(name), options);
            }
        };
    }
    
    protected abstract <X> BasicBinder<X> getBlobBinder(final JavaType<X> p0);
    
    @Override
    public <X> BasicBinder<X> getBinder(final JavaType<X> javaType) {
        return (BasicBinder<X>)this.getBlobBinder((JavaType<Object>)javaType);
    }
    
    static {
        DEFAULT = new BlobJdbcType() {
            @Override
            public String toString() {
                return "BlobTypeDescriptor(DEFAULT)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return byte[].class;
            }
            
            private BlobJdbcType getDescriptor(final Object value, final WrapperOptions options) {
                if (value instanceof byte[]) {
                    return BlobJdbcType$2.PRIMITIVE_ARRAY_BINDING;
                }
                if (options.useStreamForLobBinding()) {
                    return BlobJdbcType$2.STREAM_BINDING;
                }
                return BlobJdbcType$2.BLOB_BINDING;
            }
            
            public <X> BasicBinder<X> getBlobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        BlobJdbcType.this.getDescriptor(value, options).getBlobBinder(javaType).doBind(st, value, index, options);
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        BlobJdbcType.this.getDescriptor(value, options).getBlobBinder(javaType).doBind(st, value, name, options);
                    }
                };
            }
        };
        PRIMITIVE_ARRAY_BINDING = new BlobJdbcType() {
            @Override
            public String toString() {
                return "BlobTypeDescriptor(PRIMITIVE_ARRAY_BINDING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return byte[].class;
            }
            
            public <X> BasicBinder<X> getBlobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    public void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        st.setBytes(index, javaType.unwrap(value, byte[].class, options));
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        st.setBytes(name, javaType.unwrap(value, byte[].class, options));
                    }
                };
            }
        };
        BLOB_BINDING = new BlobJdbcType() {
            @Override
            public String toString() {
                return "BlobTypeDescriptor(BLOB_BINDING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return Blob.class;
            }
            
            public <X> BasicBinder<X> getBlobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        st.setBlob(index, javaType.unwrap(value, Blob.class, options));
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        st.setBlob(name, javaType.unwrap(value, Blob.class, options));
                    }
                };
            }
        };
        STREAM_BINDING = new BlobJdbcType() {
            @Override
            public String toString() {
                return "BlobTypeDescriptor(STREAM_BINDING)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return BinaryStream.class;
            }
            
            public <X> BasicBinder<X> getBlobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    @Override
                    protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                        final BinaryStream binaryStream = javaType.unwrap(value, BinaryStream.class, options);
                        st.setBinaryStream(index, binaryStream.getInputStream(), binaryStream.getLength());
                    }
                    
                    @Override
                    protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                        final BinaryStream binaryStream = javaType.unwrap(value, BinaryStream.class, options);
                        st.setBinaryStream(name, binaryStream.getInputStream(), binaryStream.getLength());
                    }
                };
            }
        };
        MATERIALIZED = new BlobJdbcType() {
            @Override
            public String toString() {
                return "BlobTypeDescriptor(MATERIALIZED)";
            }
            
            @Override
            public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
                return byte[].class;
            }
            
            public <X> BasicBinder<X> getBlobBinder(final JavaType<X> javaType) {
                return new BasicBinder<X>(javaType, this) {
                    public void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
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
        };
    }
}
