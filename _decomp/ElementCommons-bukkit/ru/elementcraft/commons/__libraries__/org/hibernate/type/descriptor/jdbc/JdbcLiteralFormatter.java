// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StringBuilderSqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.io.Serializable;

@FunctionalInterface
public interface JdbcLiteralFormatter<T> extends Serializable
{
    default String toJdbcLiteral(final T value, final Dialect dialect, final WrapperOptions wrapperOptions) {
        final StringBuilder sb = new StringBuilder();
        this.appendJdbcLiteral(new StringBuilderSqlAppender(sb), value, dialect, wrapperOptions);
        return sb.toString();
    }
    
    void appendJdbcLiteral(final SqlAppender p0, final T p1, final Dialect p2, final WrapperOptions p3);
}
