// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.SerializationHelper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Immutable;
import java.io.Serializable;

public class SerializableJavaType<T extends Serializable> extends AbstractClassJavaType<T>
{
    public SerializableJavaType(final Class<T> type) {
        this(type, createMutabilityPlan(type));
    }
    
    public SerializableJavaType(final Class<T> type, final MutabilityPlan<T> mutabilityPlan) {
        super(type, (mutabilityPlan == null) ? createMutabilityPlan(type) : mutabilityPlan);
    }
    
    private static <T> MutabilityPlan<T> createMutabilityPlan(final Class<T> type) {
        if (type.isAnnotationPresent(Immutable.class)) {
            return (MutabilityPlan<T>)ImmutableMutabilityPlan.instance();
        }
        return (MutabilityPlan<T>)SerializableMutabilityPlan.INSTANCE;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        final int typeCode = indicators.isLob() ? 2004 : -3;
        return indicators.getJdbcType(typeCode);
    }
    
    @Override
    public String toString(final T value) {
        return PrimitiveByteArrayJavaType.INSTANCE.toString(this.toBytes(value));
    }
    
    @Override
    public T fromString(final CharSequence string) {
        return this.fromBytes(PrimitiveByteArrayJavaType.INSTANCE.fromString(string));
    }
    
    @Override
    public boolean areEqual(final T one, final T another) {
        return one == another || (one != null && another != null && (one.equals(another) || Arrays.equals(this.toBytes(one), this.toBytes(another))));
    }
    
    @Override
    public int extractHashCode(final T value) {
        return PrimitiveByteArrayJavaType.INSTANCE.extractHashCode(this.toBytes(value));
    }
    
    @Override
    public <X> X unwrap(final T value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (type.isInstance(value)) {
            return (X)value;
        }
        if (byte[].class.isAssignableFrom(type)) {
            return (X)(Object)this.toBytes(value);
        }
        if (InputStream.class.isAssignableFrom(type)) {
            return (X)new ByteArrayInputStream(this.toBytes(value));
        }
        if (BinaryStream.class.isAssignableFrom(type)) {
            return (X)new BinaryStreamImpl(this.toBytes(value));
        }
        if (Blob.class.isAssignableFrom(type)) {
            return (X)options.getLobCreator().createBlob(this.toBytes(value));
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> T wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof byte[]) {
            return this.fromBytes((byte[])(Object)value);
        }
        if (value instanceof InputStream) {
            return this.fromBytes(DataHelper.extractBytes((InputStream)value));
        }
        if (value instanceof Blob) {
            try {
                return this.fromBytes(DataHelper.extractBytes(((Blob)value).getBinaryStream()));
            }
            catch (final SQLException e) {
                throw new HibernateException(e);
            }
        }
        if (this.getJavaTypeClass().isInstance(value)) {
            return (T)value;
        }
        throw this.unknownWrap(value.getClass());
    }
    
    protected byte[] toBytes(final T value) {
        return SerializationHelper.serialize(value);
    }
    
    protected T fromBytes(final byte[] bytes) {
        return (T)SerializationHelper.deserialize(bytes, this.getJavaTypeClass().getClassLoader());
    }
    
    public static class SerializableMutabilityPlan<S extends Serializable> extends MutableMutabilityPlan<S>
    {
        public static final SerializableMutabilityPlan<Serializable> INSTANCE;
        
        private SerializableMutabilityPlan() {
        }
        
        public S deepCopyNotNull(final S value) {
            return (S)SerializationHelper.clone(value);
        }
        
        static {
            INSTANCE = new SerializableMutabilityPlan<Serializable>();
        }
    }
}
