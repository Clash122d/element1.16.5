// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AbstractFetchParent;

public class EmbeddableResultImpl<T> extends AbstractFetchParent implements EmbeddableResultGraphNode, DomainResult<T>, EmbeddableResult<T>, InitializerProducer<EmbeddableResultImpl<T>>
{
    private final String resultVariable;
    private final boolean containsAnyNonScalars;
    private final EmbeddableMappingType fetchContainer;
    private final BasicFetch<?> discriminatorFetch;
    
    public EmbeddableResultImpl(final NavigablePath navigablePath, final EmbeddableValuedModelPart modelPart, final String resultVariable, final DomainResultCreationState creationState) {
        super(navigablePath.append("{embeddable_result}"));
        this.fetchContainer = modelPart.getEmbeddableTypeDescriptor();
        this.resultVariable = resultVariable;
        final FromClauseAccess fromClauseAccess = creationState.getSqlAstCreationState().getFromClauseAccess();
        fromClauseAccess.resolveTableGroup(this.getNavigablePath(), np -> {
            final EmbeddableValuedModelPart embeddedValueMapping = modelPart.getEmbeddableTypeDescriptor().getEmbeddedValueMapping();
            final TableGroup tableGroup = fromClauseAccess.findTableGroup(NullnessUtil.castNonNull(np.getParent()).getParent());
            final TableGroupJoin tableGroupJoin = embeddedValueMapping.createTableGroupJoin(np, tableGroup, resultVariable, null, SqlAstJoinType.INNER, true, false, creationState.getSqlAstCreationState());
            tableGroup.addTableGroupJoin(tableGroupJoin);
            return tableGroupJoin.getJoinedGroup();
        });
        this.discriminatorFetch = creationState.visitEmbeddableDiscriminatorFetch(this, false);
        this.afterInitialize(this, creationState);
        this.containsAnyNonScalars = determineIfContainedAnyScalars(this.getFetches());
    }
    
    private static boolean determineIfContainedAnyScalars(final ImmutableFetchList fetches) {
        for (final Fetch fetch : fetches) {
            if (fetch.containsAnyNonScalarResults()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String getResultVariable() {
        return this.resultVariable;
    }
    
    @Override
    public boolean containsAnyNonScalarResults() {
        return this.containsAnyNonScalars;
    }
    
    @Override
    public EmbeddableMappingType getFetchContainer() {
        return this.fetchContainer;
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return this.getReferencedMappingType().getJavaType();
    }
    
    @Override
    public EmbeddableMappingType getReferencedMappingType() {
        return this.getFetchContainer();
    }
    
    @Override
    public EmbeddableValuedModelPart getReferencedMappingContainer() {
        return this.getFetchContainer().getEmbeddedValueMapping();
    }
    
    @Override
    public DomainResultAssembler<T> createResultAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EmbeddableAssembler(creationState.resolveInitializer(this, parent, this).asEmbeddableInitializer());
    }
    
    @Override
    public Initializer<?> createInitializer(final EmbeddableResultImpl<T> resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public Initializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EmbeddableInitializerImpl(this, this.discriminatorFetch, parent, creationState, true);
    }
}
