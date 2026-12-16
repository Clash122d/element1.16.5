// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.AsWrapperSqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapEntryReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollectionSize;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmJunctionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmGroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmByUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmToDuration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCoalesce;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOverflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmWindow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmStar;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDistinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFormat;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmSummarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEvery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSearched;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSimple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmBinaryArithmetic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmHqlNumericLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFieldLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEnumLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmJpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedRootJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCteJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmDerivedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSingularJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedSingularJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedBagJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBagJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedPluralPartJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralPartJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCteRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmDerivedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmAssignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmSetClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;

public interface SemanticQueryWalker<T>
{
    T visitUpdateStatement(final SqmUpdateStatement<?> p0);
    
    T visitSetClause(final SqmSetClause p0);
    
    T visitAssignment(final SqmAssignment<?> p0);
    
    T visitInsertSelectStatement(final SqmInsertSelectStatement<?> p0);
    
    T visitInsertValuesStatement(final SqmInsertValuesStatement<?> p0);
    
    T visitConflictClause(final SqmConflictClause<?> p0);
    
    T visitDeleteStatement(final SqmDeleteStatement<?> p0);
    
    T visitSelectStatement(final SqmSelectStatement<?> p0);
    
    T visitCteStatement(final SqmCteStatement<?> p0);
    
    T visitCteContainer(final SqmCteContainer p0);
    
    T visitFromClause(final SqmFromClause p0);
    
    T visitRootPath(final SqmRoot<?> p0);
    
    T visitRootDerived(final SqmDerivedRoot<?> p0);
    
    T visitRootCte(final SqmCteRoot<?> p0);
    
    T visitCrossJoin(final SqmCrossJoin<?> p0);
    
    T visitPluralPartJoin(final SqmPluralPartJoin<?, ?> p0);
    
    T visitQualifiedEntityJoin(final SqmEntityJoin<?> p0);
    
    T visitQualifiedAttributeJoin(final SqmAttributeJoin<?, ?> p0);
    
    default T visitCorrelatedCrossJoin(final SqmCorrelatedCrossJoin<?> join) {
        return this.visitCrossJoin(join);
    }
    
    default T visitCorrelatedEntityJoin(final SqmCorrelatedEntityJoin<?> join) {
        return this.visitQualifiedEntityJoin(join);
    }
    
    default T visitCorrelatedPluralPartJoin(final SqmCorrelatedPluralPartJoin<?, ?> join) {
        return this.visitPluralPartJoin(join);
    }
    
    default T visitBagJoin(final SqmBagJoin<?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    default T visitCorrelatedBagJoin(final SqmCorrelatedBagJoin<?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    default T visitCorrelatedListJoin(final SqmCorrelatedListJoin<?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    default T visitCorrelatedMapJoin(final SqmCorrelatedMapJoin<?, ?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    default T visitCorrelatedSetJoin(final SqmCorrelatedSetJoin<?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    default T visitCorrelatedSingularJoin(final SqmCorrelatedSingularJoin<?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    default T visitListJoin(final SqmListJoin<?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    default T visitMapJoin(final SqmMapJoin<?, ?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    default T visitSetJoin(final SqmSetJoin<?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    default T visitSingularJoin(final SqmSingularJoin<?, ?> join) {
        return this.visitQualifiedAttributeJoin(join);
    }
    
    T visitQualifiedDerivedJoin(final SqmDerivedJoin<?> p0);
    
    T visitQualifiedCteJoin(final SqmCteJoin<?> p0);
    
    T visitBasicValuedPath(final SqmBasicValuedSimplePath<?> p0);
    
    T visitEmbeddableValuedPath(final SqmEmbeddedValuedSimplePath<?> p0);
    
    T visitAnyValuedValuedPath(final SqmAnyValuedSimplePath<?> p0);
    
    T visitNonAggregatedCompositeValuedPath(final NonAggregatedCompositeSimplePath<?> p0);
    
    T visitEntityValuedPath(final SqmEntityValuedSimplePath<?> p0);
    
    T visitPluralValuedPath(final SqmPluralValuedSimplePath<?> p0);
    
    T visitFkExpression(final SqmFkExpression<?> p0);
    
    T visitDiscriminatorPath(final DiscriminatorSqmPath<?> p0);
    
    T visitIndexedPluralAccessPath(final SqmIndexedCollectionAccessPath<?> p0);
    
    T visitElementAggregateFunction(final SqmElementAggregateFunction<?> p0);
    
    T visitIndexAggregateFunction(final SqmIndexAggregateFunction<?> p0);
    
    T visitFunctionPath(final SqmFunctionPath<?> p0);
    
    T visitTreatedPath(final SqmTreatedPath<?, ?> p0);
    
    T visitCorrelation(final SqmCorrelation<?, ?> p0);
    
    default T visitCorrelatedRootJoin(final SqmCorrelatedRootJoin<?> correlatedRootJoin) {
        return this.visitCorrelation(correlatedRootJoin);
    }
    
    default T visitCorrelatedRoot(final SqmCorrelatedRoot<?> correlatedRoot) {
        return this.visitCorrelation(correlatedRoot);
    }
    
    T visitQueryGroup(final SqmQueryGroup<?> p0);
    
    T visitQuerySpec(final SqmQuerySpec<?> p0);
    
    T visitSelectClause(final SqmSelectClause p0);
    
    T visitSelection(final SqmSelection<?> p0);
    
    T visitValues(final SqmValues p0);
    
    T visitGroupByClause(final List<SqmExpression<?>> p0);
    
    T visitHavingClause(final SqmPredicate p0);
    
    T visitDynamicInstantiation(final SqmDynamicInstantiation<?> p0);
    
    T visitJpaCompoundSelection(final SqmJpaCompoundSelection<?> p0);
    
    T visitLiteral(final SqmLiteral<?> p0);
    
    T visitEnumLiteral(final SqmEnumLiteral<?> p0);
    
    T visitFieldLiteral(final SqmFieldLiteral<?> p0);
    
     <N extends Number> T visitHqlNumericLiteral(final SqmHqlNumericLiteral<N> p0);
    
    T visitTuple(final SqmTuple<?> p0);
    
    T visitCollation(final SqmCollation p0);
    
    T visitBinaryArithmeticExpression(final SqmBinaryArithmetic<?> p0);
    
    T visitSubQueryExpression(final SqmSubQuery<?> p0);
    
    T visitModifiedSubQueryExpression(final SqmModifiedSubQueryExpression<?> p0);
    
    T visitSimpleCaseExpression(final SqmCaseSimple<?, ?> p0);
    
    T visitSearchedCaseExpression(final SqmCaseSearched<?> p0);
    
    T visitAny(final SqmAny<?> p0);
    
    T visitEvery(final SqmEvery<?> p0);
    
    T visitSummarization(final SqmSummarization<?> p0);
    
    T visitPositionalParameterExpression(final SqmPositionalParameter<?> p0);
    
    T visitNamedParameterExpression(final SqmNamedParameter<?> p0);
    
    T visitJpaCriteriaParameter(final JpaCriteriaParameter<?> p0);
    
    T visitEntityTypeLiteralExpression(final SqmLiteralEntityType<?> p0);
    
    T visitEmbeddableTypeLiteralExpression(final SqmLiteralEmbeddableType<?> p0);
    
    T visitAnyDiscriminatorTypeExpression(final AnyDiscriminatorSqmPath<?> p0);
    
    T visitAnyDiscriminatorTypeValueExpression(final SqmAnyDiscriminatorValue<?> p0);
    
    T visitParameterizedEntityTypeExpression(final SqmParameterizedEntityType<?> p0);
    
    T visitUnaryOperationExpression(final SqmUnaryOperation<?> p0);
    
    T visitFunction(final SqmFunction<?> p0);
    
    T visitExtractUnit(final SqmExtractUnit<?> p0);
    
    T visitFormat(final SqmFormat p0);
    
    T visitCastTarget(final SqmCastTarget<?> p0);
    
    T visitTrimSpecification(final SqmTrimSpecification p0);
    
    T visitDistinct(final SqmDistinct<?> p0);
    
    T visitStar(final SqmStar p0);
    
    T visitOver(final SqmOver<?> p0);
    
    T visitWindow(final SqmWindow p0);
    
    T visitOverflow(final SqmOverflow<?> p0);
    
    T visitCoalesce(final SqmCoalesce<?> p0);
    
    T visitToDuration(final SqmToDuration<?> p0);
    
    T visitByUnit(final SqmByUnit p0);
    
    T visitDurationUnit(final SqmDurationUnit<?> p0);
    
    T visitWhereClause(final SqmWhereClause p0);
    
    T visitGroupedPredicate(final SqmGroupedPredicate p0);
    
    T visitJunctionPredicate(final SqmJunctionPredicate p0);
    
    T visitComparisonPredicate(final SqmComparisonPredicate p0);
    
    T visitIsEmptyPredicate(final SqmEmptinessPredicate p0);
    
    T visitIsNullPredicate(final SqmNullnessPredicate p0);
    
    T visitIsTruePredicate(final SqmTruthnessPredicate p0);
    
    T visitBetweenPredicate(final SqmBetweenPredicate p0);
    
    T visitLikePredicate(final SqmLikePredicate p0);
    
    T visitMemberOfPredicate(final SqmMemberOfPredicate p0);
    
    T visitNegatedPredicate(final SqmNegatedPredicate p0);
    
    T visitInListPredicate(final SqmInListPredicate<?> p0);
    
    T visitInSubQueryPredicate(final SqmInSubQueryPredicate<?> p0);
    
    T visitBooleanExpressionPredicate(final SqmBooleanExpressionPredicate p0);
    
    T visitExistsPredicate(final SqmExistsPredicate p0);
    
    T visitOrderByClause(final SqmOrderByClause p0);
    
    T visitSortSpecification(final SqmSortSpecification p0);
    
    T visitOffsetExpression(final SqmExpression<?> p0);
    
    T visitFetchExpression(final SqmExpression<?> p0);
    
    T visitPluralAttributeSizeFunction(final SqmCollectionSize p0);
    
    T visitMapEntryFunction(final SqmMapEntryReference<?, ?> p0);
    
    T visitFullyQualifiedClass(final Class<?> p0);
    
    T visitAsWrapperExpression(final AsWrapperSqmExpression<?> p0);
}
