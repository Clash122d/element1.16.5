// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBasicValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.PathHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;

@Incubating
public class AnonymousTupleSimpleSqmPathSource<J> implements SqmPathSource<J>
{
    private final String localPathName;
    private final DomainType<J> domainType;
    private final Bindable.BindableType jpaBindableType;
    
    public AnonymousTupleSimpleSqmPathSource(final String localPathName, final DomainType<J> domainType, final Bindable.BindableType jpaBindableType) {
        this.localPathName = localPathName;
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
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        throw new IllegalStateException("Basic paths cannot be dereferenced");
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return new SqmBasicValuedSimplePath<J>(PathHelper.append(lhs, this, intermediatePathSource), this, lhs, lhs.nodeBuilder());
    }
}
