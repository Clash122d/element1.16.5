// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.BasicJdbcLiteralFormatter;

public class JdbcLiteralFormatterArray<T> extends BasicJdbcLiteralFormatter<T>
{
    private final JdbcLiteralFormatter<Object> elementFormatter;
    
    public JdbcLiteralFormatterArray(final JavaType<T> javaType, final JdbcLiteralFormatter<?> elementFormatter) {
        super(javaType);
        this.elementFormatter = (JdbcLiteralFormatter<Object>)elementFormatter;
    }
    
    @Override
    public void appendJdbcLiteral(final SqlAppender appender, final Object value, final Dialect dialect, final WrapperOptions wrapperOptions) {
        dialect.appendArrayLiteral(appender, this.unwrap(value, Object[].class, wrapperOptions), this.elementFormatter, wrapperOptions);
    }
}
