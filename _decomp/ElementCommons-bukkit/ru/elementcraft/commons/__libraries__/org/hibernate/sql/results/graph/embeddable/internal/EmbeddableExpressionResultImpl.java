// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.BasicAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AbstractFetchParent;

public class EmbeddableExpressionResultImpl<T> extends AbstractFetchParent implements EmbeddableResultGraphNode, DomainResult<T>, EmbeddableResult<T>, InitializerProducer<EmbeddableExpressionResultImpl<T>>
{
    private final String resultVariable;
    private final boolean containsAnyNonScalars;
    private final EmbeddableMappingType fetchContainer;
    
    public EmbeddableExpressionResultImpl(final NavigablePath navigablePath, final EmbeddableValuedModelPart modelPart, final SqlTuple sqlExpression, final String resultVariable, final DomainResultCreationState creationState) {
        super(navigablePath);
        this.fetchContainer = modelPart.getEmbeddableTypeDescriptor();
        this.resultVariable = resultVariable;
        final ImmutableFetchList.Builder fetches = new ImmutableFetchList.Builder(modelPart);
        final EmbeddableMappingType mappingType = modelPart.getEmbeddableTypeDescriptor();
        final int numberOfAttributeMappings = mappingType.getNumberOfAttributeMappings();
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final TypeConfiguration typeConfiguration = sqlAstCreationState.getCreationContext().getSessionFactory().getTypeConfiguration();
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        for (int i = 0; i < numberOfAttributeMappings; ++i) {
            final BasicAttributeMapping attribute = (BasicAttributeMapping)mappingType.getAttributeMapping(i);
            final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection((Expression)sqlExpression.getExpressions().get(i), attribute.getJavaType(), this, typeConfiguration);
            fetches.add(new BasicFetch<Object>(sqlSelection.getValuesArrayPosition(), this, this.resolveNavigablePath(attribute), attribute, FetchTiming.IMMEDIATE, creationState, !sqlSelection.isVirtual()));
        }
        this.resetFetches(fetches.build());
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
    public Initializer<?> createInitializer(final EmbeddableExpressionResultImpl<T> resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public Initializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EmbeddableInitializerImpl(this, null, parent, creationState, true);
    }
}
