// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.BasicJdbcLiteralFormatter;

public class JdbcLiteralFormatterCharacterData<T> extends BasicJdbcLiteralFormatter<T>
{
    public static final String NATIONALIZED_PREFIX = "N";
    private final boolean isNationalized;
    
    public JdbcLiteralFormatterCharacterData(final JavaType<T> javaType) {
        this(javaType, false);
    }
    
    public JdbcLiteralFormatterCharacterData(final JavaType<T> javaType, final boolean isNationalized) {
        super(javaType);
        this.isNationalized = isNationalized;
    }
    
    @Override
    public void appendJdbcLiteral(final SqlAppender appender, final Object value, final Dialect dialect, final WrapperOptions wrapperOptions) {
        final String literalValue = this.unwrap(value, String.class, wrapperOptions);
        if (this.isNationalized) {
            appender.appendSql("N");
        }
        dialect.appendLiteral(appender, literalValue);
    }
}
