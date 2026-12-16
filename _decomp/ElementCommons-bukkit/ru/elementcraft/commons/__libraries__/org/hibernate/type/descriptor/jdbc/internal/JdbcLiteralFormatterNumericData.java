// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.BasicJdbcLiteralFormatter;

public class JdbcLiteralFormatterNumericData<T> extends BasicJdbcLiteralFormatter<T>
{
    private final Class<? extends Number> unwrapJavaType;
    
    public JdbcLiteralFormatterNumericData(final JavaType<T> javaType, final Class<? extends Number> unwrapJavaType) {
        super(javaType);
        this.unwrapJavaType = unwrapJavaType;
    }
    
    @Override
    public void appendJdbcLiteral(final SqlAppender appender, final Object value, final Dialect dialect, final WrapperOptions wrapperOptions) {
        appender.appendSql(this.unwrap(value, this.unwrapJavaType, wrapperOptions).toString());
    }
}
