// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;

public abstract class AbstractSqmPathSource<J> implements SqmPathSource<J>
{
    private final String localPathName;
    protected final SqmPathSource<J> pathModel;
    private final DomainType<J> domainType;
    private final Bindable.BindableType jpaBindableType;
    
    public AbstractSqmPathSource(final String localPathName, final SqmPathSource<J> pathModel, final DomainType<J> domainType, final Bindable.BindableType jpaBindableType) {
        this.localPathName = localPathName;
        this.pathModel = ((pathModel == null) ? this : pathModel);
        this.domainType = domainType;
        this.jpaBindableType = jpaBindableType;
    }
    
    @Override
    public Class<J> getBindableJavaType() {
        return this.domainType.getBindableJavaType();
    }
    
    @Override
    public String getPathName() {
        return this.localPathName;
    }
    
    @Override
    public DomainType<J> getSqmPathType() {
        return this.domainType;
    }
    
    @Override
    public Bindable.BindableType getBindableType() {
        return this.jpaBindableType;
    }
    
    @Override
    public JavaType<J> getExpressibleJavaType() {
        return this.domainType.getExpressibleJavaType();
    }
}
