// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiationArgument;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.AsWrapperSqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFieldLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEnumLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSearched;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmSummarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEvery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSimple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmByUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmBinaryArithmetic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmHqlNumericLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapEntryReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollectionSize;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOverflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmWindow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmStar;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDistinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmToDuration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCoalesce;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFormat;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOrderedSetAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmUnaryOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameterizedEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAnyDiscriminatorValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AnyDiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEmbeddableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmNamedParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmPositionalParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmMemberOfPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmLikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmTruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmEmptinessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmJunctionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmGroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmJpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmFunctionPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmIndexAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmElementAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmIndexedCollectionAccessPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmFkExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.NonAggregatedCompositeSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmAnyValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEmbeddedValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBasicValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCteRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.InterpretationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralPartJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCteJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmDerivedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmDerivedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictUpdateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmAssignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmSetClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;

public abstract class BaseSemanticQueryWalker implements SemanticQueryWalker<Object>
{
    @Override
    public Object visitSelectStatement(final SqmSelectStatement<?> statement) {
        this.visitCteContainer(statement);
        this.visitQueryPart(statement.getQueryPart());
        return statement;
    }
    
    @Override
    public Object visitUpdateStatement(final SqmUpdateStatement<?> statement) {
        this.visitCteContainer(statement);
        statement.getTarget().accept((SemanticQueryWalker<Object>)this);
        this.visitSetClause(statement.getSetClause());
        this.visitWhereClause(statement.getWhereClause());
        return statement;
    }
    
    @Override
    public Object visitSetClause(final SqmSetClause setClause) {
        if (setClause != null) {
            for (final SqmAssignment<?> assignment : setClause.getAssignments()) {
                this.visitAssignment(assignment);
            }
        }
        return setClause;
    }
    
    @Override
    public Object visitAssignment(final SqmAssignment<?> assignment) {
        assignment.getTargetPath().accept((SemanticQueryWalker<Object>)this);
        assignment.getValue().accept((SemanticQueryWalker<Object>)this);
        return assignment;
    }
    
    @Override
    public Object visitInsertSelectStatement(final SqmInsertSelectStatement<?> statement) {
        this.visitCteContainer(statement);
        statement.getTarget().accept((SemanticQueryWalker<Object>)this);
        for (final SqmPath<?> stateField : statement.getInsertionTargetPaths()) {
            stateField.accept((SemanticQueryWalker<Object>)this);
        }
        statement.getSelectQueryPart().accept((SemanticQueryWalker<Object>)this);
        final SqmConflictClause<?> conflictClause = statement.getConflictClause();
        if (conflictClause != null) {
            this.visitConflictClause(conflictClause);
        }
        return statement;
    }
    
    @Override
    public Object visitInsertValuesStatement(final SqmInsertValuesStatement<?> statement) {
        this.visitCteContainer(statement);
        statement.getTarget().accept((SemanticQueryWalker<Object>)this);
        for (final SqmPath<?> stateField : statement.getInsertionTargetPaths()) {
            stateField.accept((SemanticQueryWalker<Object>)this);
        }
        for (final SqmValues sqmValues : statement.getValuesList()) {
            this.visitValues(sqmValues);
        }
        final SqmConflictClause<?> conflictClause = statement.getConflictClause();
        if (conflictClause != null) {
            this.visitConflictClause(conflictClause);
        }
        return statement;
    }
    
    @Override
    public Object visitConflictClause(final SqmConflictClause<?> sqmConflictClause) {
        final SqmConflictUpdateAction<?> updateAction = sqmConflictClause.getConflictAction();
        for (final SqmPath<?> stateField : sqmConflictClause.getConstraintPaths()) {
            stateField.accept((SemanticQueryWalker<Object>)this);
        }
        if (updateAction != null) {
            this.visitSetClause(updateAction.getSetClause());
            final SqmWhereClause whereClause = updateAction.getWhereClause();
            if (whereClause != null) {
                this.visitWhereClause(whereClause);
            }
        }
        return sqmConflictClause;
    }
    
    @Override
    public Object visitDeleteStatement(final SqmDeleteStatement<?> statement) {
        this.visitCteContainer(statement);
        statement.getTarget().accept((SemanticQueryWalker<Object>)this);
        this.visitWhereClause(statement.getWhereClause());
        return statement;
    }
    
    @Override
    public Object visitCteStatement(final SqmCteStatement<?> sqmCteStatement) {
        this.visitSelectQuery(sqmCteStatement.getCteDefinition());
        return sqmCteStatement;
    }
    
    protected Object visitSelectQuery(final SqmSelectQuery<?> selectQuery) {
        if (selectQuery instanceof SqmSelectStatement) {
            return this.visitSelectStatement((SqmSelectStatement)selectQuery);
        }
        return this.visitSubQueryExpression((SqmSubQuery)selectQuery);
    }
    
    @Override
    public Object visitCteContainer(final SqmCteContainer consumer) {
        for (final SqmCteStatement<?> cteStatement : consumer.getCteStatements()) {
            cteStatement.accept((SemanticQueryWalker<Object>)this);
        }
        return consumer;
    }
    
    public Object visitQueryPart(final SqmQueryPart<?> queryPart) {
        return queryPart.accept((SemanticQueryWalker<Object>)this);
    }
    
    @Override
    public Object visitQueryGroup(final SqmQueryGroup<?> queryGroup) {
        for (final SqmQueryPart<?> queryPart : queryGroup.getQueryParts()) {
            queryPart.accept((SemanticQueryWalker<Object>)this);
        }
        this.visitOrderByClause(queryGroup.getOrderByClause());
        this.visitOffsetExpression(queryGroup.getOffsetExpression());
        this.visitFetchExpression(queryGroup.getFetchExpression());
        return queryGroup;
    }
    
    @Override
    public Object visitQuerySpec(final SqmQuerySpec<?> querySpec) {
        this.visitFromClause(querySpec.getFromClause());
        this.visitSelectClause(querySpec.getSelectClause());
        this.visitWhereClause(querySpec.getWhereClause());
        this.visitGroupByClause(querySpec.getGroupByClauseExpressions());
        this.visitHavingClause(querySpec.getHavingClausePredicate());
        this.visitOrderByClause(querySpec.getOrderByClause());
        this.visitOffsetExpression(querySpec.getOffsetExpression());
        this.visitFetchExpression(querySpec.getFetchExpression());
        return querySpec;
    }
    
    @Override
    public Object visitFromClause(final SqmFromClause fromClause) {
        fromClause.visitRoots(this::consumeFromClauseRoot);
        return fromClause;
    }
    
    protected void consumeFromClauseRoot(final SqmRoot<?> sqmRoot) {
        if (sqmRoot instanceof SqmDerivedRoot) {
            ((SqmDerivedRoot)sqmRoot).getQueryPart().accept(this);
        }
        this.consumeJoins(sqmRoot);
    }
    
    private void consumeJoins(final SqmRoot<?> sqmRoot) {
        if (sqmRoot.getOrderedJoins() == null) {
            this.consumeExplicitJoins(sqmRoot);
        }
        else {
            for (final SqmJoin<?, ?> join : sqmRoot.getOrderedJoins()) {
                this.consumeExplicitJoin(join, false);
            }
        }
    }
    
    protected void consumeExplicitJoins(final SqmFrom<?, ?> sqmFrom) {
        sqmFrom.visitSqmJoins(sqmJoin -> this.consumeExplicitJoin(sqmJoin, true));
        final List<SqmFrom<?, ?>> sqmTreats = sqmFrom.getSqmTreats();
        if (!sqmTreats.isEmpty()) {
            for (final SqmFrom<?, ?> sqmTreat : sqmTreats) {
                this.consumeTreat(sqmTreat);
            }
        }
    }
    
    protected void consumeTreat(final SqmFrom<?, ?> sqmTreat) {
        this.consumeExplicitJoins(sqmTreat);
    }
    
    protected void consumeExplicitJoin(final SqmJoin<?, ?> sqmJoin, final boolean transitive) {
        if (sqmJoin instanceof SqmAttributeJoin) {
            this.consumeAttributeJoin((SqmAttributeJoin)sqmJoin, transitive);
        }
        else if (sqmJoin instanceof SqmCrossJoin) {
            this.consumeCrossJoin((SqmCrossJoin)sqmJoin, transitive);
        }
        else if (sqmJoin instanceof SqmEntityJoin) {
            this.consumeEntityJoin((SqmEntityJoin)sqmJoin, transitive);
        }
        else if (sqmJoin instanceof SqmDerivedJoin) {
            this.consumeDerivedJoin((SqmDerivedJoin)sqmJoin, transitive);
        }
        else if (sqmJoin instanceof SqmCteJoin) {
            this.consumeCteJoin((SqmCteJoin)sqmJoin, transitive);
        }
        else {
            if (!(sqmJoin instanceof SqmPluralPartJoin)) {
                throw new InterpretationException("Could not visit SqmJoin [" + sqmJoin.getNavigablePath() + "] of type [" + sqmJoin.getClass().getName());
            }
            this.consumePluralPartJoin((SqmPluralPartJoin)sqmJoin, transitive);
        }
    }
    
    protected void consumeAttributeJoin(final SqmAttributeJoin<?, ?> sqmJoin, final boolean transitive) {
        if (sqmJoin.getJoinPredicate() != null) {
            sqmJoin.getJoinPredicate().accept((SemanticQueryWalker<Object>)this);
        }
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin);
        }
    }
    
    protected void consumeCrossJoin(final SqmCrossJoin<?> sqmJoin, final boolean transitive) {
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin);
        }
    }
    
    protected void consumeEntityJoin(final SqmEntityJoin<?> sqmJoin, final boolean transitive) {
        if (sqmJoin.getJoinPredicate() != null) {
            sqmJoin.getJoinPredicate().accept((SemanticQueryWalker<Object>)this);
        }
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin);
        }
    }
    
    protected void consumeDerivedJoin(final SqmDerivedJoin<?> sqmJoin, final boolean transitive) {
        sqmJoin.getQueryPart().accept((SemanticQueryWalker<Object>)this);
        if (sqmJoin.getJoinPredicate() != null) {
            sqmJoin.getJoinPredicate().accept((SemanticQueryWalker<Object>)this);
        }
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin);
        }
    }
    
    protected void consumeCteJoin(final SqmCteJoin<?> sqmJoin, final boolean transitive) {
        if (sqmJoin.getJoinPredicate() != null) {
            sqmJoin.getJoinPredicate().accept((SemanticQueryWalker<Object>)this);
        }
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin);
        }
    }
    
    protected void consumePluralPartJoin(final SqmPluralPartJoin<?, ?> sqmJoin, final boolean transitive) {
        if (sqmJoin.getJoinPredicate() != null) {
            sqmJoin.getJoinPredicate().accept((SemanticQueryWalker<Object>)this);
        }
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin);
        }
    }
    
    @Override
    public Object visitRootPath(final SqmRoot<?> sqmRoot) {
        return sqmRoot;
    }
    
    @Override
    public Object visitRootDerived(final SqmDerivedRoot<?> sqmRoot) {
        return sqmRoot;
    }
    
    @Override
    public Object visitRootCte(final SqmCteRoot<?> sqmRoot) {
        return sqmRoot;
    }
    
    @Override
    public Object visitCrossJoin(final SqmCrossJoin<?> joinedFromElement) {
        return joinedFromElement;
    }
    
    @Override
    public Object visitPluralPartJoin(final SqmPluralPartJoin<?, ?> joinedFromElement) {
        return joinedFromElement;
    }
    
    @Override
    public Object visitQualifiedEntityJoin(final SqmEntityJoin<?> joinedFromElement) {
        return joinedFromElement;
    }
    
    @Override
    public Object visitQualifiedAttributeJoin(final SqmAttributeJoin<?, ?> joinedFromElement) {
        return joinedFromElement;
    }
    
    @Override
    public Object visitQualifiedDerivedJoin(final SqmDerivedJoin<?> joinedFromElement) {
        return joinedFromElement;
    }
    
    @Override
    public Object visitQualifiedCteJoin(final SqmCteJoin<?> joinedFromElement) {
        return joinedFromElement;
    }
    
    @Override
    public Object visitBasicValuedPath(final SqmBasicValuedSimplePath<?> path) {
        return path;
    }
    
    @Override
    public Object visitEmbeddableValuedPath(final SqmEmbeddedValuedSimplePath<?> path) {
        return path;
    }
    
    @Override
    public Object visitAnyValuedValuedPath(final SqmAnyValuedSimplePath<?> path) {
        return path;
    }
    
    @Override
    public Object visitNonAggregatedCompositeValuedPath(final NonAggregatedCompositeSimplePath<?> path) {
        return path;
    }
    
    @Override
    public Object visitEntityValuedPath(final SqmEntityValuedSimplePath<?> path) {
        return path;
    }
    
    @Override
    public Object visitPluralValuedPath(final SqmPluralValuedSimplePath<?> path) {
        return path;
    }
    
    @Override
    public Object visitFkExpression(final SqmFkExpression<?> fkExpression) {
        return fkExpression;
    }
    
    @Override
    public Object visitDiscriminatorPath(final DiscriminatorSqmPath<?> path) {
        return path;
    }
    
    @Override
    public Object visitIndexedPluralAccessPath(final SqmIndexedCollectionAccessPath<?> path) {
        return path;
    }
    
    @Override
    public Object visitElementAggregateFunction(final SqmElementAggregateFunction<?> path) {
        return path;
    }
    
    @Override
    public Object visitIndexAggregateFunction(final SqmIndexAggregateFunction<?> path) {
        return path;
    }
    
    @Override
    public Object visitFunctionPath(final SqmFunctionPath<?> functionPath) {
        this.visitFunction(functionPath.getFunction());
        return functionPath;
    }
    
    @Override
    public Object visitCorrelation(final SqmCorrelation<?, ?> correlation) {
        return correlation;
    }
    
    @Override
    public Object visitSelectClause(final SqmSelectClause selectClause) {
        if (selectClause == null) {
            return null;
        }
        selectClause.getSelections().forEach(this::visitSelection);
        return selectClause;
    }
    
    @Override
    public Object visitSelection(final SqmSelection<?> selection) {
        selection.getSelectableNode().accept((SemanticQueryWalker<Object>)this);
        return selection;
    }
    
    @Override
    public Object visitJpaCompoundSelection(final SqmJpaCompoundSelection<?> selection) {
        for (final SqmSelectableNode<?> selectionItem : selection.getSelectionItems()) {
            selectionItem.accept((SemanticQueryWalker<Object>)this);
        }
        return selection;
    }
    
    @Override
    public Object visitValues(final SqmValues values) {
        for (final SqmExpression<?> expression : values.getExpressions()) {
            expression.accept((SemanticQueryWalker<Object>)this);
        }
        return values;
    }
    
    @Override
    public Object visitWhereClause(final SqmWhereClause whereClause) {
        if (whereClause == null || whereClause.getPredicate() == null) {
            return null;
        }
        whereClause.getPredicate().accept((SemanticQueryWalker<Object>)this);
        return whereClause;
    }
    
    @Override
    public Object visitGroupedPredicate(final SqmGroupedPredicate predicate) {
        predicate.getSubPredicate().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitJunctionPredicate(final SqmJunctionPredicate predicate) {
        for (final SqmPredicate subPredicate : predicate.getPredicates()) {
            subPredicate.accept((SemanticQueryWalker<Object>)this);
        }
        return predicate;
    }
    
    @Override
    public Object visitComparisonPredicate(final SqmComparisonPredicate predicate) {
        predicate.getLeftHandExpression().accept((SemanticQueryWalker<Object>)this);
        predicate.getRightHandExpression().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitIsEmptyPredicate(final SqmEmptinessPredicate predicate) {
        predicate.getPluralPath().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitIsNullPredicate(final SqmNullnessPredicate predicate) {
        predicate.getExpression().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitIsTruePredicate(final SqmTruthnessPredicate predicate) {
        predicate.getExpression().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitBetweenPredicate(final SqmBetweenPredicate predicate) {
        predicate.getExpression().accept((SemanticQueryWalker<Object>)this);
        predicate.getLowerBound().accept((SemanticQueryWalker<Object>)this);
        predicate.getUpperBound().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitLikePredicate(final SqmLikePredicate predicate) {
        predicate.getMatchExpression().accept((SemanticQueryWalker<Object>)this);
        predicate.getPattern().accept((SemanticQueryWalker<Object>)this);
        if (predicate.getEscapeCharacter() != null) {
            predicate.getEscapeCharacter().accept((SemanticQueryWalker<Object>)this);
        }
        return predicate;
    }
    
    @Override
    public Object visitMemberOfPredicate(final SqmMemberOfPredicate predicate) {
        predicate.getLeftHandExpression().accept((SemanticQueryWalker<Object>)this);
        predicate.getPluralPath().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitNegatedPredicate(final SqmNegatedPredicate predicate) {
        predicate.getWrappedPredicate().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitInListPredicate(final SqmInListPredicate<?> predicate) {
        predicate.getTestExpression().accept((SemanticQueryWalker<Object>)this);
        for (final SqmExpression<?> expression : predicate.getListExpressions()) {
            expression.accept((SemanticQueryWalker<Object>)this);
        }
        return predicate;
    }
    
    @Override
    public Object visitInSubQueryPredicate(final SqmInSubQueryPredicate<?> predicate) {
        predicate.getTestExpression().accept((SemanticQueryWalker<Object>)this);
        predicate.getSubQueryExpression().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitBooleanExpressionPredicate(final SqmBooleanExpressionPredicate predicate) {
        predicate.getBooleanExpression().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitExistsPredicate(final SqmExistsPredicate predicate) {
        predicate.getExpression().accept((SemanticQueryWalker<Object>)this);
        return predicate;
    }
    
    @Override
    public Object visitOrderByClause(final SqmOrderByClause orderByClause) {
        if (orderByClause == null) {
            return null;
        }
        if (orderByClause.getSortSpecifications() != null) {
            for (final SqmSortSpecification sortSpecification : orderByClause.getSortSpecifications()) {
                this.visitSortSpecification(sortSpecification);
            }
        }
        return orderByClause;
    }
    
    @Override
    public Object visitSortSpecification(final SqmSortSpecification sortSpecification) {
        sortSpecification.getSortExpression().accept((SemanticQueryWalker<Object>)this);
        return sortSpecification;
    }
    
    @Override
    public Object visitOffsetExpression(final SqmExpression<?> expression) {
        if (expression == null) {
            return null;
        }
        return expression.accept((SemanticQueryWalker<Object>)this);
    }
    
    @Override
    public Object visitGroupByClause(final List<SqmExpression<?>> groupByClauseExpressions) {
        if (groupByClauseExpressions != null) {
            groupByClauseExpressions.forEach(e -> e.accept(this));
        }
        return groupByClauseExpressions;
    }
    
    @Override
    public Object visitHavingClause(final SqmPredicate sqmPredicate) {
        if (sqmPredicate == null) {
            return null;
        }
        return sqmPredicate.accept((SemanticQueryWalker<Object>)this);
    }
    
    @Override
    public Object visitFetchExpression(final SqmExpression<?> expression) {
        if (expression == null) {
            return null;
        }
        return expression.accept((SemanticQueryWalker<Object>)this);
    }
    
    @Override
    public Object visitPositionalParameterExpression(final SqmPositionalParameter<?> expression) {
        return expression;
    }
    
    @Override
    public Object visitNamedParameterExpression(final SqmNamedParameter<?> expression) {
        return expression;
    }
    
    @Override
    public Object visitJpaCriteriaParameter(final JpaCriteriaParameter<?> expression) {
        return expression;
    }
    
    @Override
    public Object visitEntityTypeLiteralExpression(final SqmLiteralEntityType<?> expression) {
        return expression;
    }
    
    @Override
    public Object visitEmbeddableTypeLiteralExpression(final SqmLiteralEmbeddableType<?> expression) {
        return expression;
    }
    
    @Override
    public Object visitAnyDiscriminatorTypeExpression(final AnyDiscriminatorSqmPath<?> expression) {
        return expression;
    }
    
    @Override
    public Object visitAnyDiscriminatorTypeValueExpression(final SqmAnyDiscriminatorValue<?> expression) {
        return expression;
    }
    
    @Override
    public Object visitParameterizedEntityTypeExpression(final SqmParameterizedEntityType<?> expression) {
        expression.getDiscriminatorSource().accept(this);
        return expression;
    }
    
    @Override
    public Object visitUnaryOperationExpression(final SqmUnaryOperation<?> sqmExpression) {
        sqmExpression.getOperand().accept(this);
        return sqmExpression;
    }
    
    @Override
    public Object visitFunction(final SqmFunction<?> sqmFunction) {
        sqmFunction.getArguments().forEach(e -> {
            if (e instanceof SqmVisitableNode) {
                e.accept(this);
            }
            return;
        });
        if (sqmFunction instanceof SqmAggregateFunction) {
            final SqmPredicate filter = ((SqmAggregateFunction)sqmFunction).getFilter();
            if (filter != null) {
                filter.accept((SemanticQueryWalker<Object>)this);
            }
            if (sqmFunction instanceof SqmOrderedSetAggregateFunction) {
                this.visitOrderByClause(((SqmOrderedSetAggregateFunction)sqmFunction).getWithinGroup());
            }
        }
        return sqmFunction;
    }
    
    @Override
    public Object visitModifiedSubQueryExpression(final SqmModifiedSubQueryExpression<?> expression) {
        return expression.getSubQuery().accept((SemanticQueryWalker<Object>)this);
    }
    
    @Override
    public Object visitExtractUnit(final SqmExtractUnit<?> extractUnit) {
        return extractUnit;
    }
    
    @Override
    public Object visitFormat(final SqmFormat sqmFormat) {
        return sqmFormat;
    }
    
    @Override
    public Object visitCastTarget(final SqmCastTarget<?> castTarget) {
        return castTarget;
    }
    
    @Override
    public Object visitCoalesce(final SqmCoalesce<?> sqmCoalesce) {
        sqmCoalesce.getArguments().forEach(e -> e.accept(this));
        return sqmCoalesce;
    }
    
    @Override
    public Object visitToDuration(final SqmToDuration<?> toDuration) {
        toDuration.getMagnitude().accept((SemanticQueryWalker<Object>)this);
        toDuration.getUnit().accept((SemanticQueryWalker<Object>)this);
        return toDuration;
    }
    
    @Override
    public Object visitTrimSpecification(final SqmTrimSpecification trimSpecification) {
        return trimSpecification;
    }
    
    @Override
    public Object visitDistinct(final SqmDistinct<?> distinct) {
        distinct.getExpression().accept((SemanticQueryWalker<Object>)this);
        return distinct;
    }
    
    @Override
    public Object visitStar(final SqmStar sqmStar) {
        return sqmStar;
    }
    
    @Override
    public Object visitOver(final SqmOver<?> over) {
        over.getExpression().accept((SemanticQueryWalker<Object>)this);
        over.getWindow().accept((SemanticQueryWalker<Object>)this);
        return over;
    }
    
    @Override
    public Object visitWindow(final SqmWindow window) {
        for (final SqmExpression<?> partition : window.getPartitions()) {
            partition.accept((SemanticQueryWalker<Object>)this);
        }
        for (final SqmSortSpecification sqmSortSpecification : window.getOrderList()) {
            this.visitSortSpecification(sqmSortSpecification);
        }
        if (window.getStartExpression() != null) {
            window.getStartExpression().accept((SemanticQueryWalker<Object>)this);
        }
        if (window.getEndExpression() != null) {
            window.getEndExpression().accept((SemanticQueryWalker<Object>)this);
        }
        return window;
    }
    
    @Override
    public Object visitOverflow(final SqmOverflow<?> sqmOverflow) {
        sqmOverflow.getSeparatorExpression().accept((SemanticQueryWalker<Object>)this);
        if (sqmOverflow.getFillerExpression() != null) {
            sqmOverflow.getFillerExpression().accept((SemanticQueryWalker<Object>)this);
        }
        return sqmOverflow;
    }
    
    @Override
    public Object visitTreatedPath(final SqmTreatedPath<?, ?> sqmTreatedPath) {
        return sqmTreatedPath;
    }
    
    @Override
    public Object visitPluralAttributeSizeFunction(final SqmCollectionSize function) {
        function.getPluralPath().accept((SemanticQueryWalker<Object>)this);
        return function;
    }
    
    @Override
    public Object visitMapEntryFunction(final SqmMapEntryReference<?, ?> binding) {
        binding.getMapPath().accept((SemanticQueryWalker<Object>)this);
        return binding;
    }
    
    @Override
    public Object visitLiteral(final SqmLiteral<?> literal) {
        return literal;
    }
    
    @Override
    public <N extends Number> Object visitHqlNumericLiteral(final SqmHqlNumericLiteral<N> numericLiteral) {
        return numericLiteral;
    }
    
    @Override
    public Object visitTuple(final SqmTuple<?> sqmTuple) {
        sqmTuple.getGroupedExpressions().forEach(e -> e.accept(this));
        return sqmTuple;
    }
    
    @Override
    public Object visitCollation(final SqmCollation sqmCollate) {
        return sqmCollate;
    }
    
    @Override
    public Object visitBinaryArithmeticExpression(final SqmBinaryArithmetic<?> expression) {
        expression.getLeftHandOperand().accept((SemanticQueryWalker<Object>)this);
        expression.getRightHandOperand().accept((SemanticQueryWalker<Object>)this);
        return expression;
    }
    
    @Override
    public Object visitByUnit(final SqmByUnit byUnit) {
        byUnit.getDuration().accept((SemanticQueryWalker<Object>)this);
        byUnit.getUnit().accept((SemanticQueryWalker<Object>)this);
        return byUnit;
    }
    
    @Override
    public Object visitDurationUnit(final SqmDurationUnit<?> durationUnit) {
        return durationUnit;
    }
    
    @Override
    public Object visitSubQueryExpression(final SqmSubQuery<?> expression) {
        this.visitCteContainer(expression);
        expression.getQueryPart().accept((SemanticQueryWalker<Object>)this);
        return expression;
    }
    
    @Override
    public Object visitSimpleCaseExpression(final SqmCaseSimple<?, ?> expression) {
        expression.getFixture().accept((SemanticQueryWalker<Object>)this);
        for (final SqmCaseSimple.WhenFragment<?, ?> whenFragment : expression.getWhenFragments()) {
            whenFragment.getCheckValue().accept((SemanticQueryWalker<Object>)this);
            whenFragment.getResult().accept((SemanticQueryWalker<Object>)this);
        }
        if (expression.getOtherwise() != null) {
            expression.getOtherwise().accept((SemanticQueryWalker<Object>)this);
        }
        return expression;
    }
    
    @Override
    public Object visitAny(final SqmAny<?> sqmAny) {
        sqmAny.getSubquery().accept((SemanticQueryWalker<Object>)this);
        return sqmAny;
    }
    
    @Override
    public Object visitEvery(final SqmEvery<?> sqmEvery) {
        sqmEvery.getSubquery().accept((SemanticQueryWalker<Object>)this);
        return sqmEvery;
    }
    
    @Override
    public Object visitSummarization(final SqmSummarization<?> sqmSummarization) {
        sqmSummarization.getGroupings().forEach(e -> e.accept(this));
        return sqmSummarization;
    }
    
    @Override
    public Object visitSearchedCaseExpression(final SqmCaseSearched<?> expression) {
        for (final SqmCaseSearched.WhenFragment<?> whenFragment : expression.getWhenFragments()) {
            whenFragment.getPredicate().accept((SemanticQueryWalker<Object>)this);
            whenFragment.getResult().accept((SemanticQueryWalker<Object>)this);
        }
        if (expression.getOtherwise() != null) {
            expression.getOtherwise().accept((SemanticQueryWalker<Object>)this);
        }
        return expression;
    }
    
    @Override
    public Object visitDynamicInstantiation(final SqmDynamicInstantiation<?> sqmDynamicInstantiation) {
        sqmDynamicInstantiation.getArguments().forEach(e -> e.getSelectableNode().accept((SemanticQueryWalker)this));
        return sqmDynamicInstantiation;
    }
    
    @Override
    public Object visitFullyQualifiedClass(final Class<?> namedClass) {
        throw new UnsupportedOperationException("Not supported");
    }
    
    @Override
    public Object visitEnumLiteral(final SqmEnumLiteral<?> sqmEnumLiteral) {
        return sqmEnumLiteral;
    }
    
    @Override
    public Object visitFieldLiteral(final SqmFieldLiteral<?> sqmFieldLiteral) {
        return sqmFieldLiteral;
    }
    
    @Override
    public Object visitAsWrapperExpression(final AsWrapperSqmExpression<?> expression) {
        expression.getExpression().accept((SemanticQueryWalker<Object>)this);
        return expression;
    }
}
