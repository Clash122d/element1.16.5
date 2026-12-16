// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public abstract class BasicJdbcLiteralFormatter<T> extends AbstractJdbcLiteralFormatter<T>
{
    public BasicJdbcLiteralFormatter(final JavaType<T> javaType) {
        super(javaType);
    }
    
    protected <X> X unwrap(final Object value, final Class<X> unwrapType, final WrapperOptions wrapperOptions) {
        assert value != null;
        if (unwrapType.isInstance(value)) {
            return (X)value;
        }
        if (this.getJavaType().isInstance(value)) {
            return this.getJavaType().unwrap(value, unwrapType, wrapperOptions);
        }
        final T coerce = this.getJavaType().coerce(value, wrapperOptions.getSession());
        if (unwrapType.isInstance(coerce)) {
            return (X)coerce;
        }
        return this.getJavaType().unwrap(coerce, unwrapType, wrapperOptions);
    }
}
