// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPolymorphicRootDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCteJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmJoinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.DotIdentifierConsumer;

public class QualifiedJoinPathConsumer implements DotIdentifierConsumer
{
    private static final Logger log;
    private final SqmCreationState creationState;
    private final SqmRoot<?> sqmRoot;
    private final SqmJoinType joinType;
    private final boolean fetch;
    private final String alias;
    private ConsumerDelegate delegate;
    private boolean nested;
    
    public QualifiedJoinPathConsumer(final SqmRoot<?> sqmRoot, final SqmJoinType joinType, final boolean fetch, final String alias, final SqmCreationState creationState) {
        this.sqmRoot = sqmRoot;
        this.joinType = joinType;
        this.fetch = fetch;
        this.alias = alias;
        this.creationState = creationState;
    }
    
    public QualifiedJoinPathConsumer(final SqmFrom<?, ?> sqmFrom, final SqmJoinType joinType, final boolean fetch, final String alias, final SqmCreationState creationState) {
        this.sqmRoot = null;
        this.joinType = joinType;
        this.fetch = fetch;
        this.alias = alias;
        this.creationState = creationState;
        this.delegate = new AttributeJoinDelegate(sqmFrom, joinType, fetch, alias, creationState);
    }
    
    public boolean isNested() {
        return this.nested;
    }
    
    public void setNested(final boolean nested) {
        this.nested = nested;
    }
    
    @Override
    public SemanticPathPart getConsumedPart() {
        return this.delegate.getConsumedPart();
    }
    
    @Override
    public void consumeIdentifier(final String identifier, final boolean isBase, final boolean isTerminal) {
        if (isBase && this.delegate == null) {
            this.delegate = this.resolveBase(identifier, !this.nested && isTerminal);
        }
        else {
            assert this.delegate != null;
            this.delegate.consumeIdentifier(identifier, !this.nested && isTerminal, !this.nested || !isTerminal);
        }
    }
    
    @Override
    public void consumeTreat(final String entityName, final boolean isTerminal) {
        assert this.delegate != null;
        this.delegate.consumeTreat(entityName, isTerminal);
    }
    
    private ConsumerDelegate resolveBase(final String identifier, final boolean isTerminal) {
        final SqmCreationProcessingState processingState = this.creationState.getCurrentProcessingState();
        final SqmPathRegistry pathRegistry = processingState.getPathRegistry();
        final SqmFrom<?, Object> pathRootByAlias = pathRegistry.findFromByAlias(identifier, true);
        if (pathRootByAlias != null) {
            return this.resolveAlias(identifier, isTerminal, pathRootByAlias);
        }
        final SqmFrom<?, ?> exposingPathRoot = pathRegistry.findFromExposing(identifier);
        if (exposingPathRoot != null) {
            return this.resolveExposed(identifier, isTerminal, exposingPathRoot);
        }
        return this.resolveEntityName(identifier, isTerminal);
    }
    
    private ExpectingEntityJoinDelegate resolveEntityName(final String identifier, final boolean isTerminal) {
        return new ExpectingEntityJoinDelegate(identifier, isTerminal, this.sqmRoot, this.joinType, this.alias, this.fetch, this.creationState);
    }
    
    private AttributeJoinDelegate resolveExposed(final String identifier, final boolean isTerminal, final SqmFrom<?, ?> pathRoot) {
        return new AttributeJoinDelegate(createJoin(pathRoot, identifier, this.joinType, this.alias, this.fetch, isTerminal, true, this.creationState), this.joinType, this.fetch, this.alias, this.creationState);
    }
    
    private AttributeJoinDelegate resolveAlias(final String identifier, final boolean isTerminal, final SqmFrom<?, Object> pathRootByAlias) {
        if (isTerminal) {
            throw new SemanticException("Cannot join to root entity '" + identifier);
        }
        return new AttributeJoinDelegate(pathRootByAlias, this.joinType, this.fetch, this.alias, this.creationState);
    }
    
    private static <U> SqmFrom<?, ?> createJoin(final SqmFrom<?, U> lhs, final String name, final SqmJoinType joinType, final String alias, final boolean fetch, final boolean isTerminal, final boolean allowReuse, final SqmCreationState creationState) {
        final SqmPathSource<?> subPathSource = lhs.getResolvedModel().getSubPathSource(name, creationState.getCreationContext().getJpaMetamodel());
        if (allowReuse) {
            if (!isTerminal) {
                for (final SqmJoin<?, ?> sqmJoin : lhs.getSqmJoins()) {
                    if (sqmJoin.getAlias() == null && sqmJoin.getModel() == subPathSource) {
                        return sqmJoin;
                    }
                }
            }
            else if (fetch) {
                final SqmAttributeJoin<U, ?> compatibleFetchJoin = SqmUtil.findCompatibleFetchJoin(lhs, subPathSource, joinType);
                if (compatibleFetchJoin != null) {
                    if (alias != null) {
                        throw new IllegalStateException("Cannot fetch the same association twice with a different alias");
                    }
                    return compatibleFetchJoin;
                }
            }
        }
        final SqmJoinable<U, ?> joinSource = (SqmJoinable)subPathSource;
        return createJoin(lhs, joinType, alias, fetch, isTerminal, allowReuse, creationState, joinSource);
    }
    
    private static <U, V> SqmFrom<?, ?> createJoin(final SqmFrom<?, U> lhs, final SqmJoinType joinType, final String alias, final boolean fetch, final boolean isTerminal, final boolean allowReuse, final SqmCreationState creationState, final SqmJoinable<U, V> joinSource) {
        final SqmJoin<U, V> join = joinSource.createSqmJoin(lhs, joinType, isTerminal ? alias : (allowReuse ? "{implicit}" : null), isTerminal && fetch, creationState);
        lhs.addSqmJoin(join);
        creationState.getCurrentProcessingState().getPathRegistry().register(join);
        return join;
    }
    
    static {
        log = Logger.getLogger(QualifiedJoinPathConsumer.class);
    }
    
    private static class AttributeJoinDelegate implements ConsumerDelegate
    {
        private final SqmCreationState creationState;
        private final SqmJoinType joinType;
        private final boolean fetch;
        private final String alias;
        private SqmFrom<?, ?> currentPath;
        
        private AttributeJoinDelegate(final SqmFrom<?, ?> base, final SqmJoinType joinType, final boolean fetch, final String alias, final SqmCreationState creationState) {
            this.joinType = joinType;
            this.fetch = fetch;
            this.alias = alias;
            this.creationState = creationState;
            this.currentPath = base;
        }
        
        @Override
        public void consumeIdentifier(final String identifier, final boolean isTerminal, final boolean allowReuse) {
            this.currentPath = QualifiedJoinPathConsumer.createJoin(this.currentPath, identifier, this.joinType, this.alias, this.fetch, isTerminal, allowReuse, this.creationState);
        }
        
        @Override
        public void consumeTreat(final String typeName, final boolean isTerminal) {
            if (isTerminal) {
                this.currentPath = (this.fetch ? ((SqmAttributeJoin)this.currentPath).treatAs(this.treatTarget(typeName), this.alias, true) : this.currentPath.treatAs(this.treatTarget(typeName), this.alias));
            }
            else {
                this.currentPath = this.currentPath.treatAs(this.treatTarget(typeName));
            }
            this.creationState.getCurrentProcessingState().getPathRegistry().register(this.currentPath);
        }
        
        private <T> Class<T> treatTarget(final String typeName) {
            final ManagedDomainType<T> managedType = this.creationState.getCreationContext().getJpaMetamodel().managedType(typeName);
            return managedType.getJavaType();
        }
        
        @Override
        public SemanticPathPart getConsumedPart() {
            return this.currentPath;
        }
    }
    
    private static class ExpectingEntityJoinDelegate implements ConsumerDelegate
    {
        private final SqmCreationState creationState;
        private final SqmRoot<?> sqmRoot;
        private final SqmJoinType joinType;
        private final boolean fetch;
        private final String alias;
        private final StringBuilder path;
        private SqmPath<?> join;
        
        public ExpectingEntityJoinDelegate(final String identifier, final boolean isTerminal, final SqmRoot<?> sqmRoot, final SqmJoinType joinType, final String alias, final boolean fetch, final SqmCreationState creationState) {
            this.path = new StringBuilder();
            this.creationState = creationState;
            this.sqmRoot = sqmRoot;
            this.joinType = joinType;
            this.fetch = fetch;
            this.alias = alias;
            this.consumeIdentifier(identifier, isTerminal, true);
        }
        
        @Override
        public void consumeIdentifier(final String identifier, final boolean isTerminal, final boolean allowReuse) {
            if (this.path.length() != 0) {
                this.path.append('.');
            }
            this.path.append(identifier);
            if (isTerminal) {
                final String fullPath = this.path.toString();
                final EntityDomainType<?> joinedEntityType = this.creationState.getCreationContext().getJpaMetamodel().getHqlEntityReference(fullPath);
                if (joinedEntityType == null) {
                    final SqmCteStatement<?> cteStatement = this.creationState.findCteStatement(fullPath);
                    if (cteStatement != null) {
                        this.join = new SqmCteJoin<Object>(cteStatement, this.alias, this.joinType, this.sqmRoot);
                        this.creationState.getCurrentProcessingState().getPathRegistry().register(this.join);
                        return;
                    }
                    throw new PathException("Could not resolve join path '" + fullPath);
                }
                else {
                    assert !(joinedEntityType instanceof SqmPolymorphicRootDescriptor);
                    if (this.fetch) {
                        QualifiedJoinPathConsumer.log.debugf("Ignoring fetch on entity join : %s(%s)", joinedEntityType.getHibernateEntityName(), this.alias);
                    }
                    this.join = new SqmEntityJoin<Object>(joinedEntityType, this.alias, this.joinType, this.sqmRoot);
                    this.creationState.getCurrentProcessingState().getPathRegistry().register(this.join);
                }
            }
        }
        
        @Override
        public void consumeTreat(final String typeName, final boolean isTerminal) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public SemanticPathPart getConsumedPart() {
            return this.join;
        }
    }
    
    private interface ConsumerDelegate
    {
        void consumeIdentifier(final String p0, final boolean p1, final boolean p2);
        
        void consumeTreat(final String p0, final boolean p1);
        
        SemanticPathPart getConsumedPart();
    }
}
