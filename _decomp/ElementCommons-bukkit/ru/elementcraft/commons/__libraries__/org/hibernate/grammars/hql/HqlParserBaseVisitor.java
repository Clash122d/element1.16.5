// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.RuleNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;

public class HqlParserBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements HqlParserVisitor<T>
{
    @Override
    public T visitStatement(final HqlParser.StatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSelectStatement(final HqlParser.SelectStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSubquery(final HqlParser.SubqueryContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTargetEntity(final HqlParser.TargetEntityContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDeleteStatement(final HqlParser.DeleteStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitUpdateStatement(final HqlParser.UpdateStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSetClause(final HqlParser.SetClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAssignment(final HqlParser.AssignmentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitInsertStatement(final HqlParser.InsertStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTargetFields(final HqlParser.TargetFieldsContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitValuesList(final HqlParser.ValuesListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitValues(final HqlParser.ValuesContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitConflictClause(final HqlParser.ConflictClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitConflictTarget(final HqlParser.ConflictTargetContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitConflictAction(final HqlParser.ConflictActionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitWithClause(final HqlParser.WithClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCte(final HqlParser.CteContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCteAttributes(final HqlParser.CteAttributesContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSearchClause(final HqlParser.SearchClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSearchSpecifications(final HqlParser.SearchSpecificationsContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSearchSpecification(final HqlParser.SearchSpecificationContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCycleClause(final HqlParser.CycleClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSimpleQueryGroup(final HqlParser.SimpleQueryGroupContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSetQueryGroup(final HqlParser.SetQueryGroupContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitQuerySpecExpression(final HqlParser.QuerySpecExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNestedQueryExpression(final HqlParser.NestedQueryExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitQueryOrderExpression(final HqlParser.QueryOrderExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSetOperator(final HqlParser.SetOperatorContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitQueryOrder(final HqlParser.QueryOrderContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitQuery(final HqlParser.QueryContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFromClause(final HqlParser.FromClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityWithJoins(final HqlParser.EntityWithJoinsContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitRootEntity(final HqlParser.RootEntityContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitRootSubquery(final HqlParser.RootSubqueryContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityName(final HqlParser.EntityNameContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitVariable(final HqlParser.VariableContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCrossJoin(final HqlParser.CrossJoinContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJpaCollectionJoin(final HqlParser.JpaCollectionJoinContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJoin(final HqlParser.JoinContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJoinType(final HqlParser.JoinTypeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJoinPath(final HqlParser.JoinPathContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJoinSubquery(final HqlParser.JoinSubqueryContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJoinRestriction(final HqlParser.JoinRestrictionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSelectClause(final HqlParser.SelectClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSelectionList(final HqlParser.SelectionListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSelection(final HqlParser.SelectionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSelectExpression(final HqlParser.SelectExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitMapEntrySelection(final HqlParser.MapEntrySelectionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitInstantiation(final HqlParser.InstantiationContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitInstantiationTarget(final HqlParser.InstantiationTargetContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitInstantiationArguments(final HqlParser.InstantiationArgumentsContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitInstantiationArgument(final HqlParser.InstantiationArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitInstantiationArgumentExpression(final HqlParser.InstantiationArgumentExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJpaSelectObjectSyntax(final HqlParser.JpaSelectObjectSyntaxContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSimplePath(final HqlParser.SimplePathContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSimplePathElement(final HqlParser.SimplePathElementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPath(final HqlParser.PathContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPathContinuation(final HqlParser.PathContinuationContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSyntacticDomainPath(final HqlParser.SyntacticDomainPathContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGeneralPathFragment(final HqlParser.GeneralPathFragmentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIndexedPathAccessFragment(final HqlParser.IndexedPathAccessFragmentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSlicedPathAccessFragment(final HqlParser.SlicedPathAccessFragmentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTreatedNavigablePath(final HqlParser.TreatedNavigablePathContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCollectionValueNavigablePath(final HqlParser.CollectionValueNavigablePathContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitMapKeyNavigablePath(final HqlParser.MapKeyNavigablePathContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGroupByClause(final HqlParser.GroupByClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGroupByExpression(final HqlParser.GroupByExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitHavingClause(final HqlParser.HavingClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOrderByClause(final HqlParser.OrderByClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOrderByFragment(final HqlParser.OrderByFragmentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSortSpecification(final HqlParser.SortSpecificationContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNullsPrecedence(final HqlParser.NullsPrecedenceContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSortExpression(final HqlParser.SortExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSortDirection(final HqlParser.SortDirectionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCollateFunction(final HqlParser.CollateFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCollation(final HqlParser.CollationContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLimitClause(final HqlParser.LimitClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOffsetClause(final HqlParser.OffsetClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFetchClause(final HqlParser.FetchClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFetchCountOrPercent(final HqlParser.FetchCountOrPercentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitParameterOrIntegerLiteral(final HqlParser.ParameterOrIntegerLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitParameterOrNumberLiteral(final HqlParser.ParameterOrNumberLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitWhereClause(final HqlParser.WhereClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIsDistinctFromPredicate(final HqlParser.IsDistinctFromPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitContainsPredicate(final HqlParser.ContainsPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitBetweenPredicate(final HqlParser.BetweenPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitExistsPredicate(final HqlParser.ExistsPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAndPredicate(final HqlParser.AndPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIsFalsePredicate(final HqlParser.IsFalsePredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGroupedPredicate(final HqlParser.GroupedPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLikePredicate(final HqlParser.LikePredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitInPredicate(final HqlParser.InPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIncludesPredicate(final HqlParser.IncludesPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitComparisonPredicate(final HqlParser.ComparisonPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitExistsCollectionPartPredicate(final HqlParser.ExistsCollectionPartPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNegatedPredicate(final HqlParser.NegatedPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitBooleanExpressionPredicate(final HqlParser.BooleanExpressionPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOrPredicate(final HqlParser.OrPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitMemberOfPredicate(final HqlParser.MemberOfPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIsEmptyPredicate(final HqlParser.IsEmptyPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIsNullPredicate(final HqlParser.IsNullPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIsTruePredicate(final HqlParser.IsTruePredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIntersectsPredicate(final HqlParser.IntersectsPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitComparisonOperator(final HqlParser.ComparisonOperatorContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPersistentCollectionReferenceInList(final HqlParser.PersistentCollectionReferenceInListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitExplicitTupleInList(final HqlParser.ExplicitTupleInListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSubqueryInList(final HqlParser.SubqueryInListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitParamInList(final HqlParser.ParamInListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitArrayInList(final HqlParser.ArrayInListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLikeEscape(final HqlParser.LikeEscapeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAdditionExpression(final HqlParser.AdditionExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFromDurationExpression(final HqlParser.FromDurationExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitBarePrimaryExpression(final HqlParser.BarePrimaryExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTupleExpression(final HqlParser.TupleExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitUnaryExpression(final HqlParser.UnaryExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGroupedExpression(final HqlParser.GroupedExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitConcatenationExpression(final HqlParser.ConcatenationExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitMultiplicationExpression(final HqlParser.MultiplicationExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitToDurationExpression(final HqlParser.ToDurationExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSubqueryExpression(final HqlParser.SubqueryExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitUnaryNumericLiteralExpression(final HqlParser.UnaryNumericLiteralExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCaseExpression(final HqlParser.CaseExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLiteralExpression(final HqlParser.LiteralExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitParameterExpression(final HqlParser.ParameterExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityTypeExpression(final HqlParser.EntityTypeExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityIdExpression(final HqlParser.EntityIdExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityVersionExpression(final HqlParser.EntityVersionExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityNaturalIdExpression(final HqlParser.EntityNaturalIdExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSyntacticPathExpression(final HqlParser.SyntacticPathExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFunctionExpression(final HqlParser.FunctionExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGeneralPathExpression(final HqlParser.GeneralPathExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitExpressionOrPredicate(final HqlParser.ExpressionOrPredicateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCollectionQuantifier(final HqlParser.CollectionQuantifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitElementValueQuantifier(final HqlParser.ElementValueQuantifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIndexKeyQuantifier(final HqlParser.IndexKeyQuantifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitElementsValuesQuantifier(final HqlParser.ElementsValuesQuantifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIndicesKeysQuantifier(final HqlParser.IndicesKeysQuantifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitMultiplicativeOperator(final HqlParser.MultiplicativeOperatorContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAdditiveOperator(final HqlParser.AdditiveOperatorContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSignOperator(final HqlParser.SignOperatorContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityTypeReference(final HqlParser.EntityTypeReferenceContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityIdReference(final HqlParser.EntityIdReferenceContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityVersionReference(final HqlParser.EntityVersionReferenceContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEntityNaturalIdReference(final HqlParser.EntityNaturalIdReferenceContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitToOneFkReference(final HqlParser.ToOneFkReferenceContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCaseList(final HqlParser.CaseListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSimpleCaseList(final HqlParser.SimpleCaseListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSimpleCaseWhen(final HqlParser.SimpleCaseWhenContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCaseOtherwise(final HqlParser.CaseOtherwiseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSearchedCaseList(final HqlParser.SearchedCaseListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSearchedCaseWhen(final HqlParser.SearchedCaseWhenContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLiteral(final HqlParser.LiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitBooleanLiteral(final HqlParser.BooleanLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNumericLiteral(final HqlParser.NumericLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitBinaryLiteral(final HqlParser.BinaryLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTemporalLiteral(final HqlParser.TemporalLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDateTimeLiteral(final HqlParser.DateTimeLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLocalDateTimeLiteral(final HqlParser.LocalDateTimeLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitZonedDateTimeLiteral(final HqlParser.ZonedDateTimeLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOffsetDateTimeLiteral(final HqlParser.OffsetDateTimeLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDateLiteral(final HqlParser.DateLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTimeLiteral(final HqlParser.TimeLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDateTime(final HqlParser.DateTimeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLocalDateTime(final HqlParser.LocalDateTimeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitZonedDateTime(final HqlParser.ZonedDateTimeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOffsetDateTime(final HqlParser.OffsetDateTimeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOffsetDateTimeWithMinutes(final HqlParser.OffsetDateTimeWithMinutesContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDate(final HqlParser.DateContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTime(final HqlParser.TimeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOffset(final HqlParser.OffsetContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOffsetWithMinutes(final HqlParser.OffsetWithMinutesContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitYear(final HqlParser.YearContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitMonth(final HqlParser.MonthContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDay(final HqlParser.DayContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitHour(final HqlParser.HourContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitMinute(final HqlParser.MinuteContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSecond(final HqlParser.SecondContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitZoneId(final HqlParser.ZoneIdContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJdbcTimestampLiteral(final HqlParser.JdbcTimestampLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJdbcDateLiteral(final HqlParser.JdbcDateLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJdbcTimeLiteral(final HqlParser.JdbcTimeLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGenericTemporalLiteralText(final HqlParser.GenericTemporalLiteralTextContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitArrayLiteral(final HqlParser.ArrayLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGeneralizedLiteral(final HqlParser.GeneralizedLiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGeneralizedLiteralType(final HqlParser.GeneralizedLiteralTypeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGeneralizedLiteralText(final HqlParser.GeneralizedLiteralTextContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNamedParameter(final HqlParser.NamedParameterContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPositionalParameter(final HqlParser.PositionalParameterContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFunction(final HqlParser.FunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJpaNonstandardFunction(final HqlParser.JpaNonstandardFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitJpaNonstandardFunctionName(final HqlParser.JpaNonstandardFunctionNameContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitColumnFunction(final HqlParser.ColumnFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGenericFunction(final HqlParser.GenericFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGenericFunctionName(final HqlParser.GenericFunctionNameContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitGenericFunctionArguments(final HqlParser.GenericFunctionArgumentsContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCollectionSizeFunction(final HqlParser.CollectionSizeFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitElementAggregateFunction(final HqlParser.ElementAggregateFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIndexAggregateFunction(final HqlParser.IndexAggregateFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCollectionFunctionMisuse(final HqlParser.CollectionFunctionMisuseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAggregateFunction(final HqlParser.AggregateFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEveryFunction(final HqlParser.EveryFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAnyFunction(final HqlParser.AnyFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEveryAllQuantifier(final HqlParser.EveryAllQuantifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAnySomeQuantifier(final HqlParser.AnySomeQuantifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitListaggFunction(final HqlParser.ListaggFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOnOverflowClause(final HqlParser.OnOverflowClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitWithinGroupClause(final HqlParser.WithinGroupClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFilterClause(final HqlParser.FilterClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNullsClause(final HqlParser.NullsClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNthSideClause(final HqlParser.NthSideClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOverClause(final HqlParser.OverClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPartitionClause(final HqlParser.PartitionClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFrameClause(final HqlParser.FrameClauseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFrameStart(final HqlParser.FrameStartContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFrameEnd(final HqlParser.FrameEndContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFrameExclusion(final HqlParser.FrameExclusionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitStandardFunction(final HqlParser.StandardFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCastFunction(final HqlParser.CastFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCastTarget(final HqlParser.CastTargetContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCastTargetType(final HqlParser.CastTargetTypeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSubstringFunction(final HqlParser.SubstringFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSubstringFunctionStartArgument(final HqlParser.SubstringFunctionStartArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSubstringFunctionLengthArgument(final HqlParser.SubstringFunctionLengthArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTrimFunction(final HqlParser.TrimFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTrimSpecification(final HqlParser.TrimSpecificationContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTrimCharacter(final HqlParser.TrimCharacterContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPadFunction(final HqlParser.PadFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPadSpecification(final HqlParser.PadSpecificationContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPadCharacter(final HqlParser.PadCharacterContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPadLength(final HqlParser.PadLengthContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOverlayFunction(final HqlParser.OverlayFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOverlayFunctionStringArgument(final HqlParser.OverlayFunctionStringArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOverlayFunctionReplacementArgument(final HqlParser.OverlayFunctionReplacementArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOverlayFunctionStartArgument(final HqlParser.OverlayFunctionStartArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOverlayFunctionLengthArgument(final HqlParser.OverlayFunctionLengthArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCurrentDateFunction(final HqlParser.CurrentDateFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCurrentTimeFunction(final HqlParser.CurrentTimeFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCurrentTimestampFunction(final HqlParser.CurrentTimestampFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitInstantFunction(final HqlParser.InstantFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLocalDateTimeFunction(final HqlParser.LocalDateTimeFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitOffsetDateTimeFunction(final HqlParser.OffsetDateTimeFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLocalDateFunction(final HqlParser.LocalDateFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLocalTimeFunction(final HqlParser.LocalTimeFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFormatFunction(final HqlParser.FormatFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFormat(final HqlParser.FormatContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitExtractFunction(final HqlParser.ExtractFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTruncFunction(final HqlParser.TruncFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitExtractField(final HqlParser.ExtractFieldContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDatetimeField(final HqlParser.DatetimeFieldContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDayField(final HqlParser.DayFieldContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitWeekField(final HqlParser.WeekFieldContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTimeZoneField(final HqlParser.TimeZoneFieldContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDateOrTimeField(final HqlParser.DateOrTimeFieldContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPositionFunction(final HqlParser.PositionFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPositionFunctionPatternArgument(final HqlParser.PositionFunctionPatternArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPositionFunctionStringArgument(final HqlParser.PositionFunctionStringArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCube(final HqlParser.CubeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitRollup(final HqlParser.RollupContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNakedIdentifier(final HqlParser.NakedIdentifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIdentifier(final HqlParser.IdentifierContext ctx) {
        return this.visitChildren(ctx);
    }
}
