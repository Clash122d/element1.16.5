// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypedExpressible;

public interface ValueMapping extends MappingModelExpressible, JavaTypedExpressible
{
    MappingType getMappedType();
    
    default JavaType<?> getExpressibleJavaType() {
        return this.getMappedType().getMappedJavaType();
    }
    
    default <X> X treatAs(final Class<X> targetType) {
        if (targetType.isInstance(this)) {
            return (X)this;
        }
        throw new IllegalArgumentException(String.format(Locale.ROOT, "`%s` cannot be treated as `%s`", this.getClass().getName(), targetType.getName()));
    }
}
