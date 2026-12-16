// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.BytesHelper;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.UUID;

public class UUIDJavaType extends AbstractClassJavaType<UUID>
{
    public static final UUIDJavaType INSTANCE;
    
    public UUIDJavaType() {
        super(UUID.class);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(context.getPreferredSqlTypeCodeForUuid());
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final UUID value) {
        return ToStringTransformer.INSTANCE.transform(value);
    }
    
    @Override
    public UUID fromString(final CharSequence string) {
        return ToStringTransformer.INSTANCE.parse(string.toString());
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        if (jdbcType.isString()) {
            return 36L;
        }
        if (jdbcType.isBinary()) {
            return 16L;
        }
        return super.getDefaultSqlLength(dialect, jdbcType);
    }
    
    @Override
    public <X> X unwrap(final UUID value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (UUID.class.isAssignableFrom(type)) {
            return (X)PassThroughTransformer.INSTANCE.transform(value);
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)ToStringTransformer.INSTANCE.transform(value);
        }
        if (byte[].class.isAssignableFrom(type)) {
            return (X)(Object)ToBytesTransformer.INSTANCE.transform(value);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> UUID wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof UUID) {
            return PassThroughTransformer.INSTANCE.parse(value);
        }
        if (value instanceof String) {
            return ToStringTransformer.INSTANCE.parse(value);
        }
        if (value instanceof byte[]) {
            return ToBytesTransformer.INSTANCE.parse(value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new UUIDJavaType();
    }
    
    public static class PassThroughTransformer implements ValueTransformer
    {
        public static final PassThroughTransformer INSTANCE;
        
        @Override
        public UUID transform(final UUID uuid) {
            return uuid;
        }
        
        @Override
        public UUID parse(final Object value) {
            return (UUID)value;
        }
        
        static {
            INSTANCE = new PassThroughTransformer();
        }
    }
    
    public static class ToStringTransformer implements ValueTransformer
    {
        public static final ToStringTransformer INSTANCE;
        
        @Override
        public String transform(final UUID uuid) {
            return uuid.toString();
        }
        
        @Override
        public UUID parse(final Object value) {
            return UUID.fromString((String)value);
        }
        
        static {
            INSTANCE = new ToStringTransformer();
        }
    }
    
    public static class NoDashesStringTransformer implements ValueTransformer
    {
        public static final NoDashesStringTransformer INSTANCE;
        
        @Override
        public String transform(final UUID uuid) {
            final String stringForm = ToStringTransformer.INSTANCE.transform(uuid);
            return stringForm.substring(0, 8) + stringForm.substring(9, 13) + stringForm.substring(14, 18) + stringForm.substring(19, 23) + stringForm.substring(24);
        }
        
        @Override
        public UUID parse(final Object value) {
            final String stringValue = (String)value;
            final String uuidString = stringValue.substring(0, 8) + "-" + stringValue.substring(8, 12) + "-" + stringValue.substring(12, 16) + "-" + stringValue.substring(16, 20) + "-" + stringValue.substring(20);
            return UUID.fromString(uuidString);
        }
        
        static {
            INSTANCE = new NoDashesStringTransformer();
        }
    }
    
    public static class ToBytesTransformer implements ValueTransformer
    {
        public static final ToBytesTransformer INSTANCE;
        
        @Override
        public byte[] transform(final UUID uuid) {
            final byte[] bytes = new byte[16];
            BytesHelper.fromLong(uuid.getMostSignificantBits(), bytes, 0);
            BytesHelper.fromLong(uuid.getLeastSignificantBits(), bytes, 8);
            return bytes;
        }
        
        @Override
        public UUID parse(final Object value) {
            final byte[] bytea = (byte[])value;
            return new UUID(BytesHelper.asLong(bytea, 0), BytesHelper.asLong(bytea, 8));
        }
        
        static {
            INSTANCE = new ToBytesTransformer();
        }
    }
    
    public interface ValueTransformer
    {
        Serializable transform(final UUID p0);
        
        UUID parse(final Object p0);
    }
}
