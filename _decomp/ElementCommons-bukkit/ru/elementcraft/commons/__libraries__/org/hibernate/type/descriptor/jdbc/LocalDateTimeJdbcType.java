// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.AbstractJavaTimeJdbcType;

public class LocalDateTimeJdbcType extends AbstractJavaTimeJdbcType<LocalDateTime>
{
    public static LocalDateTimeJdbcType INSTANCE;
    
    public LocalDateTimeJdbcType() {
        super(LocalDateTime.class);
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 3009;
    }
    
    @Override
    public int getDdlTypeCode() {
        return 93;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterTemporal<T>(javaType, TemporalType.TIMESTAMP);
    }
    
    static {
        LocalDateTimeJdbcType.INSTANCE = new LocalDateTimeJdbcType();
    }
}
