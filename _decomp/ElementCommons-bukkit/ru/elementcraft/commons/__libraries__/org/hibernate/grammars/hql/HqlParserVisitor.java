// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;

public interface HqlParserVisitor<T> extends ParseTreeVisitor<T>
{
    T visitStatement(final HqlParser.StatementContext p0);
    
    T visitSelectStatement(final HqlParser.SelectStatementContext p0);
    
    T visitSubquery(final HqlParser.SubqueryContext p0);
    
    T visitTargetEntity(final HqlParser.TargetEntityContext p0);
    
    T visitDeleteStatement(final HqlParser.DeleteStatementContext p0);
    
    T visitUpdateStatement(final HqlParser.UpdateStatementContext p0);
    
    T visitSetClause(final HqlParser.SetClauseContext p0);
    
    T visitAssignment(final HqlParser.AssignmentContext p0);
    
    T visitInsertStatement(final HqlParser.InsertStatementContext p0);
    
    T visitTargetFields(final HqlParser.TargetFieldsContext p0);
    
    T visitValuesList(final HqlParser.ValuesListContext p0);
    
    T visitValues(final HqlParser.ValuesContext p0);
    
    T visitConflictClause(final HqlParser.ConflictClauseContext p0);
    
    T visitConflictTarget(final HqlParser.ConflictTargetContext p0);
    
    T visitConflictAction(final HqlParser.ConflictActionContext p0);
    
    T visitWithClause(final HqlParser.WithClauseContext p0);
    
    T visitCte(final HqlParser.CteContext p0);
    
    T visitCteAttributes(final HqlParser.CteAttributesContext p0);
    
    T visitSearchClause(final HqlParser.SearchClauseContext p0);
    
    T visitSearchSpecifications(final HqlParser.SearchSpecificationsContext p0);
    
    T visitSearchSpecification(final HqlParser.SearchSpecificationContext p0);
    
    T visitCycleClause(final HqlParser.CycleClauseContext p0);
    
    T visitSimpleQueryGroup(final HqlParser.SimpleQueryGroupContext p0);
    
    T visitSetQueryGroup(final HqlParser.SetQueryGroupContext p0);
    
    T visitQuerySpecExpression(final HqlParser.QuerySpecExpressionContext p0);
    
    T visitNestedQueryExpression(final HqlParser.NestedQueryExpressionContext p0);
    
    T visitQueryOrderExpression(final HqlParser.QueryOrderExpressionContext p0);
    
    T visitSetOperator(final HqlParser.SetOperatorContext p0);
    
    T visitQueryOrder(final HqlParser.QueryOrderContext p0);
    
    T visitQuery(final HqlParser.QueryContext p0);
    
    T visitFromClause(final HqlParser.FromClauseContext p0);
    
    T visitEntityWithJoins(final HqlParser.EntityWithJoinsContext p0);
    
    T visitRootEntity(final HqlParser.RootEntityContext p0);
    
    T visitRootSubquery(final HqlParser.RootSubqueryContext p0);
    
    T visitEntityName(final HqlParser.EntityNameContext p0);
    
    T visitVariable(final HqlParser.VariableContext p0);
    
    T visitCrossJoin(final HqlParser.CrossJoinContext p0);
    
    T visitJpaCollectionJoin(final HqlParser.JpaCollectionJoinContext p0);
    
    T visitJoin(final HqlParser.JoinContext p0);
    
    T visitJoinType(final HqlParser.JoinTypeContext p0);
    
    T visitJoinPath(final HqlParser.JoinPathContext p0);
    
    T visitJoinSubquery(final HqlParser.JoinSubqueryContext p0);
    
    T visitJoinRestriction(final HqlParser.JoinRestrictionContext p0);
    
    T visitSelectClause(final HqlParser.SelectClauseContext p0);
    
    T visitSelectionList(final HqlParser.SelectionListContext p0);
    
    T visitSelection(final HqlParser.SelectionContext p0);
    
    T visitSelectExpression(final HqlParser.SelectExpressionContext p0);
    
    T visitMapEntrySelection(final HqlParser.MapEntrySelectionContext p0);
    
    T visitInstantiation(final HqlParser.InstantiationContext p0);
    
    T visitInstantiationTarget(final HqlParser.InstantiationTargetContext p0);
    
    T visitInstantiationArguments(final HqlParser.InstantiationArgumentsContext p0);
    
    T visitInstantiationArgument(final HqlParser.InstantiationArgumentContext p0);
    
    T visitInstantiationArgumentExpression(final HqlParser.InstantiationArgumentExpressionContext p0);
    
    T visitJpaSelectObjectSyntax(final HqlParser.JpaSelectObjectSyntaxContext p0);
    
    T visitSimplePath(final HqlParser.SimplePathContext p0);
    
    T visitSimplePathElement(final HqlParser.SimplePathElementContext p0);
    
    T visitPath(final HqlParser.PathContext p0);
    
    T visitPathContinuation(final HqlParser.PathContinuationContext p0);
    
    T visitSyntacticDomainPath(final HqlParser.SyntacticDomainPathContext p0);
    
    T visitGeneralPathFragment(final HqlParser.GeneralPathFragmentContext p0);
    
    T visitIndexedPathAccessFragment(final HqlParser.IndexedPathAccessFragmentContext p0);
    
    T visitSlicedPathAccessFragment(final HqlParser.SlicedPathAccessFragmentContext p0);
    
    T visitTreatedNavigablePath(final HqlParser.TreatedNavigablePathContext p0);
    
    T visitCollectionValueNavigablePath(final HqlParser.CollectionValueNavigablePathContext p0);
    
    T visitMapKeyNavigablePath(final HqlParser.MapKeyNavigablePathContext p0);
    
    T visitGroupByClause(final HqlParser.GroupByClauseContext p0);
    
    T visitGroupByExpression(final HqlParser.GroupByExpressionContext p0);
    
    T visitHavingClause(final HqlParser.HavingClauseContext p0);
    
    T visitOrderByClause(final HqlParser.OrderByClauseContext p0);
    
    T visitOrderByFragment(final HqlParser.OrderByFragmentContext p0);
    
    T visitSortSpecification(final HqlParser.SortSpecificationContext p0);
    
    T visitNullsPrecedence(final HqlParser.NullsPrecedenceContext p0);
    
    T visitSortExpression(final HqlParser.SortExpressionContext p0);
    
    T visitSortDirection(final HqlParser.SortDirectionContext p0);
    
    T visitCollateFunction(final HqlParser.CollateFunctionContext p0);
    
    T visitCollation(final HqlParser.CollationContext p0);
    
    T visitLimitClause(final HqlParser.LimitClauseContext p0);
    
    T visitOffsetClause(final HqlParser.OffsetClauseContext p0);
    
    T visitFetchClause(final HqlParser.FetchClauseContext p0);
    
    T visitFetchCountOrPercent(final HqlParser.FetchCountOrPercentContext p0);
    
    T visitParameterOrIntegerLiteral(final HqlParser.ParameterOrIntegerLiteralContext p0);
    
    T visitParameterOrNumberLiteral(final HqlParser.ParameterOrNumberLiteralContext p0);
    
    T visitWhereClause(final HqlParser.WhereClauseContext p0);
    
    T visitIsDistinctFromPredicate(final HqlParser.IsDistinctFromPredicateContext p0);
    
    T visitContainsPredicate(final HqlParser.ContainsPredicateContext p0);
    
    T visitBetweenPredicate(final HqlParser.BetweenPredicateContext p0);
    
    T visitExistsPredicate(final HqlParser.ExistsPredicateContext p0);
    
    T visitAndPredicate(final HqlParser.AndPredicateContext p0);
    
    T visitIsFalsePredicate(final HqlParser.IsFalsePredicateContext p0);
    
    T visitGroupedPredicate(final HqlParser.GroupedPredicateContext p0);
    
    T visitLikePredicate(final HqlParser.LikePredicateContext p0);
    
    T visitInPredicate(final HqlParser.InPredicateContext p0);
    
    T visitIncludesPredicate(final HqlParser.IncludesPredicateContext p0);
    
    T visitComparisonPredicate(final HqlParser.ComparisonPredicateContext p0);
    
    T visitExistsCollectionPartPredicate(final HqlParser.ExistsCollectionPartPredicateContext p0);
    
    T visitNegatedPredicate(final HqlParser.NegatedPredicateContext p0);
    
    T visitBooleanExpressionPredicate(final HqlParser.BooleanExpressionPredicateContext p0);
    
    T visitOrPredicate(final HqlParser.OrPredicateContext p0);
    
    T visitMemberOfPredicate(final HqlParser.MemberOfPredicateContext p0);
    
    T visitIsEmptyPredicate(final HqlParser.IsEmptyPredicateContext p0);
    
    T visitIsNullPredicate(final HqlParser.IsNullPredicateContext p0);
    
    T visitIsTruePredicate(final HqlParser.IsTruePredicateContext p0);
    
    T visitIntersectsPredicate(final HqlParser.IntersectsPredicateContext p0);
    
    T visitComparisonOperator(final HqlParser.ComparisonOperatorContext p0);
    
    T visitPersistentCollectionReferenceInList(final HqlParser.PersistentCollectionReferenceInListContext p0);
    
    T visitExplicitTupleInList(final HqlParser.ExplicitTupleInListContext p0);
    
    T visitSubqueryInList(final HqlParser.SubqueryInListContext p0);
    
    T visitParamInList(final HqlParser.ParamInListContext p0);
    
    T visitArrayInList(final HqlParser.ArrayInListContext p0);
    
    T visitLikeEscape(final HqlParser.LikeEscapeContext p0);
    
    T visitAdditionExpression(final HqlParser.AdditionExpressionContext p0);
    
    T visitFromDurationExpression(final HqlParser.FromDurationExpressionContext p0);
    
    T visitBarePrimaryExpression(final HqlParser.BarePrimaryExpressionContext p0);
    
    T visitTupleExpression(final HqlParser.TupleExpressionContext p0);
    
    T visitUnaryExpression(final HqlParser.UnaryExpressionContext p0);
    
    T visitGroupedExpression(final HqlParser.GroupedExpressionContext p0);
    
    T visitConcatenationExpression(final HqlParser.ConcatenationExpressionContext p0);
    
    T visitMultiplicationExpression(final HqlParser.MultiplicationExpressionContext p0);
    
    T visitToDurationExpression(final HqlParser.ToDurationExpressionContext p0);
    
    T visitSubqueryExpression(final HqlParser.SubqueryExpressionContext p0);
    
    T visitUnaryNumericLiteralExpression(final HqlParser.UnaryNumericLiteralExpressionContext p0);
    
    T visitCaseExpression(final HqlParser.CaseExpressionContext p0);
    
    T visitLiteralExpression(final HqlParser.LiteralExpressionContext p0);
    
    T visitParameterExpression(final HqlParser.ParameterExpressionContext p0);
    
    T visitEntityTypeExpression(final HqlParser.EntityTypeExpressionContext p0);
    
    T visitEntityIdExpression(final HqlParser.EntityIdExpressionContext p0);
    
    T visitEntityVersionExpression(final HqlParser.EntityVersionExpressionContext p0);
    
    T visitEntityNaturalIdExpression(final HqlParser.EntityNaturalIdExpressionContext p0);
    
    T visitSyntacticPathExpression(final HqlParser.SyntacticPathExpressionContext p0);
    
    T visitFunctionExpression(final HqlParser.FunctionExpressionContext p0);
    
    T visitGeneralPathExpression(final HqlParser.GeneralPathExpressionContext p0);
    
    T visitExpressionOrPredicate(final HqlParser.ExpressionOrPredicateContext p0);
    
    T visitCollectionQuantifier(final HqlParser.CollectionQuantifierContext p0);
    
    T visitElementValueQuantifier(final HqlParser.ElementValueQuantifierContext p0);
    
    T visitIndexKeyQuantifier(final HqlParser.IndexKeyQuantifierContext p0);
    
    T visitElementsValuesQuantifier(final HqlParser.ElementsValuesQuantifierContext p0);
    
    T visitIndicesKeysQuantifier(final HqlParser.IndicesKeysQuantifierContext p0);
    
    T visitMultiplicativeOperator(final HqlParser.MultiplicativeOperatorContext p0);
    
    T visitAdditiveOperator(final HqlParser.AdditiveOperatorContext p0);
    
    T visitSignOperator(final HqlParser.SignOperatorContext p0);
    
    T visitEntityTypeReference(final HqlParser.EntityTypeReferenceContext p0);
    
    T visitEntityIdReference(final HqlParser.EntityIdReferenceContext p0);
    
    T visitEntityVersionReference(final HqlParser.EntityVersionReferenceContext p0);
    
    T visitEntityNaturalIdReference(final HqlParser.EntityNaturalIdReferenceContext p0);
    
    T visitToOneFkReference(final HqlParser.ToOneFkReferenceContext p0);
    
    T visitCaseList(final HqlParser.CaseListContext p0);
    
    T visitSimpleCaseList(final HqlParser.SimpleCaseListContext p0);
    
    T visitSimpleCaseWhen(final HqlParser.SimpleCaseWhenContext p0);
    
    T visitCaseOtherwise(final HqlParser.CaseOtherwiseContext p0);
    
    T visitSearchedCaseList(final HqlParser.SearchedCaseListContext p0);
    
    T visitSearchedCaseWhen(final HqlParser.SearchedCaseWhenContext p0);
    
    T visitLiteral(final HqlParser.LiteralContext p0);
    
    T visitBooleanLiteral(final HqlParser.BooleanLiteralContext p0);
    
    T visitNumericLiteral(final HqlParser.NumericLiteralContext p0);
    
    T visitBinaryLiteral(final HqlParser.BinaryLiteralContext p0);
    
    T visitTemporalLiteral(final HqlParser.TemporalLiteralContext p0);
    
    T visitDateTimeLiteral(final HqlParser.DateTimeLiteralContext p0);
    
    T visitLocalDateTimeLiteral(final HqlParser.LocalDateTimeLiteralContext p0);
    
    T visitZonedDateTimeLiteral(final HqlParser.ZonedDateTimeLiteralContext p0);
    
    T visitOffsetDateTimeLiteral(final HqlParser.OffsetDateTimeLiteralContext p0);
    
    T visitDateLiteral(final HqlParser.DateLiteralContext p0);
    
    T visitTimeLiteral(final HqlParser.TimeLiteralContext p0);
    
    T visitDateTime(final HqlParser.DateTimeContext p0);
    
    T visitLocalDateTime(final HqlParser.LocalDateTimeContext p0);
    
    T visitZonedDateTime(final HqlParser.ZonedDateTimeContext p0);
    
    T visitOffsetDateTime(final HqlParser.OffsetDateTimeContext p0);
    
    T visitOffsetDateTimeWithMinutes(final HqlParser.OffsetDateTimeWithMinutesContext p0);
    
    T visitDate(final HqlParser.DateContext p0);
    
    T visitTime(final HqlParser.TimeContext p0);
    
    T visitOffset(final HqlParser.OffsetContext p0);
    
    T visitOffsetWithMinutes(final HqlParser.OffsetWithMinutesContext p0);
    
    T visitYear(final HqlParser.YearContext p0);
    
    T visitMonth(final HqlParser.MonthContext p0);
    
    T visitDay(final HqlParser.DayContext p0);
    
    T visitHour(final HqlParser.HourContext p0);
    
    T visitMinute(final HqlParser.MinuteContext p0);
    
    T visitSecond(final HqlParser.SecondContext p0);
    
    T visitZoneId(final HqlParser.ZoneIdContext p0);
    
    T visitJdbcTimestampLiteral(final HqlParser.JdbcTimestampLiteralContext p0);
    
    T visitJdbcDateLiteral(final HqlParser.JdbcDateLiteralContext p0);
    
    T visitJdbcTimeLiteral(final HqlParser.JdbcTimeLiteralContext p0);
    
    T visitGenericTemporalLiteralText(final HqlParser.GenericTemporalLiteralTextContext p0);
    
    T visitArrayLiteral(final HqlParser.ArrayLiteralContext p0);
    
    T visitGeneralizedLiteral(final HqlParser.GeneralizedLiteralContext p0);
    
    T visitGeneralizedLiteralType(final HqlParser.GeneralizedLiteralTypeContext p0);
    
    T visitGeneralizedLiteralText(final HqlParser.GeneralizedLiteralTextContext p0);
    
    T visitNamedParameter(final HqlParser.NamedParameterContext p0);
    
    T visitPositionalParameter(final HqlParser.PositionalParameterContext p0);
    
    T visitFunction(final HqlParser.FunctionContext p0);
    
    T visitJpaNonstandardFunction(final HqlParser.JpaNonstandardFunctionContext p0);
    
    T visitJpaNonstandardFunctionName(final HqlParser.JpaNonstandardFunctionNameContext p0);
    
    T visitColumnFunction(final HqlParser.ColumnFunctionContext p0);
    
    T visitGenericFunction(final HqlParser.GenericFunctionContext p0);
    
    T visitGenericFunctionName(final HqlParser.GenericFunctionNameContext p0);
    
    T visitGenericFunctionArguments(final HqlParser.GenericFunctionArgumentsContext p0);
    
    T visitCollectionSizeFunction(final HqlParser.CollectionSizeFunctionContext p0);
    
    T visitElementAggregateFunction(final HqlParser.ElementAggregateFunctionContext p0);
    
    T visitIndexAggregateFunction(final HqlParser.IndexAggregateFunctionContext p0);
    
    T visitCollectionFunctionMisuse(final HqlParser.CollectionFunctionMisuseContext p0);
    
    T visitAggregateFunction(final HqlParser.AggregateFunctionContext p0);
    
    T visitEveryFunction(final HqlParser.EveryFunctionContext p0);
    
    T visitAnyFunction(final HqlParser.AnyFunctionContext p0);
    
    T visitEveryAllQuantifier(final HqlParser.EveryAllQuantifierContext p0);
    
    T visitAnySomeQuantifier(final HqlParser.AnySomeQuantifierContext p0);
    
    T visitListaggFunction(final HqlParser.ListaggFunctionContext p0);
    
    T visitOnOverflowClause(final HqlParser.OnOverflowClauseContext p0);
    
    T visitWithinGroupClause(final HqlParser.WithinGroupClauseContext p0);
    
    T visitFilterClause(final HqlParser.FilterClauseContext p0);
    
    T visitNullsClause(final HqlParser.NullsClauseContext p0);
    
    T visitNthSideClause(final HqlParser.NthSideClauseContext p0);
    
    T visitOverClause(final HqlParser.OverClauseContext p0);
    
    T visitPartitionClause(final HqlParser.PartitionClauseContext p0);
    
    T visitFrameClause(final HqlParser.FrameClauseContext p0);
    
    T visitFrameStart(final HqlParser.FrameStartContext p0);
    
    T visitFrameEnd(final HqlParser.FrameEndContext p0);
    
    T visitFrameExclusion(final HqlParser.FrameExclusionContext p0);
    
    T visitStandardFunction(final HqlParser.StandardFunctionContext p0);
    
    T visitCastFunction(final HqlParser.CastFunctionContext p0);
    
    T visitCastTarget(final HqlParser.CastTargetContext p0);
    
    T visitCastTargetType(final HqlParser.CastTargetTypeContext p0);
    
    T visitSubstringFunction(final HqlParser.SubstringFunctionContext p0);
    
    T visitSubstringFunctionStartArgument(final HqlParser.SubstringFunctionStartArgumentContext p0);
    
    T visitSubstringFunctionLengthArgument(final HqlParser.SubstringFunctionLengthArgumentContext p0);
    
    T visitTrimFunction(final HqlParser.TrimFunctionContext p0);
    
    T visitTrimSpecification(final HqlParser.TrimSpecificationContext p0);
    
    T visitTrimCharacter(final HqlParser.TrimCharacterContext p0);
    
    T visitPadFunction(final HqlParser.PadFunctionContext p0);
    
    T visitPadSpecification(final HqlParser.PadSpecificationContext p0);
    
    T visitPadCharacter(final HqlParser.PadCharacterContext p0);
    
    T visitPadLength(final HqlParser.PadLengthContext p0);
    
    T visitOverlayFunction(final HqlParser.OverlayFunctionContext p0);
    
    T visitOverlayFunctionStringArgument(final HqlParser.OverlayFunctionStringArgumentContext p0);
    
    T visitOverlayFunctionReplacementArgument(final HqlParser.OverlayFunctionReplacementArgumentContext p0);
    
    T visitOverlayFunctionStartArgument(final HqlParser.OverlayFunctionStartArgumentContext p0);
    
    T visitOverlayFunctionLengthArgument(final HqlParser.OverlayFunctionLengthArgumentContext p0);
    
    T visitCurrentDateFunction(final HqlParser.CurrentDateFunctionContext p0);
    
    T visitCurrentTimeFunction(final HqlParser.CurrentTimeFunctionContext p0);
    
    T visitCurrentTimestampFunction(final HqlParser.CurrentTimestampFunctionContext p0);
    
    T visitInstantFunction(final HqlParser.InstantFunctionContext p0);
    
    T visitLocalDateTimeFunction(final HqlParser.LocalDateTimeFunctionContext p0);
    
    T visitOffsetDateTimeFunction(final HqlParser.OffsetDateTimeFunctionContext p0);
    
    T visitLocalDateFunction(final HqlParser.LocalDateFunctionContext p0);
    
    T visitLocalTimeFunction(final HqlParser.LocalTimeFunctionContext p0);
    
    T visitFormatFunction(final HqlParser.FormatFunctionContext p0);
    
    T visitFormat(final HqlParser.FormatContext p0);
    
    T visitExtractFunction(final HqlParser.ExtractFunctionContext p0);
    
    T visitTruncFunction(final HqlParser.TruncFunctionContext p0);
    
    T visitExtractField(final HqlParser.ExtractFieldContext p0);
    
    T visitDatetimeField(final HqlParser.DatetimeFieldContext p0);
    
    T visitDayField(final HqlParser.DayFieldContext p0);
    
    T visitWeekField(final HqlParser.WeekFieldContext p0);
    
    T visitTimeZoneField(final HqlParser.TimeZoneFieldContext p0);
    
    T visitDateOrTimeField(final HqlParser.DateOrTimeFieldContext p0);
    
    T visitPositionFunction(final HqlParser.PositionFunctionContext p0);
    
    T visitPositionFunctionPatternArgument(final HqlParser.PositionFunctionPatternArgumentContext p0);
    
    T visitPositionFunctionStringArgument(final HqlParser.PositionFunctionStringArgumentContext p0);
    
    T visitCube(final HqlParser.CubeContext p0);
    
    T visitRollup(final HqlParser.RollupContext p0);
    
    T visitNakedIdentifier(final HqlParser.NakedIdentifierContext p0);
    
    T visitIdentifier(final HqlParser.IdentifierContext p0);
}
