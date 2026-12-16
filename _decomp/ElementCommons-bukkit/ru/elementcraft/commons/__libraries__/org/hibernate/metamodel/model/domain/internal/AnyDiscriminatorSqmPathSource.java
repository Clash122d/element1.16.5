// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;

public class AnyDiscriminatorSqmPathSource<D> extends AbstractSqmPathSource<D> implements ReturnableType<D>
{
    public AnyDiscriminatorSqmPathSource(final String localPathName, final SqmPathSource<D> pathModel, final SimpleDomainType<D> domainType, final Bindable.BindableType jpaBindableType) {
        super(localPathName, pathModel, domainType, jpaBindableType);
    }
    
    @Override
    public SqmPath<D> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        NavigablePath navigablePath;
        if (intermediatePathSource == null) {
            navigablePath = lhs.getNavigablePath();
        }
        else {
            navigablePath = lhs.getNavigablePath().append(intermediatePathSource.getPathName());
        }
        return new AnyDiscriminatorSqmPath<D>(navigablePath, this.pathModel, lhs, lhs.nodeBuilder());
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        throw new IllegalStateException("Entity discriminator cannot be de-referenced");
    }
    
    @Override
    public Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.BASIC;
    }
    
    @Override
    public Class<D> getJavaType() {
        return this.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public BasicType<D> getSqmPathType() {
        return (BasicType)super.getSqmPathType();
    }
    
    @Override
    public DomainType<D> getSqmType() {
        return this.getSqmPathType();
    }
    
    @Override
    public JavaType<D> getExpressibleJavaType() {
        return this.getSqmPathType().getExpressibleJavaType();
    }
}
