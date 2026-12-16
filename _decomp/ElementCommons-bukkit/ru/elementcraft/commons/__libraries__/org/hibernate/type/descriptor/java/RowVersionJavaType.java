// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Arrays;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare.RowVersionComparator;

@Deprecated(since = "6")
public class RowVersionJavaType extends AbstractClassJavaType<byte[]> implements VersionJavaType<byte[]>
{
    public static final RowVersionJavaType INSTANCE;
    
    public RowVersionJavaType() {
        super(byte[].class, ArrayMutabilityPlan.INSTANCE, RowVersionComparator.INSTANCE);
    }
    
    @Override
    public boolean areEqual(final byte[] one, final byte[] another) {
        return one == another || (one != null && another != null && Arrays.equals(one, another));
    }
    
    @Override
    public int extractHashCode(final byte[] bytes) {
        int hashCode = 1;
        for (final byte aByte : bytes) {
            hashCode = 31 * hashCode + aByte;
        }
        return hashCode;
    }
    
    @Override
    public String toString(final byte[] bytes) {
        final StringBuilder buf = new StringBuilder(bytes.length * 2);
        for (final byte aByte : bytes) {
            final String hexStr = Integer.toHexString(aByte + 128);
            if (hexStr.length() == 1) {
                buf.append('0');
            }
            buf.append(hexStr);
        }
        return buf.toString();
    }
    
    @Override
    public String extractLoggableRepresentation(final byte[] value) {
        return (value == null) ? super.extractLoggableRepresentation(null) : Arrays.toString(value);
    }
    
    @Override
    public byte[] fromString(final CharSequence string) {
        if (string == null) {
            return null;
        }
        if (string.length() % 2 != 0) {
            throw new IllegalArgumentException("The string is not a valid string representation of a binary content.");
        }
        final byte[] bytes = new byte[string.length() / 2];
        for (int i = 0; i < bytes.length; ++i) {
            final String hexStr = string.subSequence(i * 2, (i + 1) * 2).toString();
            bytes[i] = (byte)(Integer.parseInt(hexStr, 16) - 128);
        }
        return bytes;
    }
    
    @Override
    public <X> X unwrap(final byte[] value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (byte[].class.isAssignableFrom(type)) {
            return (X)(Object)value;
        }
        if (InputStream.class.isAssignableFrom(type)) {
            return (X)new ByteArrayInputStream(value);
        }
        if (BinaryStream.class.isAssignableFrom(type)) {
            return (X)new BinaryStreamImpl(value);
        }
        if (Blob.class.isAssignableFrom(type)) {
            return (X)options.getLobCreator().createBlob(value);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> byte[] wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof byte[]) {
            return (byte[])(Object)value;
        }
        if (value instanceof InputStream) {
            return DataHelper.extractBytes((InputStream)value);
        }
        if (!(value instanceof Blob)) {
            if (!DataHelper.isNClob(value.getClass())) {
                throw this.unknownWrap(value.getClass());
            }
        }
        try {
            return DataHelper.extractBytes(((Blob)value).getBinaryStream());
        }
        catch (final SQLException e) {
            throw new HibernateException("Unable to access lob stream", e);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public byte[] seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return null;
    }
    
    @Override
    public byte[] next(final byte[] current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return current;
    }
    
    static {
        INSTANCE = new RowVersionJavaType();
    }
}
