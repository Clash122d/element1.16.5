// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.BasicJdbcLiteralFormatter;

public class JdbcLiteralFormatterBoolean<T> extends BasicJdbcLiteralFormatter<T>
{
    public JdbcLiteralFormatterBoolean(final JavaType<T> javaType) {
        super(javaType);
    }
    
    @Override
    public void appendJdbcLiteral(final SqlAppender appender, final Object value, final Dialect dialect, final WrapperOptions wrapperOptions) {
        dialect.appendBooleanValueString(appender, this.unwrap(value, Boolean.class, wrapperOptions));
    }
}
