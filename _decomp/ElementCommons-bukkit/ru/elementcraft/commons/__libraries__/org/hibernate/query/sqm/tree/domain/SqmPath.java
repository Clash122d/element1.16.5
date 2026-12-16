// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ParsingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public interface SqmPath<T> extends SqmExpression<T>, SemanticPathPart, JpaPath<T>
{
    NavigablePath getNavigablePath();
    
    SqmPathSource<?> getReferencedPathSource();
    
    String getExplicitAlias();
    
    void setExplicitAlias(final String p0);
    
    default String resolveAlias() {
        final String explicitAlias = this.getExplicitAlias();
        if (explicitAlias != null) {
            return explicitAlias;
        }
        final String generatedAlias = "alias_" + System.identityHashCode(this);
        this.setExplicitAlias(generatedAlias);
        return generatedAlias;
    }
    
    SqmPath<?> getLhs();
    
    List<SqmPath<?>> getReusablePaths();
    
    void visitReusablePaths(final Consumer<SqmPath<?>> p0);
    
    void registerReusablePath(final SqmPath<?> p0);
    
    SqmPath<?> getReusablePath(final String p0);
    
    SqmPathSource<T> getNodeType();
    
    default void applyInferableType(final SqmExpressible<?> type) {
    }
    
    default JavaType<T> getJavaTypeDescriptor() {
        return this.getNodeType().getExpressibleJavaType();
    }
    
     <S extends T> SqmPath<S> treatAs(final Class<S> p0);
    
     <S extends T> SqmPath<S> treatAs(final EntityDomainType<S> p0);
    
    default SqmRoot<?> findRoot() {
        final SqmPath<?> lhs = this.getLhs();
        if (lhs != null) {
            return lhs.findRoot();
        }
        throw new ParsingException("Could not find root");
    }
    
    SqmPath<?> resolvePathPart(final String p0, final boolean p1, final SqmCreationState p2);
    
    default SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        throw new SemanticException("Index operator applied to non-plural path '" + this.getNavigablePath());
    }
    
    SqmPathSource<?> getResolvedModel();
    
     <Y> SqmPath<Y> get(final SingularAttribute<? super T, Y> p0);
    
     <E, C extends Collection<E>> SqmExpression<C> get(final PluralAttribute<T, C, E> p0);
    
     <K, V, M extends Map<K, V>> SqmExpression<M> get(final MapAttribute<T, K, V> p0);
    
    SqmExpression<Class<? extends T>> type();
    
     <Y> SqmPath<Y> get(final String p0);
    
    SqmPath<T> copy(final SqmCopyContext p0);
}
