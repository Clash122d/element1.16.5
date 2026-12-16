// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;

public abstract class AbstractJdbcLiteralFormatter<T> implements JdbcLiteralFormatter<T>
{
    private final JavaType<T> javaType;
    
    public AbstractJdbcLiteralFormatter(final JavaType<T> javaType) {
        this.javaType = javaType;
    }
    
    protected JavaType<T> getJavaType() {
        return this.javaType;
    }
}
