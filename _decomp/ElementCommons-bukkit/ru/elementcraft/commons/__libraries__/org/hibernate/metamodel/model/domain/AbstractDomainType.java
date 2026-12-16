// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public abstract class AbstractDomainType<J> implements SimpleDomainType<J>
{
    private final JavaType<J> javaType;
    
    public AbstractDomainType(final JavaType<J> javaType) {
        this.javaType = javaType;
    }
    
    @Override
    public JavaType<J> getExpressibleJavaType() {
        return this.javaType;
    }
    
    @Override
    public Class<J> getJavaType() {
        return this.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public Class<J> getBindableJavaType() {
        return this.getJavaType();
    }
}
