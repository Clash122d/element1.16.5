// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.AbstractJavaTimeJdbcType;

public class ZonedDateTimeJdbcType extends AbstractJavaTimeJdbcType<ZonedDateTime>
{
    public static ZonedDateTimeJdbcType INSTANCE;
    
    public ZonedDateTimeJdbcType() {
        super(ZonedDateTime.class);
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 3014;
    }
    
    @Override
    public int getDdlTypeCode() {
        return 2014;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterTemporal<T>(javaType, TemporalType.TIMESTAMP);
    }
    
    static {
        ZonedDateTimeJdbcType.INSTANCE = new ZonedDateTimeJdbcType();
    }
}
