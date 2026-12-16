// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.Consumer;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.FunctionalDependencyAnalysisSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.UnionSubclassEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiationArgument;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleEntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityAssociationMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;

public class EntityValuedPathInterpretation<T> extends AbstractSqmPathInterpretation<T> implements SqlTupleContainer, Assignable
{
    private final Expression sqlExpression;
    
    public static <T> EntityValuedPathInterpretation<T> from(final SqmEntityValuedSimplePath<T> sqmPath, final MappingModelExpressible<?> inferredMapping, final SqmToSqlAstConverter sqlAstCreationState) {
        final TableGroup tableGroup = sqlAstCreationState.getFromClauseAccess().findTableGroup(sqmPath.getNavigablePath());
        final EntityValuedModelPart pathMapping = (EntityValuedModelPart)tableGroup.getModelPart();
        if (!(inferredMapping instanceof EntityAssociationMapping)) {
            return from(sqmPath.getNavigablePath(), tableGroup, pathMapping, inferredMapping, sqlAstCreationState);
        }
        final EntityAssociationMapping inferredAssociation = (EntityAssociationMapping)inferredMapping;
        if (pathMapping instanceof EntityAssociationMapping && inferredMapping != pathMapping) {
            final EntityAssociationMapping pathAssociation = (EntityAssociationMapping)pathMapping;
            final ModelPart pathTargetPart = pathAssociation.getForeignKeyDescriptor().getPart(pathAssociation.getSideNature().inverse());
            final ModelPart inferredTargetPart = inferredAssociation.getForeignKeyDescriptor().getPart(inferredAssociation.getSideNature().inverse());
            if (pathTargetPart == inferredTargetPart) {
                return from(sqmPath.getNavigablePath(), tableGroup, pathMapping, inferredMapping, sqlAstCreationState);
            }
            if (pathAssociation.isReferenceToPrimaryKey()) {
                return from(sqmPath.getNavigablePath(), tableGroup, pathMapping, inferredMapping, sqlAstCreationState);
            }
            return from(sqmPath.getNavigablePath(), tableGroup, pathMapping.getEntityMappingType().getIdentifierMapping(), pathMapping, pathMapping, sqlAstCreationState);
        }
        else {
            if (pathMapping instanceof AnonymousTupleEntityValuedModelPart) {
                return from(sqmPath.getNavigablePath(), tableGroup, pathMapping, inferredMapping, sqlAstCreationState);
            }
            return from(sqmPath.getNavigablePath(), tableGroup, (EntityValuedModelPart)inferredMapping, inferredMapping, sqlAstCreationState);
        }
    }
    
    private static <T> EntityValuedPathInterpretation<T> from(final NavigablePath navigablePath, final TableGroup tableGroup, final EntityValuedModelPart mapping, final MappingModelExpressible<?> inferredMapping, final SqmToSqlAstConverter sqlAstCreationState) {
        ModelPart resultModelPart;
        TableGroup resultTableGroup;
        if (mapping instanceof EntityAssociationMapping) {
            final EntityAssociationMapping associationMapping = (EntityAssociationMapping)mapping;
            final ModelPart keyTargetMatchPart = associationMapping.getForeignKeyDescriptor().getPart(associationMapping.getSideNature());
            if (associationMapping.isFkOptimizationAllowed()) {
                boolean forceUsingForeignKeyAssociationSidePart;
                if (inferredMapping != null && hasJoinTable(associationMapping)) {
                    if (inferredMapping instanceof EntityMappingType) {
                        forceUsingForeignKeyAssociationSidePart = (((EntityMappingType)inferredMapping).findSubPart(keyTargetMatchPart.getPartName()) != null);
                    }
                    else {
                        assert inferredMapping instanceof EntityAssociationMapping;
                        forceUsingForeignKeyAssociationSidePart = (((EntityAssociationMapping)inferredMapping).getKeyTargetMatchPart() != keyTargetMatchPart && associationMapping.isReferenceToPrimaryKey());
                    }
                }
                else {
                    forceUsingForeignKeyAssociationSidePart = false;
                }
                if (forceUsingForeignKeyAssociationSidePart) {
                    resultModelPart = associationMapping.getForeignKeyDescriptor().getPart(associationMapping.getSideNature());
                    resultTableGroup = sqlAstCreationState.getFromClauseAccess().findTableGroup(tableGroup.getNavigablePath().getParent());
                }
                else {
                    if (!tableGroup.getNavigablePath().isParentOrEqual(navigablePath)) {
                        resultModelPart = associationMapping.getForeignKeyDescriptor().getPart(associationMapping.getSideNature().inverse());
                    }
                    else {
                        resultModelPart = keyTargetMatchPart;
                    }
                    resultTableGroup = tableGroup;
                }
            }
            else if (inferredMapping == null && hasNotFound(mapping) && sqlAstCreationState.getCurrentClauseStack().getCurrent() == Clause.SET) {
                resultModelPart = keyTargetMatchPart;
                resultTableGroup = sqlAstCreationState.getFromClauseAccess().findTableGroup(tableGroup.getNavigablePath().getParent());
            }
            else {
                resultModelPart = associationMapping.getAssociatedEntityMappingType().getIdentifierMapping();
                resultTableGroup = tableGroup;
            }
        }
        else if (mapping instanceof AnonymousTupleEntityValuedModelPart) {
            resultModelPart = ((AnonymousTupleEntityValuedModelPart)mapping).getForeignKeyPart();
            resultTableGroup = tableGroup;
        }
        else {
            resultModelPart = mapping.getEntityMappingType().getIdentifierMapping();
            resultTableGroup = tableGroup;
        }
        return from(navigablePath, resultTableGroup, resultModelPart, mapping, mapping, sqlAstCreationState);
    }
    
    private static boolean hasNotFound(final EntityValuedModelPart mapping) {
        return mapping instanceof ToOneAttributeMapping && ((ToOneAttributeMapping)mapping).hasNotFoundAction();
    }
    
    private static boolean hasJoinTable(final EntityAssociationMapping associationMapping) {
        return associationMapping instanceof EntityCollectionPart && ((EntityCollectionPart)associationMapping).getCardinality() == EntityCollectionPart.Cardinality.MANY_TO_MANY;
    }
    
    public static <T> EntityValuedPathInterpretation<T> from(final NavigablePath navigablePath, final TableGroup tableGroup, final ModelPart resultModelPart, final EntityValuedModelPart mapping, final EntityValuedModelPart treatedMapping, final SqmToSqlAstConverter sqlAstCreationState) {
        final Clause currentClause = sqlAstCreationState.getCurrentClauseStack().getCurrent();
        boolean expandToAllColumns;
        if (currentClause == Clause.GROUP || currentClause == Clause.ORDER) {
            assert sqlAstCreationState.getCurrentSqmQueryPart().isSimpleQueryPart();
            final SqmQuerySpec<?> querySpec = sqlAstCreationState.getCurrentSqmQueryPart().getFirstQuerySpec();
            expandToAllColumns = ((currentClause != Clause.ORDER || querySpec.groupByClauseContains(navigablePath, sqlAstCreationState)) && isSelected(tableGroup, navigablePath, querySpec, sqlAstCreationState.getCurrentProcessingState().isTopLevel()));
        }
        else {
            expandToAllColumns = false;
        }
        final SqlExpressionResolver sqlExprResolver = sqlAstCreationState.getSqlExpressionResolver();
        Expression sqlExpression;
        if (expandToAllColumns) {
            final Dialect dialect = sqlAstCreationState.getCreationContext().getSessionFactory().getJdbcServices().getDialect();
            final EntityMappingType entityMappingType = mapping.getEntityMappingType();
            final EntityIdentifierMapping identifierMapping = entityMappingType.getIdentifierMapping();
            final List<Expression> expressions = new ArrayList<Expression>(identifierMapping.getJdbcTypeCount());
            final SelectableConsumer selectableConsumer = (selectionIndex, selectableMapping) -> {
                final TableReference tableReference2 = tableGroup.resolveTableReference(navigablePath, selectableMapping.getContainingTableExpression());
                expressions.add(sqlExprResolver.resolveSqlExpression(tableReference2, selectableMapping));
                return;
            };
            identifierMapping.forEachSelectable(selectableConsumer);
            if (!supportsFunctionalDependency(dialect, entityMappingType)) {
                final EntityDiscriminatorMapping discriminatorMapping = entityMappingType.getDiscriminatorMapping();
                if (discriminatorMapping != null) {
                    expressions.add(discriminatorMapping.resolveSqlExpression(navigablePath, discriminatorMapping.getUnderlyingJdbcMapping(), tableGroup, sqlAstCreationState));
                }
                for (int i = 0; i < entityMappingType.getNumberOfFetchables(); ++i) {
                    final Fetchable fetchable = entityMappingType.getFetchable(i);
                    if (fetchable.isSelectable()) {
                        fetchable.forEachSelectable(selectableConsumer);
                    }
                }
            }
            sqlExpression = new SqlTuple(expressions, entityMappingType);
        }
        else {
            final BasicValuedModelPart basicValuedModelPart = resultModelPart.asBasicValuedModelPart();
            if (basicValuedModelPart != null) {
                final TableReference tableReference = tableGroup.resolveTableReference(navigablePath, basicValuedModelPart, basicValuedModelPart.getContainingTableExpression());
                sqlExpression = sqlExprResolver.resolveSqlExpression(tableReference, basicValuedModelPart);
            }
            else {
                final List<Expression> expressions2 = new ArrayList<Expression>(resultModelPart.getJdbcTypeCount());
                final List<Expression> expressions;
                resultModelPart.forEachSelectable((selectionIndex, selectableMapping) -> {
                    final TableReference tableReference3 = tableGroup.resolveTableReference(navigablePath, (ValuedModelPart)resultModelPart, selectableMapping.getContainingTableExpression());
                    expressions.add(sqlExprResolver.resolveSqlExpression(tableReference3, selectableMapping));
                    return;
                });
                sqlExpression = new SqlTuple(expressions2, resultModelPart);
            }
        }
        return new EntityValuedPathInterpretation<T>(sqlExpression, navigablePath, tableGroup, treatedMapping);
    }
    
    private static boolean isSelected(final TableGroup tableGroup, final NavigablePath path, final SqmQuerySpec<?> sqmQuerySpec, final boolean isTopLevel) {
        if (!tableGroup.isInitialized() || sqmQuerySpec.getSelectClause() == null) {
            return false;
        }
        final NavigablePath tableGroupPath = isTopLevel ? null : tableGroup.getNavigablePath();
        for (final SqmSelection<?> selection : sqmQuerySpec.getSelectClause().getSelections()) {
            if (selectionContains(selection.getSelectableNode(), path, tableGroupPath)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean selectionContains(final Selection<?> selection, final NavigablePath path, final NavigablePath tableGroupPath) {
        if (selection instanceof SqmPath) {
            final SqmPath<?> sqmPath = (SqmPath)selection;
            return (tableGroupPath == null || (sqmPath.getLhs() != null && sqmPath.getLhs().getNavigablePath().equals(tableGroupPath))) && path.isParentOrEqual(sqmPath.getNavigablePath());
        }
        if (selection.isCompoundSelection()) {
            for (final Selection<?> compoundSelection : selection.getCompoundSelectionItems()) {
                if (selectionContains(compoundSelection, path, tableGroupPath)) {
                    return true;
                }
            }
        }
        else if (selection instanceof SqmDynamicInstantiation) {
            for (final SqmDynamicInstantiationArgument<?> argument : ((SqmDynamicInstantiation)selection).getArguments()) {
                if (selectionContains(argument.getSelectableNode(), path, tableGroupPath)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private static boolean supportsFunctionalDependency(final Dialect dialect, final EntityMappingType entityMappingType) {
        final FunctionalDependencyAnalysisSupport analysisSupport = dialect.getFunctionalDependencyAnalysisSupport();
        return analysisSupport.supportsAnalysis() && (entityMappingType.getSqmMultiTableMutationStrategy() == null || (analysisSupport.supportsTableGroups() && (analysisSupport.supportsConstants() || !(entityMappingType.getEntityPersister() instanceof UnionSubclassEntityPersister))));
    }
    
    public EntityValuedPathInterpretation(final Expression sqlExpression, final NavigablePath navigablePath, final TableGroup tableGroup, final EntityValuedModelPart mapping) {
        super(navigablePath, mapping, tableGroup);
        this.sqlExpression = sqlExpression;
    }
    
    @Override
    public Expression getSqlExpression() {
        return this.sqlExpression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.sqlExpression.accept(sqlTreeWalker);
    }
    
    @Override
    public List<ColumnReference> getColumnReferences() {
        if (this.sqlExpression instanceof SqlTuple) {
            return (List<ColumnReference>)((SqlTuple)this.sqlExpression).getExpressions();
        }
        return Collections.singletonList(this.sqlExpression);
    }
    
    @Override
    public void visitColumnReferences(final Consumer<ColumnReference> columnReferenceConsumer) {
        if (this.sqlExpression instanceof SqlTuple) {
            for (final Expression e : ((SqlTuple)this.sqlExpression).getExpressions()) {
                columnReferenceConsumer.accept((ColumnReference)e);
            }
        }
        else {
            columnReferenceConsumer.accept((ColumnReference)this.sqlExpression);
        }
    }
    
    @Override
    public SqlTuple getSqlTuple() {
        return (this.sqlExpression instanceof SqlTuple) ? ((SqlTuple)this.sqlExpression) : null;
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.applySqlSelections(this.sqlExpression, creationState.getSqlAstCreationState());
    }
    
    private void applySqlSelections(final Expression sqlExpression, final SqlAstCreationState creationState) {
        if (sqlExpression instanceof SqlTuple) {
            for (final Expression expression : ((SqlTuple)sqlExpression).getExpressions()) {
                this.applySqlSelections(expression, creationState);
            }
        }
        else {
            creationState.getSqlExpressionResolver().resolveSqlSelection(sqlExpression, this.getExpressionType().getJavaType(), null, creationState.getCreationContext().getMappingMetamodel().getTypeConfiguration());
        }
    }
    
    @Override
    public EntityValuedModelPart getExpressionType() {
        return (EntityValuedModelPart)super.getExpressionType();
    }
}
