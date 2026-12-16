// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import java.lang.reflect.Type;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.AggregateEmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AbstractFetchParent;

public class AggregateEmbeddableFetchImpl extends AbstractFetchParent implements AggregateEmbeddableResultGraphNode, Fetch, InitializerProducer<AggregateEmbeddableFetchImpl>
{
    private final FetchParent fetchParent;
    private final FetchTiming fetchTiming;
    private final TableGroup tableGroup;
    private final boolean hasTableGroup;
    private final EmbeddableMappingType fetchContainer;
    private final BasicFetch<?> discriminatorFetch;
    private final int[] aggregateValuesArrayPositions;
    
    public AggregateEmbeddableFetchImpl(final NavigablePath navigablePath, final EmbeddableValuedFetchable embeddedPartDescriptor, final FetchParent fetchParent, final FetchTiming fetchTiming, final boolean hasTableGroup, final DomainResultCreationState creationState) {
        super(navigablePath);
        this.fetchContainer = embeddedPartDescriptor.getEmbeddableTypeDescriptor();
        this.fetchParent = fetchParent;
        this.fetchTiming = fetchTiming;
        this.hasTableGroup = hasTableGroup;
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        this.tableGroup = sqlAstCreationState.getFromClauseAccess().resolveTableGroup(this.getNavigablePath(), np -> {
            final TableGroup lhsTableGroup = sqlAstCreationState.getFromClauseAccess().findTableGroup(fetchParent.getNavigablePath());
            final TableGroupJoin tableGroupJoin = this.getReferencedMappingContainer().createTableGroupJoin(this.getNavigablePath(), lhsTableGroup, null, null, SqlAstJoinType.INNER, true, false, sqlAstCreationState);
            lhsTableGroup.addTableGroupJoin(tableGroupJoin);
            return tableGroupJoin.getJoinedGroup();
        });
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final TableReference tableReference = this.tableGroup.getPrimaryTableReference();
        final SelectableMapping selectableMapping = this.fetchContainer.getAggregateMapping();
        final Expression expression = sqlExpressionResolver.resolveSqlExpression(tableReference, selectableMapping);
        final TypeConfiguration typeConfiguration = sqlAstCreationState.getCreationContext().getSessionFactory().getTypeConfiguration();
        final SqlSelection aggregateSelection = sqlExpressionResolver.resolveSqlSelection(expression, typeConfiguration.getJavaTypeRegistry().resolveDescriptor(Object[].class), fetchParent, typeConfiguration);
        this.discriminatorFetch = creationState.visitEmbeddableDiscriminatorFetch(this, true);
        this.aggregateValuesArrayPositions = AggregateEmbeddableResultGraphNode.determineAggregateValuesArrayPositions(fetchParent, aggregateSelection);
        this.resetFetches(creationState.visitNestedFetches(this));
    }
    
    @Override
    public int[] getAggregateValuesArrayPositions() {
        return this.aggregateValuesArrayPositions;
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
    public DomainResultAssembler createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EmbeddableAssembler(creationState.resolveInitializer(this, parent, this).asEmbeddableInitializer());
    }
    
    @Override
    public EmbeddableInitializer<?> createInitializer(final AggregateEmbeddableFetchImpl resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public EmbeddableInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new AggregateEmbeddableInitializerImpl(this, this.discriminatorFetch, parent, creationState, false);
    }
    
    @Override
    public FetchParent asFetchParent() {
        return this;
    }
}
