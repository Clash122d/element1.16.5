// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.io.IOException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.WrappedBlob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BlobImplementer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BlobProxy;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Comparator;
import java.sql.Blob;

public class BlobJavaType extends AbstractClassJavaType<Blob>
{
    public static final BlobJavaType INSTANCE;
    
    public BlobJavaType() {
        super(Blob.class, BlobMutabilityPlan.INSTANCE, IncomparableComparator.INSTANCE);
    }
    
    @Override
    public String extractLoggableRepresentation(final Blob value) {
        return (value == null) ? "null" : "{blob}";
    }
    
    @Override
    public String toString(final Blob value) {
        byte[] bytes;
        try {
            bytes = DataHelper.extractBytes(value.getBinaryStream());
        }
        catch (final SQLException e) {
            throw new HibernateException("Unable to access blob stream", e);
        }
        return PrimitiveByteArrayJavaType.INSTANCE.toString(bytes);
    }
    
    @Override
    public Blob fromString(final CharSequence string) {
        return BlobProxy.generateProxy(PrimitiveByteArrayJavaType.INSTANCE.fromString(string));
    }
    
    @Override
    public int extractHashCode(final Blob value) {
        return System.identityHashCode(value);
    }
    
    @Override
    public boolean areEqual(final Blob one, final Blob another) {
        return one == another;
    }
    
    @Override
    public Blob getReplacement(final Blob original, final Blob target, final SharedSessionContractImplementor session) {
        return session.getJdbcServices().getJdbcEnvironment().getDialect().getLobMergeStrategy().mergeBlob(original, target, session);
    }
    
    @Override
    public <X> X unwrap(final Blob value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        try {
            if (BinaryStream.class.isAssignableFrom(type)) {
                if (value instanceof BlobImplementer) {
                    return (X)((BlobImplementer)value).getUnderlyingStream();
                }
                return (X)new BinaryStreamImpl(DataHelper.extractBytes(value.getBinaryStream()));
            }
            else if (byte[].class.isAssignableFrom(type)) {
                if (value instanceof BlobImplementer) {
                    return (X)(Object)((BlobImplementer)value).getUnderlyingStream().getBytes();
                }
                return (X)(Object)DataHelper.extractBytes(value.getBinaryStream());
            }
            else if (Blob.class.isAssignableFrom(type)) {
                return (X)this.getOrCreateBlob(value, options);
            }
        }
        catch (final SQLException e) {
            throw new HibernateException("Unable to access blob stream", e);
        }
        throw this.unknownUnwrap(type);
    }
    
    private Blob getOrCreateBlob(Blob value, final WrapperOptions options) throws SQLException {
        if (value instanceof WrappedBlob) {
            value = ((WrappedBlob)value).getWrappedBlob();
        }
        if (!options.getDialect().useConnectionToCreateLob()) {
            return value;
        }
        if (value.length() == 0L) {
            return options.getLobCreator().createBlob(new byte[0]);
        }
        return options.getLobCreator().createBlob(value.getBytes(1L, (int)value.length()));
    }
    
    @Override
    public <X> Blob wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Blob.class.isAssignableFrom(value.getClass())) {
            return options.getLobCreator().wrap((Blob)value);
        }
        if (byte[].class.isAssignableFrom(value.getClass())) {
            return options.getLobCreator().createBlob((byte[])(Object)value);
        }
        if (InputStream.class.isAssignableFrom(value.getClass())) {
            final InputStream inputStream = (InputStream)value;
            try {
                return options.getLobCreator().createBlob(inputStream, inputStream.available());
            }
            catch (final IOException e) {
                throw this.unknownWrap(value.getClass());
            }
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultLobLength();
    }
    
    static {
        INSTANCE = new BlobJavaType();
    }
    
    public static class BlobMutabilityPlan implements MutabilityPlan<Blob>
    {
        public static final BlobMutabilityPlan INSTANCE;
        
        @Override
        public boolean isMutable() {
            return false;
        }
        
        @Override
        public Blob deepCopy(final Blob value) {
            return value;
        }
        
        @Override
        public Serializable disassemble(final Blob value, final SharedSessionContract session) {
            throw new UnsupportedOperationException("Blobs are not cacheable");
        }
        
        @Override
        public Blob assemble(final Serializable cached, final SharedSessionContract session) {
            throw new UnsupportedOperationException("Blobs are not cacheable");
        }
        
        static {
            INSTANCE = new BlobMutabilityPlan();
        }
    }
}
