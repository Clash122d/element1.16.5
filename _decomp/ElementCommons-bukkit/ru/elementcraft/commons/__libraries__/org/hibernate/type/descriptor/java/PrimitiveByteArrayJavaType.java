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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StringBuilderSqlAppender;
import java.util.Arrays;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare.RowVersionComparator;

public class PrimitiveByteArrayJavaType extends AbstractClassJavaType<byte[]> implements VersionJavaType<byte[]>
{
    public static final PrimitiveByteArrayJavaType INSTANCE;
    
    public PrimitiveByteArrayJavaType() {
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
        final StringBuilder sb = new StringBuilder(bytes.length * 2);
        this.appendString(new StringBuilderSqlAppender(sb), bytes);
        return sb.toString();
    }
    
    public void appendString(final SqlAppender appender, final byte[] bytes) {
        for (final byte aByte : bytes) {
            final String hexStr = Integer.toHexString(Byte.toUnsignedInt(aByte));
            if (hexStr.length() == 1) {
                appender.appendSql('0');
            }
            appender.appendSql(hexStr);
        }
    }
    
    public void appendString(final StringBuilder appender, final byte[] bytes) {
        for (final byte aByte : bytes) {
            final String hexStr = Integer.toHexString(Byte.toUnsignedInt(aByte));
            if (hexStr.length() == 1) {
                appender.append('0');
            }
            appender.append(hexStr);
        }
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
            bytes[i] = (byte)Integer.parseInt(hexStr, 16);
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
        Label_0075: {
            if (!(value instanceof Blob)) {
                if (!DataHelper.isNClob(value.getClass())) {
                    break Label_0075;
                }
            }
            try {
                return DataHelper.extractBytes(((Blob)value).getBinaryStream());
            }
            catch (final SQLException e) {
                throw new HibernateException("Unable to access lob stream", e);
            }
        }
        if (value instanceof Byte) {
            return new byte[] { (byte)value };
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
        INSTANCE = new PrimitiveByteArrayJavaType();
    }
}
