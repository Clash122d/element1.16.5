// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;

public abstract class AbstractDiscriminatorSqmPathSource<D> extends AbstractSqmPathSource<D> implements ReturnableType<D>
{
    public AbstractDiscriminatorSqmPathSource(final DomainType<D> domainType) {
        super("{discriminator}", null, domainType, Bindable.BindableType.SINGULAR_ATTRIBUTE);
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
    public DomainType<D> getSqmType() {
        return this;
    }
}
