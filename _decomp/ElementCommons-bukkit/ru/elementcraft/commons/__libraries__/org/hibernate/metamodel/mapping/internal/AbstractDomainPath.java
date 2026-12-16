// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast.OrderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast.DomainPath;

public abstract class AbstractDomainPath implements DomainPath
{
    public static final String ELEMENT_TOKEN = "$element$";
    
    @Override
    public SqlAstNode resolve(final QuerySpec ast, final TableGroup tableGroup, final String modelPartName, final SqlAstCreationState creationState) {
        return this.resolve(this.getReferenceModelPart(), ast, tableGroup, modelPartName, creationState);
    }
    
    public Expression resolve(final ModelPart referenceModelPart, final QuerySpec ast, final TableGroup tableGroup, final String modelPartName, final SqlAstCreationState creationState) {
        final BasicValuedModelPart selection = referenceModelPart.asBasicValuedModelPart();
        if (selection != null) {
            final TableReference tableReference = tableGroup.resolveTableReference(null, selection, selection.getContainingTableExpression());
            return creationState.getSqlExpressionResolver().resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableReference, selection.getSelectionExpression(), selection.getJdbcMapping()), processingState -> new ColumnReference(tableReference, selection));
        }
        if (referenceModelPart instanceof EntityValuedModelPart) {
            ModelPart subPart;
            if ("$element$".equals(modelPartName)) {
                subPart = ((EntityValuedModelPart)referenceModelPart).getEntityMappingType().getIdentifierMapping();
            }
            else {
                subPart = ((EntityValuedModelPart)referenceModelPart).findSubPart(modelPartName);
            }
            return this.resolve(subPart, ast, tableGroup, modelPartName, creationState);
        }
        if (!(referenceModelPart instanceof EmbeddableValuedModelPart)) {
            throw new UnsupportedOperationException("Ordering for " + referenceModelPart + " not supported");
        }
        final EmbeddableValuedModelPart embeddableValuedModelPart = (EmbeddableValuedModelPart)referenceModelPart;
        if (embeddableValuedModelPart.getFetchableName().equals(modelPartName) || "$element$".equals(modelPartName)) {
            final int size = embeddableValuedModelPart.getNumberOfFetchables();
            final List<Expression> expressions = new ArrayList<Expression>(size);
            for (int i = 0; i < size; ++i) {
                final Fetchable fetchable = embeddableValuedModelPart.getFetchable(i);
                expressions.add(this.resolve(fetchable, ast, tableGroup, modelPartName, creationState));
            }
            return new SqlTuple(expressions, embeddableValuedModelPart);
        }
        final ModelPart subPart2 = embeddableValuedModelPart.findSubPart(modelPartName, null);
        assert subPart2.asBasicValuedModelPart() != null;
        return this.resolve(subPart2, ast, tableGroup, modelPartName, creationState);
    }
    
    @Override
    public void apply(final QuerySpec ast, final TableGroup tableGroup, final String collation, final String modelPartName, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final SqlAstCreationState creationState) {
        this.apply(this.getReferenceModelPart(), ast, tableGroup, collation, modelPartName, sortOrder, nullPrecedence, creationState);
    }
    
    public void apply(final ModelPart referenceModelPart, final QuerySpec ast, final TableGroup tableGroup, final String collation, final String modelPartName, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final SqlAstCreationState creationState) {
        final BasicValuedModelPart basicPart = referenceModelPart.asBasicValuedModelPart();
        if (basicPart != null) {
            this.addSortSpecification(basicPart, ast, tableGroup, collation, sortOrder, nullPrecedence, creationState);
        }
        else if (referenceModelPart instanceof EntityValuedModelPart) {
            ModelPart subPart;
            if ("$element$".equals(modelPartName)) {
                subPart = ((EntityValuedModelPart)referenceModelPart).getEntityMappingType().getIdentifierMapping();
            }
            else {
                subPart = ((EntityValuedModelPart)referenceModelPart).findSubPart("{fk}");
            }
            this.apply(subPart, ast, tableGroup, collation, modelPartName, sortOrder, nullPrecedence, creationState);
        }
        else {
            if (!(referenceModelPart instanceof EmbeddableValuedModelPart)) {
                throw new UnsupportedOperationException("Ordering for " + this.getReferenceModelPart() + " not supported");
            }
            this.addSortSpecification((EmbeddableValuedModelPart)referenceModelPart, ast, tableGroup, collation, modelPartName, sortOrder, nullPrecedence, creationState);
        }
    }
    
    private void addSortSpecification(final EmbeddableValuedModelPart embeddableValuedModelPart, final QuerySpec ast, final TableGroup tableGroup, final String collation, final String modelPartName, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final SqlAstCreationState creationState) {
        if (embeddableValuedModelPart.getFetchableName().equals(modelPartName) || "$element$".equals(modelPartName)) {
            embeddableValuedModelPart.forEachSelectable((columnIndex, selection) -> this.addSortSpecification(selection, ast, tableGroup, collation, sortOrder, nullPrecedence, creationState));
        }
        else {
            final ModelPart subPart = embeddableValuedModelPart.findSubPart(modelPartName, null);
            this.addSortSpecification(NullnessUtil.castNonNull(subPart.asBasicValuedModelPart()), ast, tableGroup, collation, sortOrder, nullPrecedence, creationState);
        }
    }
    
    private void addSortSpecification(final SelectableMapping selection, final QuerySpec ast, final TableGroup tableGroup, final String collation, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final SqlAstCreationState creationState) {
        final TableReference tableReference = tableGroup.resolveTableReference(null, selection.getContainingTableExpression());
        final Expression expression = creationState.getSqlExpressionResolver().resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableReference, selection.getSelectionExpression(), selection.getJdbcMapping()), processingState -> new ColumnReference(tableReference, selection));
        if (ast.hasSortSpecifications()) {
            for (final SortSpecification sortSpecification : ast.getSortSpecifications()) {
                if (sortSpecification.getSortExpression() == expression) {
                    return;
                }
            }
        }
        final SelectClause selectClause = ast.getSelectClause();
        if (selectClause.isDistinct() && selectClauseDoesNotContainOrderExpression(expression, selectClause)) {
            final int valuesArrayPosition = selectClause.getSqlSelections().size();
            final SqlSelection sqlSelection = new SqlSelectionImpl(valuesArrayPosition, expression);
            selectClause.addSqlSelection(sqlSelection);
        }
        final Expression sortExpression = OrderingExpression.applyCollation(expression, collation, creationState);
        ast.addSortSpecification(new SortSpecification(sortExpression, sortOrder, nullPrecedence));
    }
    
    private static boolean selectClauseDoesNotContainOrderExpression(final Expression expression, final SelectClause selectClause) {
        for (final SqlSelection sqlSelection : selectClause.getSqlSelections()) {
            if (sqlSelection.getExpression().equals(expression)) {
                return false;
            }
        }
        return true;
    }
}
