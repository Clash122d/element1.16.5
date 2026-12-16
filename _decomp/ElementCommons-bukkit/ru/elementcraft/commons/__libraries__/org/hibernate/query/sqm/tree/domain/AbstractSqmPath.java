// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.TreatedNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import java.util.HashMap;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.AbstractSqmExpression;

public abstract class AbstractSqmPath<T> extends AbstractSqmExpression<T> implements SqmPath<T>
{
    private final NavigablePath navigablePath;
    private final SqmPath<?> lhs;
    private Map<String, SqmPath<?>> reusablePaths;
    
    protected AbstractSqmPath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final NodeBuilder nodeBuilder) {
        super(referencedPathSource, nodeBuilder);
        this.navigablePath = navigablePath;
        this.lhs = lhs;
    }
    
    protected void copyTo(final AbstractSqmPath<T> target, final SqmCopyContext context) {
        assert this.navigablePathsMatch(target);
        super.copyTo(target, context);
    }
    
    private boolean navigablePathsMatch(final AbstractSqmPath<T> target) {
        final SqmPath<?> lhs = (this.getLhs() != null) ? this.getLhs() : this.findRoot();
        final SqmPath<?> targetLhs = (target.getLhs() != null) ? target.getLhs() : target.findRoot();
        return lhs == null || lhs.getNavigablePath() == targetLhs.getNavigablePath() || this.getRoot(lhs).getNodeType() instanceof SqmPolymorphicRootDescriptor;
    }
    
    private SqmPath<?> getRoot(final SqmPath<?> lhs) {
        return (lhs.getLhs() == null) ? lhs : this.getRoot(lhs.getLhs());
    }
    
    @Override
    public SqmPathSource<T> getNodeType() {
        return NullnessUtil.castNonNull(super.getNodeType());
    }
    
    @Override
    public SqmPathSource<T> getReferencedPathSource() {
        return NullnessUtil.castNonNull(super.getNodeType());
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public SqmPath<?> getLhs() {
        return this.lhs;
    }
    
    @Override
    public List<SqmPath<?>> getReusablePaths() {
        if (this.reusablePaths == null) {
            return Collections.emptyList();
        }
        return new ArrayList<SqmPath<?>>(this.reusablePaths.values());
    }
    
    @Override
    public void visitReusablePaths(final Consumer<SqmPath<?>> consumer) {
        if (this.reusablePaths != null) {
            this.reusablePaths.values().forEach(consumer);
        }
    }
    
    @Override
    public void registerReusablePath(final SqmPath<?> path) {
        assert path.getLhs() == this;
        if (this.reusablePaths == null) {
            this.reusablePaths = new HashMap<String, SqmPath<?>>();
        }
        final String relativeName = path.getNavigablePath().getLocalName();
        final SqmPath<?> previous = this.reusablePaths.put(relativeName, path);
        if (previous != null && previous != path) {
            throw new IllegalStateException("Implicit-join path registration unexpectedly overrode previous registration - " + relativeName);
        }
    }
    
    @Override
    public SqmPath<?> getReusablePath(final String name) {
        if (this.reusablePaths == null) {
            return null;
        }
        return this.reusablePaths.get(name);
    }
    
    @Override
    public String getExplicitAlias() {
        return this.getAlias();
    }
    
    @Override
    public void setExplicitAlias(final String explicitAlias) {
        this.setAlias(explicitAlias);
    }
    
    @Override
    public SqmPathSource<T> getModel() {
        return this.getReferencedPathSource();
    }
    
    @Override
    public SqmPathSource<?> getResolvedModel() {
        final SqmPathSource<T> pathSource = this.getReferencedPathSource();
        final DomainType<?> lhsType;
        if (pathSource.isGeneric() && (lhsType = this.getLhs().getResolvedModel().getSqmPathType()) instanceof ManagedDomainType) {
            final PersistentAttribute<?, ?> concreteAttribute = ((ManagedDomainType)lhsType).findConcreteGenericAttribute(pathSource.getPathName());
            if (concreteAttribute != null) {
                return (SqmPathSource)concreteAttribute;
            }
        }
        return this.getModel();
    }
    
    @Override
    public SqmExpressible<T> getExpressible() {
        return (SqmExpressible<T>)this.getResolvedModel();
    }
    
    @Override
    public SqmExpression<Class<? extends T>> type() {
        final SqmPathSource<T> referencedPathSource = this.getReferencedPathSource();
        final SqmPathSource<?> subPathSource = referencedPathSource.findSubPathSource("{discriminator}");
        if (subPathSource == null) {
            return new SqmLiteral<Class<? extends T>>(referencedPathSource.getBindableJavaType(), this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(Class.class), this.nodeBuilder());
        }
        return (SqmExpression<Class<? extends T>>)this.resolvePath("{discriminator}", subPathSource);
    }
    
    @Override
    public SqmPath<?> get(final String attributeName) {
        final SqmPathSource<?> subNavigable = this.getResolvedModel().getSubPathSource(attributeName, this.nodeBuilder().getSessionFactory().getJpaMetamodel());
        return this.resolvePath(attributeName, subNavigable);
    }
    
    protected <X> SqmPath<X> resolvePath(final PersistentAttribute<?, X> attribute) {
        return this.resolvePath(attribute.getName(), (SqmPathSource<X>)(SqmPathSource)attribute);
    }
    
    protected <X> SqmPath<X> resolvePath(final String attributeName, final SqmPathSource<X> pathSource) {
        if (this.reusablePaths == null) {
            this.reusablePaths = new HashMap<String, SqmPath<?>>();
            final SqmPath<X> path = pathSource.createSqmPath(this, this.getResolvedModel().getIntermediatePathSource(pathSource));
            this.reusablePaths.put(attributeName, path);
            return path;
        }
        return (SqmPath)this.reusablePaths.computeIfAbsent(attributeName, name -> pathSource.createSqmPath(this, this.getResolvedModel().getIntermediatePathSource(pathSource)));
    }
    
    protected <S extends T> SqmTreatedPath<T, S> getTreatedPath(final ManagedDomainType<S> treatTarget) {
        final NavigablePath treat = this.getNavigablePath().treatAs(treatTarget.getTypeName());
        SqmTreatedPath<T, S> path = (SqmTreatedPath)this.getLhs().getReusablePath(treat.getLocalName());
        if (path == null) {
            if (treatTarget instanceof EntityDomainType) {
                path = new SqmTreatedEntityValuedSimplePath<T, S>(this, (EntityDomainType)treatTarget, this.nodeBuilder());
            }
            else {
                path = new SqmTreatedEmbeddedValuedSimplePath<T, S>(this, (EmbeddableDomainType)treatTarget);
            }
            this.getLhs().registerReusablePath(path);
        }
        return path;
    }
    
    protected NavigablePath getNavigablePathCopy(final SqmPath<?> parent) {
        final NavigablePath realParentPath = this.getRealParentPath(NullnessUtil.castNonNull(this.navigablePath.getRealParent()), parent.getNavigablePath());
        if (realParentPath != null) {
            return realParentPath.append(this.navigablePath.getLocalName(), this.navigablePath.getAlias());
        }
        return this.navigablePath;
    }
    
    private NavigablePath getRealParentPath(final NavigablePath realParent, NavigablePath parent) {
        if (parent == realParent) {
            return null;
        }
        if (realParent instanceof EntityIdentifierNavigablePath) {
            parent = this.getRealParentPath(NullnessUtil.castNonNull(realParent.getRealParent()), parent);
            if (parent != null) {
                parent = new EntityIdentifierNavigablePath(parent, ((EntityIdentifierNavigablePath)realParent).getIdentifierAttributeName());
            }
        }
        else if (realParent.getAlias() == null && realParent instanceof TreatedNavigablePath) {
            parent = this.getRealParentPath(NullnessUtil.castNonNull(realParent.getRealParent()), parent);
            if (parent != null) {
                parent = parent.treatAs(realParent.getLocalName().substring(1));
            }
        }
        else if (CollectionPart.Nature.fromNameExact(realParent.getLocalName()) != null) {
            if (parent == realParent.getRealParent()) {
                return null;
            }
            parent = parent.append(realParent.getLocalName());
        }
        return parent;
    }
    
    @Override
    public <Y> SqmPath<Y> get(final SingularAttribute<? super T, Y> jpaAttribute) {
        return this.resolvePath((PersistentAttribute<?, Y>)(PersistentAttribute)jpaAttribute);
    }
    
    @Override
    public <E, C extends Collection<E>> SqmPath<C> get(final PluralAttribute<T, C, E> attribute) {
        return this.resolvePath((PersistentAttribute<?, C>)(PersistentAttribute)attribute);
    }
    
    @Override
    public <K, V, M extends Map<K, V>> SqmPath<M> get(final MapAttribute<T, K, V> map) {
        return this.resolvePath((PersistentAttribute<?, M>)(PersistentAttribute)map);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.navigablePath;
    }
}
