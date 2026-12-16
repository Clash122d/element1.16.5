// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AdjustableJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.Arrays;
import java.util.Comparator;

public class ByteArrayJavaType extends AbstractClassJavaType<Byte[]>
{
    public static final ByteArrayJavaType INSTANCE;
    
    public ByteArrayJavaType() {
        super(Byte[].class, ArrayMutabilityPlan.INSTANCE, IncomparableComparator.INSTANCE);
    }
    
    @Override
    public boolean areEqual(final Byte[] one, final Byte[] another) {
        return one == another || (one != null && another != null && Arrays.equals(one, another));
    }
    
    @Override
    public int extractHashCode(final Byte[] bytes) {
        int hashCode = 1;
        for (final byte aByte : bytes) {
            hashCode = 31 * hashCode + aByte;
        }
        return hashCode;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        final JdbcType descriptor = indicators.getJdbcType(indicators.resolveJdbcTypeCode(-3));
        return (descriptor instanceof AdjustableJdbcType) ? ((AdjustableJdbcType)descriptor).resolveIndicatedType(indicators, this) : descriptor;
    }
    
    @Override
    public String toString(final Byte[] bytes) {
        final StringBuilder buf = new StringBuilder();
        for (final Byte aByte : bytes) {
            final String hexStr = Integer.toHexString(Byte.toUnsignedInt(aByte));
            if (hexStr.length() == 1) {
                buf.append('0');
            }
            buf.append(hexStr);
        }
        return buf.toString();
    }
    
    @Override
    public Byte[] fromString(final CharSequence string) {
        if (string == null) {
            return null;
        }
        if (string.length() % 2 != 0) {
            throw new IllegalArgumentException("The string is not a valid string representation of a binary content.");
        }
        final Byte[] bytes = new Byte[string.length() / 2];
        for (int i = 0; i < bytes.length; ++i) {
            final String hexStr = string.subSequence(i * 2, (i + 1) * 2).toString();
            bytes[i] = (byte)Integer.parseInt(hexStr, 16);
        }
        return bytes;
    }
    
    @Override
    public <X> X unwrap(final Byte[] value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Byte[].class.isAssignableFrom(type)) {
            return (X)(Object)value;
        }
        if (byte[].class.isAssignableFrom(type)) {
            return (X)(Object)this.unwrapBytes(value);
        }
        if (InputStream.class.isAssignableFrom(type)) {
            return (X)new ByteArrayInputStream(this.unwrapBytes(value));
        }
        if (BinaryStream.class.isAssignableFrom(type)) {
            return (X)new BinaryStreamImpl(this.unwrapBytes(value));
        }
        if (Blob.class.isAssignableFrom(type)) {
            return (X)options.getLobCreator().createBlob(this.unwrapBytes(value));
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Byte[] wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Byte[]) {
            return (Byte[])(Object)value;
        }
        if (value instanceof byte[]) {
            return this.wrapBytes((byte[])(Object)value);
        }
        if (value instanceof InputStream) {
            return this.wrapBytes(DataHelper.extractBytes((InputStream)value));
        }
        if (!(value instanceof Blob)) {
            if (!DataHelper.isNClob(value.getClass())) {
                throw this.unknownWrap(value.getClass());
            }
        }
        try {
            return this.wrapBytes(DataHelper.extractBytes(((Blob)value).getBinaryStream()));
        }
        catch (final SQLException e) {
            throw new HibernateException("Unable to access lob stream", e);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    private Byte[] wrapBytes(final byte[] bytes) {
        if (bytes == null) {
            return null;
        }
        final Byte[] result = new Byte[bytes.length];
        for (int i = 0; i < bytes.length; ++i) {
            result[i] = bytes[i];
        }
        return result;
    }
    
    private byte[] unwrapBytes(final Byte[] bytes) {
        if (bytes == null) {
            return null;
        }
        final byte[] result = new byte[bytes.length];
        for (int i = 0; i < bytes.length; ++i) {
            result[i] = bytes[i];
        }
        return result;
    }
    
    static {
        INSTANCE = new ByteArrayJavaType();
    }
}
