// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.AbstractJavaTimeJdbcType;

public class InstantJdbcType extends AbstractJavaTimeJdbcType<Instant>
{
    public static final InstantJdbcType INSTANCE;
    
    public InstantJdbcType() {
        super(Instant.class);
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 3008;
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
        INSTANCE = new InstantJdbcType();
    }
}
