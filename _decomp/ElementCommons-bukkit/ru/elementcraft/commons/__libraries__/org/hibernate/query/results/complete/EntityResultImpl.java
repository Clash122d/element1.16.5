// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntityInitializerImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntityAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResult;

public class EntityResultImpl implements EntityResult, InitializerProducer<EntityResultImpl>
{
    private final NavigablePath navigablePath;
    private final EntityValuedModelPart entityValuedModelPart;
    private final Fetch identifierFetch;
    private final BasicFetch<?> discriminatorFetch;
    private final ImmutableFetchList fetches;
    private final boolean hasJoinFetches;
    private final boolean containsCollectionFetches;
    private final String resultAlias;
    
    public EntityResultImpl(final NavigablePath navigablePath, final EntityValuedModelPart entityValuedModelPart, final String resultAlias, final LockMode lockMode, final Function<EntityResultImpl, BasicFetch<?>> discriminatorFetchBuilder, final DomainResultCreationState creationState) {
        this.navigablePath = navigablePath;
        this.entityValuedModelPart = entityValuedModelPart;
        this.resultAlias = resultAlias;
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        if (resultAlias != null) {
            sqlAstCreationState.registerLockMode(resultAlias, lockMode);
        }
        sqlAstCreationState.getFromClauseAccess().resolveTableGroup(navigablePath, np -> entityValuedModelPart.getEntityMappingType().getEntityPersister().createRootTableGroup(true, navigablePath, (String)null, (SqlAliasBase)null, () -> p -> {}, sqlAstCreationState));
        this.identifierFetch = creationState.visitIdentifierFetch(this);
        this.discriminatorFetch = discriminatorFetchBuilder.apply(this);
        this.fetches = creationState.visitFetches(this);
        this.hasJoinFetches = this.fetches.hasJoinFetches();
        this.containsCollectionFetches = this.fetches.containsCollectionFetches();
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public EntityValuedModelPart getReferencedMappingType() {
        return this.entityValuedModelPart;
    }
    
    @Override
    public EntityValuedModelPart getEntityValuedModelPart() {
        return this.entityValuedModelPart;
    }
    
    @Override
    public String getResultVariable() {
        return this.resultAlias;
    }
    
    @Override
    public ImmutableFetchList getFetches() {
        return this.fetches;
    }
    
    @Override
    public Fetch findFetch(final Fetchable fetchable) {
        return this.fetches.get(fetchable);
    }
    
    @Override
    public boolean hasJoinFetches() {
        return this.hasJoinFetches;
    }
    
    @Override
    public boolean containsCollectionFetches() {
        return this.containsCollectionFetches;
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        final EntityPersister entityPersister = this.entityValuedModelPart.getEntityMappingType().getEntityPersister();
        this.identifierFetch.collectValueIndexesToCache(valueIndexes);
        if (!entityPersister.useShallowQueryCacheLayout()) {
            if (this.discriminatorFetch != null) {
                this.discriminatorFetch.collectValueIndexesToCache(valueIndexes);
            }
            super.collectValueIndexesToCache(valueIndexes);
        }
        else if (entityPersister.storeDiscriminatorInShallowQueryCacheLayout() && this.discriminatorFetch != null) {
            this.discriminatorFetch.collectValueIndexesToCache(valueIndexes);
        }
    }
    
    @Override
    public DomainResultAssembler<?> createResultAssembler(final InitializerParent parent, final AssemblerCreationState creationState) {
        return new EntityAssembler(this.getResultJavaType(), creationState.resolveInitializer(this, parent, this).asEntityInitializer());
    }
    
    @Override
    public Initializer<?> createInitializer(final EntityResultImpl resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public Initializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EntityInitializerImpl(this, this.resultAlias, this.identifierFetch, this.discriminatorFetch, null, null, NotFoundAction.EXCEPTION, false, null, true, creationState);
    }
}
