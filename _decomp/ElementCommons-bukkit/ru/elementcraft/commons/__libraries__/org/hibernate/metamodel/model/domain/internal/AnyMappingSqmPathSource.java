// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmAnyValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AnyMappingDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;

public class AnyMappingSqmPathSource<J> extends AbstractSqmPathSource<J>
{
    private final SqmPathSource<?> keyPathSource;
    private final AnyDiscriminatorSqmPathSource<?> discriminatorPathSource;
    
    public AnyMappingSqmPathSource(final String localPathName, final SqmPathSource<J> pathModel, final AnyMappingDomainType<J> domainType, final Bindable.BindableType jpaBindableType) {
        super(localPathName, pathModel, domainType, jpaBindableType);
        this.keyPathSource = new BasicSqmPathSource<Object>("{key}", null, (BasicDomainType)domainType.getKeyType(), domainType.getKeyType().getExpressibleJavaType(), Bindable.BindableType.SINGULAR_ATTRIBUTE, false);
        this.discriminatorPathSource = new AnyDiscriminatorSqmPathSource<Object>(localPathName, null, domainType.getDiscriminatorType(), jpaBindableType);
    }
    
    @Override
    public AnyMappingDomainType<J> getSqmPathType() {
        return (AnyMappingDomainType)super.getSqmPathType();
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        switch (name) {
            case "id":
            case "{key}": {
                return this.keyPathSource;
            }
            case "class":
            case "{discriminator}": {
                return this.discriminatorPathSource;
            }
            default: {
                throw new UnsupportedMappingException("Only the key and discriminator parts of an '@Any' mapping may be dereferenced");
            }
        }
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return new SqmAnyValuedSimplePath<J>(PathHelper.append(lhs, this, intermediatePathSource), this.pathModel, lhs, lhs.nodeBuilder());
    }
}
