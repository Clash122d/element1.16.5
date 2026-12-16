// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.time.OffsetDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.AbstractJavaTimeJdbcType;

public class OffsetDateTimeJdbcType extends AbstractJavaTimeJdbcType<OffsetDateTime>
{
    public static OffsetDateTimeJdbcType INSTANCE;
    
    public OffsetDateTimeJdbcType() {
        super(OffsetDateTime.class);
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 3012;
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
        OffsetDateTimeJdbcType.INSTANCE = new OffsetDateTimeJdbcType();
    }
}
