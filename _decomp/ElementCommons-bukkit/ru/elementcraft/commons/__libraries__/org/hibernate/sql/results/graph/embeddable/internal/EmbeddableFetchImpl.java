// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.Graph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AbstractFetchParent;

public class EmbeddableFetchImpl extends AbstractFetchParent implements EmbeddableResultGraphNode, Fetch, InitializerProducer<EmbeddableFetchImpl>
{
    private final FetchParent fetchParent;
    private final FetchTiming fetchTiming;
    private final TableGroup tableGroup;
    private final boolean hasTableGroup;
    private final EmbeddableMappingType fetchContainer;
    private final BasicFetch<?> discriminatorFetch;
    
    public EmbeddableFetchImpl(final NavigablePath navigablePath, final EmbeddableValuedFetchable embeddedPartDescriptor, final FetchParent fetchParent, final FetchTiming fetchTiming, final boolean hasTableGroup, final DomainResultCreationState creationState) {
        super(navigablePath);
        this.fetchContainer = embeddedPartDescriptor.getEmbeddableTypeDescriptor();
        this.fetchParent = fetchParent;
        this.fetchTiming = fetchTiming;
        this.hasTableGroup = hasTableGroup;
        this.tableGroup = creationState.getSqlAstCreationState().getFromClauseAccess().resolveTableGroup(this.getNavigablePath(), np -> {
            final TableGroup lhsTableGroup = creationState.getSqlAstCreationState().getFromClauseAccess().findTableGroup(fetchParent.getNavigablePath());
            final TableGroupJoin tableGroupJoin = this.getReferencedMappingContainer().createTableGroupJoin(this.getNavigablePath(), lhsTableGroup, null, null, SqlAstJoinType.INNER, true, false, creationState.getSqlAstCreationState());
            lhsTableGroup.addTableGroupJoin(tableGroupJoin);
            return tableGroupJoin.getJoinedGroup();
        });
        this.discriminatorFetch = creationState.visitEmbeddableDiscriminatorFetch(this, false);
        this.afterInitialize(this, creationState);
    }
    
    protected EmbeddableFetchImpl(final EmbeddableFetchImpl original) {
        super(original);
        this.fetchContainer = original.getFetchContainer();
        this.fetchParent = original.fetchParent;
        this.fetchTiming = original.fetchTiming;
        this.tableGroup = original.tableGroup;
        this.hasTableGroup = original.hasTableGroup;
        this.discriminatorFetch = original.discriminatorFetch;
    }
    
    @Override
    public FetchTiming getTiming() {
        return this.fetchTiming;
    }
    
    @Override
    public boolean hasTableGroup() {
        return this.hasTableGroup;
    }
    
    @Override
    public FetchParent getFetchParent() {
        return this.fetchParent;
    }
    
    @Override
    public EmbeddableMappingType getFetchContainer() {
        return this.fetchContainer;
    }
    
    @Override
    public EmbeddableValuedModelPart getReferencedMappingContainer() {
        return this.getFetchContainer().getEmbeddedValueMapping();
    }
    
    @Override
    public Fetchable getFetchedMapping() {
        return this.getReferencedMappingContainer();
    }
    
    @Override
    public NavigablePath resolveNavigablePath(final Fetchable fetchable) {
        if (fetchable instanceof TableGroupProducer) {
            for (final TableGroupJoin tableGroupJoin : this.tableGroup.getTableGroupJoins()) {
                final NavigablePath navigablePath = tableGroupJoin.getNavigablePath();
                if (tableGroupJoin.getJoinedGroup().isFetched() && fetchable.getFetchableName().equals(navigablePath.getLocalName()) && tableGroupJoin.getJoinedGroup().getModelPart() == fetchable && NullnessUtil.castNonNull(navigablePath.getParent()).equals(this.getNavigablePath())) {
                    return navigablePath;
                }
            }
        }
        return super.resolveNavigablePath(fetchable);
    }
    
    @Override
    public EmbeddableMappingType getReferencedMappingType() {
        return this.getFetchContainer();
    }
    
    @Override
    public DomainResultAssembler<?> createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        final Initializer<?> initializer = creationState.resolveInitializer(this, parent, this);
        final EmbeddableInitializer<?> embeddableInitializer = initializer.asEmbeddableInitializer();
        return new EmbeddableAssembler(embeddableInitializer);
    }
    
    @Override
    public Initializer<?> createInitializer(final EmbeddableFetchImpl resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public EmbeddableInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EmbeddableInitializerImpl(this, this.discriminatorFetch, parent, creationState, true);
    }
    
    @Override
    public boolean appliesTo(final GraphImplementor<?> graphImplementor, final JpaMetamodel metamodel) {
        return GraphHelper.appliesTo(graphImplementor, metamodel.managedType(this.getResultJavaType().getTypeName()));
    }
    
    @Override
    public FetchParent asFetchParent() {
        return this;
    }
    
    protected BasicFetch<?> getDiscriminatorFetch() {
        return this.discriminatorFetch;
    }
}
