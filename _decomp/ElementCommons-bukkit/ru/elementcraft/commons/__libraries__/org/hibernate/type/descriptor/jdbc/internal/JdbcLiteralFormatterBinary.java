// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.BasicJdbcLiteralFormatter;

public class JdbcLiteralFormatterBinary<T> extends BasicJdbcLiteralFormatter<T>
{
    public JdbcLiteralFormatterBinary(final JavaType<T> javaType) {
        super(javaType);
    }
    
    @Override
    public void appendJdbcLiteral(final SqlAppender appender, final Object value, final Dialect dialect, final WrapperOptions wrapperOptions) {
        dialect.appendBinaryLiteral(appender, this.unwrap(value, byte[].class, wrapperOptions));
    }
}
