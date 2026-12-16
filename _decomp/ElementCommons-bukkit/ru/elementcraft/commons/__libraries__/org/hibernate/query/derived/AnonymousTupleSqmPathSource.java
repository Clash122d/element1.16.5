// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEmbeddedValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBasicValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.PathHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;

@Incubating
public class AnonymousTupleSqmPathSource<J> implements SqmPathSource<J>
{
    private final String localPathName;
    private final SqmPath<J> path;
    
    public AnonymousTupleSqmPathSource(final String localPathName, final SqmPath<J> path) {
        this.localPathName = localPathName;
        this.path = path;
    }
    
    @Override
    public Class<J> getBindableJavaType() {
        return this.path.getNodeJavaType().getJavaTypeClass();
    }
    
    @Override
    public String getPathName() {
        return this.localPathName;
    }
    
    @Override
    public DomainType<J> getSqmPathType() {
        return this.path.getNodeType().getSqmPathType();
    }
    
    @Override
    public Bindable.BindableType getBindableType() {
        return this.path.getNodeType().getBindableType();
    }
    
    @Override
    public JavaType<J> getExpressibleJavaType() {
        return this.path.getNodeJavaType();
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        return this.path.getNodeType().findSubPathSource(name);
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        final DomainType<?> domainType = this.path.getNodeType().getSqmPathType();
        if (domainType instanceof BasicDomainType) {
            return new SqmBasicValuedSimplePath<J>(PathHelper.append(lhs, this, intermediatePathSource), this, lhs, lhs.nodeBuilder());
        }
        if (domainType instanceof EmbeddableDomainType) {
            return new SqmEmbeddedValuedSimplePath<J>(PathHelper.append(lhs, this, intermediatePathSource), this, lhs, lhs.nodeBuilder());
        }
        if (domainType instanceof EntityDomainType) {
            return new SqmEntityValuedSimplePath<J>(PathHelper.append(lhs, this, intermediatePathSource), this, lhs, lhs.nodeBuilder());
        }
        throw new UnsupportedOperationException("Unsupported path source: " + domainType);
    }
}
