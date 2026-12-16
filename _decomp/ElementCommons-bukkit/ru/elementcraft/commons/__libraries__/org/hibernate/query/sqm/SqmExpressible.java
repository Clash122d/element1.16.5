// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;

public interface SqmExpressible<J> extends BindableType<J>
{
    JavaType<J> getExpressibleJavaType();
    
    default JavaType<?> getRelationalJavaType() {
        return this.getExpressibleJavaType();
    }
    
    default boolean isInstance(final J value) {
        return this.getExpressibleJavaType().isInstance(value);
    }
    
    default SqmExpressible<J> resolveExpressible(final SessionFactoryImplementor sessionFactory) {
        return this;
    }
    
    default String getTypeName() {
        final JavaType<J> expressibleJavaType = this.getExpressibleJavaType();
        return (expressibleJavaType == null) ? "unknown" : expressibleJavaType.getTypeName();
    }
    
    DomainType<J> getSqmType();
}
