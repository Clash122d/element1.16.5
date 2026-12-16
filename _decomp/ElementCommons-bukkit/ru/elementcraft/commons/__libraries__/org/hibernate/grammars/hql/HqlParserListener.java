// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeListener;

public interface HqlParserListener extends ParseTreeListener
{
    void enterStatement(final HqlParser.StatementContext p0);
    
    void exitStatement(final HqlParser.StatementContext p0);
    
    void enterSelectStatement(final HqlParser.SelectStatementContext p0);
    
    void exitSelectStatement(final HqlParser.SelectStatementContext p0);
    
    void enterSubquery(final HqlParser.SubqueryContext p0);
    
    void exitSubquery(final HqlParser.SubqueryContext p0);
    
    void enterTargetEntity(final HqlParser.TargetEntityContext p0);
    
    void exitTargetEntity(final HqlParser.TargetEntityContext p0);
    
    void enterDeleteStatement(final HqlParser.DeleteStatementContext p0);
    
    void exitDeleteStatement(final HqlParser.DeleteStatementContext p0);
    
    void enterUpdateStatement(final HqlParser.UpdateStatementContext p0);
    
    void exitUpdateStatement(final HqlParser.UpdateStatementContext p0);
    
    void enterSetClause(final HqlParser.SetClauseContext p0);
    
    void exitSetClause(final HqlParser.SetClauseContext p0);
    
    void enterAssignment(final HqlParser.AssignmentContext p0);
    
    void exitAssignment(final HqlParser.AssignmentContext p0);
    
    void enterInsertStatement(final HqlParser.InsertStatementContext p0);
    
    void exitInsertStatement(final HqlParser.InsertStatementContext p0);
    
    void enterTargetFields(final HqlParser.TargetFieldsContext p0);
    
    void exitTargetFields(final HqlParser.TargetFieldsContext p0);
    
    void enterValuesList(final HqlParser.ValuesListContext p0);
    
    void exitValuesList(final HqlParser.ValuesListContext p0);
    
    void enterValues(final HqlParser.ValuesContext p0);
    
    void exitValues(final HqlParser.ValuesContext p0);
    
    void enterConflictClause(final HqlParser.ConflictClauseContext p0);
    
    void exitConflictClause(final HqlParser.ConflictClauseContext p0);
    
    void enterConflictTarget(final HqlParser.ConflictTargetContext p0);
    
    void exitConflictTarget(final HqlParser.ConflictTargetContext p0);
    
    void enterConflictAction(final HqlParser.ConflictActionContext p0);
    
    void exitConflictAction(final HqlParser.ConflictActionContext p0);
    
    void enterWithClause(final HqlParser.WithClauseContext p0);
    
    void exitWithClause(final HqlParser.WithClauseContext p0);
    
    void enterCte(final HqlParser.CteContext p0);
    
    void exitCte(final HqlParser.CteContext p0);
    
    void enterCteAttributes(final HqlParser.CteAttributesContext p0);
    
    void exitCteAttributes(final HqlParser.CteAttributesContext p0);
    
    void enterSearchClause(final HqlParser.SearchClauseContext p0);
    
    void exitSearchClause(final HqlParser.SearchClauseContext p0);
    
    void enterSearchSpecifications(final HqlParser.SearchSpecificationsContext p0);
    
    void exitSearchSpecifications(final HqlParser.SearchSpecificationsContext p0);
    
    void enterSearchSpecification(final HqlParser.SearchSpecificationContext p0);
    
    void exitSearchSpecification(final HqlParser.SearchSpecificationContext p0);
    
    void enterCycleClause(final HqlParser.CycleClauseContext p0);
    
    void exitCycleClause(final HqlParser.CycleClauseContext p0);
    
    void enterSimpleQueryGroup(final HqlParser.SimpleQueryGroupContext p0);
    
    void exitSimpleQueryGroup(final HqlParser.SimpleQueryGroupContext p0);
    
    void enterSetQueryGroup(final HqlParser.SetQueryGroupContext p0);
    
    void exitSetQueryGroup(final HqlParser.SetQueryGroupContext p0);
    
    void enterQuerySpecExpression(final HqlParser.QuerySpecExpressionContext p0);
    
    void exitQuerySpecExpression(final HqlParser.QuerySpecExpressionContext p0);
    
    void enterNestedQueryExpression(final HqlParser.NestedQueryExpressionContext p0);
    
    void exitNestedQueryExpression(final HqlParser.NestedQueryExpressionContext p0);
    
    void enterQueryOrderExpression(final HqlParser.QueryOrderExpressionContext p0);
    
    void exitQueryOrderExpression(final HqlParser.QueryOrderExpressionContext p0);
    
    void enterSetOperator(final HqlParser.SetOperatorContext p0);
    
    void exitSetOperator(final HqlParser.SetOperatorContext p0);
    
    void enterQueryOrder(final HqlParser.QueryOrderContext p0);
    
    void exitQueryOrder(final HqlParser.QueryOrderContext p0);
    
    void enterQuery(final HqlParser.QueryContext p0);
    
    void exitQuery(final HqlParser.QueryContext p0);
    
    void enterFromClause(final HqlParser.FromClauseContext p0);
    
    void exitFromClause(final HqlParser.FromClauseContext p0);
    
    void enterEntityWithJoins(final HqlParser.EntityWithJoinsContext p0);
    
    void exitEntityWithJoins(final HqlParser.EntityWithJoinsContext p0);
    
    void enterRootEntity(final HqlParser.RootEntityContext p0);
    
    void exitRootEntity(final HqlParser.RootEntityContext p0);
    
    void enterRootSubquery(final HqlParser.RootSubqueryContext p0);
    
    void exitRootSubquery(final HqlParser.RootSubqueryContext p0);
    
    void enterEntityName(final HqlParser.EntityNameContext p0);
    
    void exitEntityName(final HqlParser.EntityNameContext p0);
    
    void enterVariable(final HqlParser.VariableContext p0);
    
    void exitVariable(final HqlParser.VariableContext p0);
    
    void enterCrossJoin(final HqlParser.CrossJoinContext p0);
    
    void exitCrossJoin(final HqlParser.CrossJoinContext p0);
    
    void enterJpaCollectionJoin(final HqlParser.JpaCollectionJoinContext p0);
    
    void exitJpaCollectionJoin(final HqlParser.JpaCollectionJoinContext p0);
    
    void enterJoin(final HqlParser.JoinContext p0);
    
    void exitJoin(final HqlParser.JoinContext p0);
    
    void enterJoinType(final HqlParser.JoinTypeContext p0);
    
    void exitJoinType(final HqlParser.JoinTypeContext p0);
    
    void enterJoinPath(final HqlParser.JoinPathContext p0);
    
    void exitJoinPath(final HqlParser.JoinPathContext p0);
    
    void enterJoinSubquery(final HqlParser.JoinSubqueryContext p0);
    
    void exitJoinSubquery(final HqlParser.JoinSubqueryContext p0);
    
    void enterJoinRestriction(final HqlParser.JoinRestrictionContext p0);
    
    void exitJoinRestriction(final HqlParser.JoinRestrictionContext p0);
    
    void enterSelectClause(final HqlParser.SelectClauseContext p0);
    
    void exitSelectClause(final HqlParser.SelectClauseContext p0);
    
    void enterSelectionList(final HqlParser.SelectionListContext p0);
    
    void exitSelectionList(final HqlParser.SelectionListContext p0);
    
    void enterSelection(final HqlParser.SelectionContext p0);
    
    void exitSelection(final HqlParser.SelectionContext p0);
    
    void enterSelectExpression(final HqlParser.SelectExpressionContext p0);
    
    void exitSelectExpression(final HqlParser.SelectExpressionContext p0);
    
    void enterMapEntrySelection(final HqlParser.MapEntrySelectionContext p0);
    
    void exitMapEntrySelection(final HqlParser.MapEntrySelectionContext p0);
    
    void enterInstantiation(final HqlParser.InstantiationContext p0);
    
    void exitInstantiation(final HqlParser.InstantiationContext p0);
    
    void enterInstantiationTarget(final HqlParser.InstantiationTargetContext p0);
    
    void exitInstantiationTarget(final HqlParser.InstantiationTargetContext p0);
    
    void enterInstantiationArguments(final HqlParser.InstantiationArgumentsContext p0);
    
    void exitInstantiationArguments(final HqlParser.InstantiationArgumentsContext p0);
    
    void enterInstantiationArgument(final HqlParser.InstantiationArgumentContext p0);
    
    void exitInstantiationArgument(final HqlParser.InstantiationArgumentContext p0);
    
    void enterInstantiationArgumentExpression(final HqlParser.InstantiationArgumentExpressionContext p0);
    
    void exitInstantiationArgumentExpression(final HqlParser.InstantiationArgumentExpressionContext p0);
    
    void enterJpaSelectObjectSyntax(final HqlParser.JpaSelectObjectSyntaxContext p0);
    
    void exitJpaSelectObjectSyntax(final HqlParser.JpaSelectObjectSyntaxContext p0);
    
    void enterSimplePath(final HqlParser.SimplePathContext p0);
    
    void exitSimplePath(final HqlParser.SimplePathContext p0);
    
    void enterSimplePathElement(final HqlParser.SimplePathElementContext p0);
    
    void exitSimplePathElement(final HqlParser.SimplePathElementContext p0);
    
    void enterPath(final HqlParser.PathContext p0);
    
    void exitPath(final HqlParser.PathContext p0);
    
    void enterPathContinuation(final HqlParser.PathContinuationContext p0);
    
    void exitPathContinuation(final HqlParser.PathContinuationContext p0);
    
    void enterSyntacticDomainPath(final HqlParser.SyntacticDomainPathContext p0);
    
    void exitSyntacticDomainPath(final HqlParser.SyntacticDomainPathContext p0);
    
    void enterGeneralPathFragment(final HqlParser.GeneralPathFragmentContext p0);
    
    void exitGeneralPathFragment(final HqlParser.GeneralPathFragmentContext p0);
    
    void enterIndexedPathAccessFragment(final HqlParser.IndexedPathAccessFragmentContext p0);
    
    void exitIndexedPathAccessFragment(final HqlParser.IndexedPathAccessFragmentContext p0);
    
    void enterSlicedPathAccessFragment(final HqlParser.SlicedPathAccessFragmentContext p0);
    
    void exitSlicedPathAccessFragment(final HqlParser.SlicedPathAccessFragmentContext p0);
    
    void enterTreatedNavigablePath(final HqlParser.TreatedNavigablePathContext p0);
    
    void exitTreatedNavigablePath(final HqlParser.TreatedNavigablePathContext p0);
    
    void enterCollectionValueNavigablePath(final HqlParser.CollectionValueNavigablePathContext p0);
    
    void exitCollectionValueNavigablePath(final HqlParser.CollectionValueNavigablePathContext p0);
    
    void enterMapKeyNavigablePath(final HqlParser.MapKeyNavigablePathContext p0);
    
    void exitMapKeyNavigablePath(final HqlParser.MapKeyNavigablePathContext p0);
    
    void enterGroupByClause(final HqlParser.GroupByClauseContext p0);
    
    void exitGroupByClause(final HqlParser.GroupByClauseContext p0);
    
    void enterGroupByExpression(final HqlParser.GroupByExpressionContext p0);
    
    void exitGroupByExpression(final HqlParser.GroupByExpressionContext p0);
    
    void enterHavingClause(final HqlParser.HavingClauseContext p0);
    
    void exitHavingClause(final HqlParser.HavingClauseContext p0);
    
    void enterOrderByClause(final HqlParser.OrderByClauseContext p0);
    
    void exitOrderByClause(final HqlParser.OrderByClauseContext p0);
    
    void enterOrderByFragment(final HqlParser.OrderByFragmentContext p0);
    
    void exitOrderByFragment(final HqlParser.OrderByFragmentContext p0);
    
    void enterSortSpecification(final HqlParser.SortSpecificationContext p0);
    
    void exitSortSpecification(final HqlParser.SortSpecificationContext p0);
    
    void enterNullsPrecedence(final HqlParser.NullsPrecedenceContext p0);
    
    void exitNullsPrecedence(final HqlParser.NullsPrecedenceContext p0);
    
    void enterSortExpression(final HqlParser.SortExpressionContext p0);
    
    void exitSortExpression(final HqlParser.SortExpressionContext p0);
    
    void enterSortDirection(final HqlParser.SortDirectionContext p0);
    
    void exitSortDirection(final HqlParser.SortDirectionContext p0);
    
    void enterCollateFunction(final HqlParser.CollateFunctionContext p0);
    
    void exitCollateFunction(final HqlParser.CollateFunctionContext p0);
    
    void enterCollation(final HqlParser.CollationContext p0);
    
    void exitCollation(final HqlParser.CollationContext p0);
    
    void enterLimitClause(final HqlParser.LimitClauseContext p0);
    
    void exitLimitClause(final HqlParser.LimitClauseContext p0);
    
    void enterOffsetClause(final HqlParser.OffsetClauseContext p0);
    
    void exitOffsetClause(final HqlParser.OffsetClauseContext p0);
    
    void enterFetchClause(final HqlParser.FetchClauseContext p0);
    
    void exitFetchClause(final HqlParser.FetchClauseContext p0);
    
    void enterFetchCountOrPercent(final HqlParser.FetchCountOrPercentContext p0);
    
    void exitFetchCountOrPercent(final HqlParser.FetchCountOrPercentContext p0);
    
    void enterParameterOrIntegerLiteral(final HqlParser.ParameterOrIntegerLiteralContext p0);
    
    void exitParameterOrIntegerLiteral(final HqlParser.ParameterOrIntegerLiteralContext p0);
    
    void enterParameterOrNumberLiteral(final HqlParser.ParameterOrNumberLiteralContext p0);
    
    void exitParameterOrNumberLiteral(final HqlParser.ParameterOrNumberLiteralContext p0);
    
    void enterWhereClause(final HqlParser.WhereClauseContext p0);
    
    void exitWhereClause(final HqlParser.WhereClauseContext p0);
    
    void enterIsDistinctFromPredicate(final HqlParser.IsDistinctFromPredicateContext p0);
    
    void exitIsDistinctFromPredicate(final HqlParser.IsDistinctFromPredicateContext p0);
    
    void enterContainsPredicate(final HqlParser.ContainsPredicateContext p0);
    
    void exitContainsPredicate(final HqlParser.ContainsPredicateContext p0);
    
    void enterBetweenPredicate(final HqlParser.BetweenPredicateContext p0);
    
    void exitBetweenPredicate(final HqlParser.BetweenPredicateContext p0);
    
    void enterExistsPredicate(final HqlParser.ExistsPredicateContext p0);
    
    void exitExistsPredicate(final HqlParser.ExistsPredicateContext p0);
    
    void enterAndPredicate(final HqlParser.AndPredicateContext p0);
    
    void exitAndPredicate(final HqlParser.AndPredicateContext p0);
    
    void enterIsFalsePredicate(final HqlParser.IsFalsePredicateContext p0);
    
    void exitIsFalsePredicate(final HqlParser.IsFalsePredicateContext p0);
    
    void enterGroupedPredicate(final HqlParser.GroupedPredicateContext p0);
    
    void exitGroupedPredicate(final HqlParser.GroupedPredicateContext p0);
    
    void enterLikePredicate(final HqlParser.LikePredicateContext p0);
    
    void exitLikePredicate(final HqlParser.LikePredicateContext p0);
    
    void enterInPredicate(final HqlParser.InPredicateContext p0);
    
    void exitInPredicate(final HqlParser.InPredicateContext p0);
    
    void enterIncludesPredicate(final HqlParser.IncludesPredicateContext p0);
    
    void exitIncludesPredicate(final HqlParser.IncludesPredicateContext p0);
    
    void enterComparisonPredicate(final HqlParser.ComparisonPredicateContext p0);
    
    void exitComparisonPredicate(final HqlParser.ComparisonPredicateContext p0);
    
    void enterExistsCollectionPartPredicate(final HqlParser.ExistsCollectionPartPredicateContext p0);
    
    void exitExistsCollectionPartPredicate(final HqlParser.ExistsCollectionPartPredicateContext p0);
    
    void enterNegatedPredicate(final HqlParser.NegatedPredicateContext p0);
    
    void exitNegatedPredicate(final HqlParser.NegatedPredicateContext p0);
    
    void enterBooleanExpressionPredicate(final HqlParser.BooleanExpressionPredicateContext p0);
    
    void exitBooleanExpressionPredicate(final HqlParser.BooleanExpressionPredicateContext p0);
    
    void enterOrPredicate(final HqlParser.OrPredicateContext p0);
    
    void exitOrPredicate(final HqlParser.OrPredicateContext p0);
    
    void enterMemberOfPredicate(final HqlParser.MemberOfPredicateContext p0);
    
    void exitMemberOfPredicate(final HqlParser.MemberOfPredicateContext p0);
    
    void enterIsEmptyPredicate(final HqlParser.IsEmptyPredicateContext p0);
    
    void exitIsEmptyPredicate(final HqlParser.IsEmptyPredicateContext p0);
    
    void enterIsNullPredicate(final HqlParser.IsNullPredicateContext p0);
    
    void exitIsNullPredicate(final HqlParser.IsNullPredicateContext p0);
    
    void enterIsTruePredicate(final HqlParser.IsTruePredicateContext p0);
    
    void exitIsTruePredicate(final HqlParser.IsTruePredicateContext p0);
    
    void enterIntersectsPredicate(final HqlParser.IntersectsPredicateContext p0);
    
    void exitIntersectsPredicate(final HqlParser.IntersectsPredicateContext p0);
    
    void enterComparisonOperator(final HqlParser.ComparisonOperatorContext p0);
    
    void exitComparisonOperator(final HqlParser.ComparisonOperatorContext p0);
    
    void enterPersistentCollectionReferenceInList(final HqlParser.PersistentCollectionReferenceInListContext p0);
    
    void exitPersistentCollectionReferenceInList(final HqlParser.PersistentCollectionReferenceInListContext p0);
    
    void enterExplicitTupleInList(final HqlParser.ExplicitTupleInListContext p0);
    
    void exitExplicitTupleInList(final HqlParser.ExplicitTupleInListContext p0);
    
    void enterSubqueryInList(final HqlParser.SubqueryInListContext p0);
    
    void exitSubqueryInList(final HqlParser.SubqueryInListContext p0);
    
    void enterParamInList(final HqlParser.ParamInListContext p0);
    
    void exitParamInList(final HqlParser.ParamInListContext p0);
    
    void enterArrayInList(final HqlParser.ArrayInListContext p0);
    
    void exitArrayInList(final HqlParser.ArrayInListContext p0);
    
    void enterLikeEscape(final HqlParser.LikeEscapeContext p0);
    
    void exitLikeEscape(final HqlParser.LikeEscapeContext p0);
    
    void enterAdditionExpression(final HqlParser.AdditionExpressionContext p0);
    
    void exitAdditionExpression(final HqlParser.AdditionExpressionContext p0);
    
    void enterFromDurationExpression(final HqlParser.FromDurationExpressionContext p0);
    
    void exitFromDurationExpression(final HqlParser.FromDurationExpressionContext p0);
    
    void enterBarePrimaryExpression(final HqlParser.BarePrimaryExpressionContext p0);
    
    void exitBarePrimaryExpression(final HqlParser.BarePrimaryExpressionContext p0);
    
    void enterTupleExpression(final HqlParser.TupleExpressionContext p0);
    
    void exitTupleExpression(final HqlParser.TupleExpressionContext p0);
    
    void enterUnaryExpression(final HqlParser.UnaryExpressionContext p0);
    
    void exitUnaryExpression(final HqlParser.UnaryExpressionContext p0);
    
    void enterGroupedExpression(final HqlParser.GroupedExpressionContext p0);
    
    void exitGroupedExpression(final HqlParser.GroupedExpressionContext p0);
    
    void enterConcatenationExpression(final HqlParser.ConcatenationExpressionContext p0);
    
    void exitConcatenationExpression(final HqlParser.ConcatenationExpressionContext p0);
    
    void enterMultiplicationExpression(final HqlParser.MultiplicationExpressionContext p0);
    
    void exitMultiplicationExpression(final HqlParser.MultiplicationExpressionContext p0);
    
    void enterToDurationExpression(final HqlParser.ToDurationExpressionContext p0);
    
    void exitToDurationExpression(final HqlParser.ToDurationExpressionContext p0);
    
    void enterSubqueryExpression(final HqlParser.SubqueryExpressionContext p0);
    
    void exitSubqueryExpression(final HqlParser.SubqueryExpressionContext p0);
    
    void enterUnaryNumericLiteralExpression(final HqlParser.UnaryNumericLiteralExpressionContext p0);
    
    void exitUnaryNumericLiteralExpression(final HqlParser.UnaryNumericLiteralExpressionContext p0);
    
    void enterCaseExpression(final HqlParser.CaseExpressionContext p0);
    
    void exitCaseExpression(final HqlParser.CaseExpressionContext p0);
    
    void enterLiteralExpression(final HqlParser.LiteralExpressionContext p0);
    
    void exitLiteralExpression(final HqlParser.LiteralExpressionContext p0);
    
    void enterParameterExpression(final HqlParser.ParameterExpressionContext p0);
    
    void exitParameterExpression(final HqlParser.ParameterExpressionContext p0);
    
    void enterEntityTypeExpression(final HqlParser.EntityTypeExpressionContext p0);
    
    void exitEntityTypeExpression(final HqlParser.EntityTypeExpressionContext p0);
    
    void enterEntityIdExpression(final HqlParser.EntityIdExpressionContext p0);
    
    void exitEntityIdExpression(final HqlParser.EntityIdExpressionContext p0);
    
    void enterEntityVersionExpression(final HqlParser.EntityVersionExpressionContext p0);
    
    void exitEntityVersionExpression(final HqlParser.EntityVersionExpressionContext p0);
    
    void enterEntityNaturalIdExpression(final HqlParser.EntityNaturalIdExpressionContext p0);
    
    void exitEntityNaturalIdExpression(final HqlParser.EntityNaturalIdExpressionContext p0);
    
    void enterSyntacticPathExpression(final HqlParser.SyntacticPathExpressionContext p0);
    
    void exitSyntacticPathExpression(final HqlParser.SyntacticPathExpressionContext p0);
    
    void enterFunctionExpression(final HqlParser.FunctionExpressionContext p0);
    
    void exitFunctionExpression(final HqlParser.FunctionExpressionContext p0);
    
    void enterGeneralPathExpression(final HqlParser.GeneralPathExpressionContext p0);
    
    void exitGeneralPathExpression(final HqlParser.GeneralPathExpressionContext p0);
    
    void enterExpressionOrPredicate(final HqlParser.ExpressionOrPredicateContext p0);
    
    void exitExpressionOrPredicate(final HqlParser.ExpressionOrPredicateContext p0);
    
    void enterCollectionQuantifier(final HqlParser.CollectionQuantifierContext p0);
    
    void exitCollectionQuantifier(final HqlParser.CollectionQuantifierContext p0);
    
    void enterElementValueQuantifier(final HqlParser.ElementValueQuantifierContext p0);
    
    void exitElementValueQuantifier(final HqlParser.ElementValueQuantifierContext p0);
    
    void enterIndexKeyQuantifier(final HqlParser.IndexKeyQuantifierContext p0);
    
    void exitIndexKeyQuantifier(final HqlParser.IndexKeyQuantifierContext p0);
    
    void enterElementsValuesQuantifier(final HqlParser.ElementsValuesQuantifierContext p0);
    
    void exitElementsValuesQuantifier(final HqlParser.ElementsValuesQuantifierContext p0);
    
    void enterIndicesKeysQuantifier(final HqlParser.IndicesKeysQuantifierContext p0);
    
    void exitIndicesKeysQuantifier(final HqlParser.IndicesKeysQuantifierContext p0);
    
    void enterMultiplicativeOperator(final HqlParser.MultiplicativeOperatorContext p0);
    
    void exitMultiplicativeOperator(final HqlParser.MultiplicativeOperatorContext p0);
    
    void enterAdditiveOperator(final HqlParser.AdditiveOperatorContext p0);
    
    void exitAdditiveOperator(final HqlParser.AdditiveOperatorContext p0);
    
    void enterSignOperator(final HqlParser.SignOperatorContext p0);
    
    void exitSignOperator(final HqlParser.SignOperatorContext p0);
    
    void enterEntityTypeReference(final HqlParser.EntityTypeReferenceContext p0);
    
    void exitEntityTypeReference(final HqlParser.EntityTypeReferenceContext p0);
    
    void enterEntityIdReference(final HqlParser.EntityIdReferenceContext p0);
    
    void exitEntityIdReference(final HqlParser.EntityIdReferenceContext p0);
    
    void enterEntityVersionReference(final HqlParser.EntityVersionReferenceContext p0);
    
    void exitEntityVersionReference(final HqlParser.EntityVersionReferenceContext p0);
    
    void enterEntityNaturalIdReference(final HqlParser.EntityNaturalIdReferenceContext p0);
    
    void exitEntityNaturalIdReference(final HqlParser.EntityNaturalIdReferenceContext p0);
    
    void enterToOneFkReference(final HqlParser.ToOneFkReferenceContext p0);
    
    void exitToOneFkReference(final HqlParser.ToOneFkReferenceContext p0);
    
    void enterCaseList(final HqlParser.CaseListContext p0);
    
    void exitCaseList(final HqlParser.CaseListContext p0);
    
    void enterSimpleCaseList(final HqlParser.SimpleCaseListContext p0);
    
    void exitSimpleCaseList(final HqlParser.SimpleCaseListContext p0);
    
    void enterSimpleCaseWhen(final HqlParser.SimpleCaseWhenContext p0);
    
    void exitSimpleCaseWhen(final HqlParser.SimpleCaseWhenContext p0);
    
    void enterCaseOtherwise(final HqlParser.CaseOtherwiseContext p0);
    
    void exitCaseOtherwise(final HqlParser.CaseOtherwiseContext p0);
    
    void enterSearchedCaseList(final HqlParser.SearchedCaseListContext p0);
    
    void exitSearchedCaseList(final HqlParser.SearchedCaseListContext p0);
    
    void enterSearchedCaseWhen(final HqlParser.SearchedCaseWhenContext p0);
    
    void exitSearchedCaseWhen(final HqlParser.SearchedCaseWhenContext p0);
    
    void enterLiteral(final HqlParser.LiteralContext p0);
    
    void exitLiteral(final HqlParser.LiteralContext p0);
    
    void enterBooleanLiteral(final HqlParser.BooleanLiteralContext p0);
    
    void exitBooleanLiteral(final HqlParser.BooleanLiteralContext p0);
    
    void enterNumericLiteral(final HqlParser.NumericLiteralContext p0);
    
    void exitNumericLiteral(final HqlParser.NumericLiteralContext p0);
    
    void enterBinaryLiteral(final HqlParser.BinaryLiteralContext p0);
    
    void exitBinaryLiteral(final HqlParser.BinaryLiteralContext p0);
    
    void enterTemporalLiteral(final HqlParser.TemporalLiteralContext p0);
    
    void exitTemporalLiteral(final HqlParser.TemporalLiteralContext p0);
    
    void enterDateTimeLiteral(final HqlParser.DateTimeLiteralContext p0);
    
    void exitDateTimeLiteral(final HqlParser.DateTimeLiteralContext p0);
    
    void enterLocalDateTimeLiteral(final HqlParser.LocalDateTimeLiteralContext p0);
    
    void exitLocalDateTimeLiteral(final HqlParser.LocalDateTimeLiteralContext p0);
    
    void enterZonedDateTimeLiteral(final HqlParser.ZonedDateTimeLiteralContext p0);
    
    void exitZonedDateTimeLiteral(final HqlParser.ZonedDateTimeLiteralContext p0);
    
    void enterOffsetDateTimeLiteral(final HqlParser.OffsetDateTimeLiteralContext p0);
    
    void exitOffsetDateTimeLiteral(final HqlParser.OffsetDateTimeLiteralContext p0);
    
    void enterDateLiteral(final HqlParser.DateLiteralContext p0);
    
    void exitDateLiteral(final HqlParser.DateLiteralContext p0);
    
    void enterTimeLiteral(final HqlParser.TimeLiteralContext p0);
    
    void exitTimeLiteral(final HqlParser.TimeLiteralContext p0);
    
    void enterDateTime(final HqlParser.DateTimeContext p0);
    
    void exitDateTime(final HqlParser.DateTimeContext p0);
    
    void enterLocalDateTime(final HqlParser.LocalDateTimeContext p0);
    
    void exitLocalDateTime(final HqlParser.LocalDateTimeContext p0);
    
    void enterZonedDateTime(final HqlParser.ZonedDateTimeContext p0);
    
    void exitZonedDateTime(final HqlParser.ZonedDateTimeContext p0);
    
    void enterOffsetDateTime(final HqlParser.OffsetDateTimeContext p0);
    
    void exitOffsetDateTime(final HqlParser.OffsetDateTimeContext p0);
    
    void enterOffsetDateTimeWithMinutes(final HqlParser.OffsetDateTimeWithMinutesContext p0);
    
    void exitOffsetDateTimeWithMinutes(final HqlParser.OffsetDateTimeWithMinutesContext p0);
    
    void enterDate(final HqlParser.DateContext p0);
    
    void exitDate(final HqlParser.DateContext p0);
    
    void enterTime(final HqlParser.TimeContext p0);
    
    void exitTime(final HqlParser.TimeContext p0);
    
    void enterOffset(final HqlParser.OffsetContext p0);
    
    void exitOffset(final HqlParser.OffsetContext p0);
    
    void enterOffsetWithMinutes(final HqlParser.OffsetWithMinutesContext p0);
    
    void exitOffsetWithMinutes(final HqlParser.OffsetWithMinutesContext p0);
    
    void enterYear(final HqlParser.YearContext p0);
    
    void exitYear(final HqlParser.YearContext p0);
    
    void enterMonth(final HqlParser.MonthContext p0);
    
    void exitMonth(final HqlParser.MonthContext p0);
    
    void enterDay(final HqlParser.DayContext p0);
    
    void exitDay(final HqlParser.DayContext p0);
    
    void enterHour(final HqlParser.HourContext p0);
    
    void exitHour(final HqlParser.HourContext p0);
    
    void enterMinute(final HqlParser.MinuteContext p0);
    
    void exitMinute(final HqlParser.MinuteContext p0);
    
    void enterSecond(final HqlParser.SecondContext p0);
    
    void exitSecond(final HqlParser.SecondContext p0);
    
    void enterZoneId(final HqlParser.ZoneIdContext p0);
    
    void exitZoneId(final HqlParser.ZoneIdContext p0);
    
    void enterJdbcTimestampLiteral(final HqlParser.JdbcTimestampLiteralContext p0);
    
    void exitJdbcTimestampLiteral(final HqlParser.JdbcTimestampLiteralContext p0);
    
    void enterJdbcDateLiteral(final HqlParser.JdbcDateLiteralContext p0);
    
    void exitJdbcDateLiteral(final HqlParser.JdbcDateLiteralContext p0);
    
    void enterJdbcTimeLiteral(final HqlParser.JdbcTimeLiteralContext p0);
    
    void exitJdbcTimeLiteral(final HqlParser.JdbcTimeLiteralContext p0);
    
    void enterGenericTemporalLiteralText(final HqlParser.GenericTemporalLiteralTextContext p0);
    
    void exitGenericTemporalLiteralText(final HqlParser.GenericTemporalLiteralTextContext p0);
    
    void enterArrayLiteral(final HqlParser.ArrayLiteralContext p0);
    
    void exitArrayLiteral(final HqlParser.ArrayLiteralContext p0);
    
    void enterGeneralizedLiteral(final HqlParser.GeneralizedLiteralContext p0);
    
    void exitGeneralizedLiteral(final HqlParser.GeneralizedLiteralContext p0);
    
    void enterGeneralizedLiteralType(final HqlParser.GeneralizedLiteralTypeContext p0);
    
    void exitGeneralizedLiteralType(final HqlParser.GeneralizedLiteralTypeContext p0);
    
    void enterGeneralizedLiteralText(final HqlParser.GeneralizedLiteralTextContext p0);
    
    void exitGeneralizedLiteralText(final HqlParser.GeneralizedLiteralTextContext p0);
    
    void enterNamedParameter(final HqlParser.NamedParameterContext p0);
    
    void exitNamedParameter(final HqlParser.NamedParameterContext p0);
    
    void enterPositionalParameter(final HqlParser.PositionalParameterContext p0);
    
    void exitPositionalParameter(final HqlParser.PositionalParameterContext p0);
    
    void enterFunction(final HqlParser.FunctionContext p0);
    
    void exitFunction(final HqlParser.FunctionContext p0);
    
    void enterJpaNonstandardFunction(final HqlParser.JpaNonstandardFunctionContext p0);
    
    void exitJpaNonstandardFunction(final HqlParser.JpaNonstandardFunctionContext p0);
    
    void enterJpaNonstandardFunctionName(final HqlParser.JpaNonstandardFunctionNameContext p0);
    
    void exitJpaNonstandardFunctionName(final HqlParser.JpaNonstandardFunctionNameContext p0);
    
    void enterColumnFunction(final HqlParser.ColumnFunctionContext p0);
    
    void exitColumnFunction(final HqlParser.ColumnFunctionContext p0);
    
    void enterGenericFunction(final HqlParser.GenericFunctionContext p0);
    
    void exitGenericFunction(final HqlParser.GenericFunctionContext p0);
    
    void enterGenericFunctionName(final HqlParser.GenericFunctionNameContext p0);
    
    void exitGenericFunctionName(final HqlParser.GenericFunctionNameContext p0);
    
    void enterGenericFunctionArguments(final HqlParser.GenericFunctionArgumentsContext p0);
    
    void exitGenericFunctionArguments(final HqlParser.GenericFunctionArgumentsContext p0);
    
    void enterCollectionSizeFunction(final HqlParser.CollectionSizeFunctionContext p0);
    
    void exitCollectionSizeFunction(final HqlParser.CollectionSizeFunctionContext p0);
    
    void enterElementAggregateFunction(final HqlParser.ElementAggregateFunctionContext p0);
    
    void exitElementAggregateFunction(final HqlParser.ElementAggregateFunctionContext p0);
    
    void enterIndexAggregateFunction(final HqlParser.IndexAggregateFunctionContext p0);
    
    void exitIndexAggregateFunction(final HqlParser.IndexAggregateFunctionContext p0);
    
    void enterCollectionFunctionMisuse(final HqlParser.CollectionFunctionMisuseContext p0);
    
    void exitCollectionFunctionMisuse(final HqlParser.CollectionFunctionMisuseContext p0);
    
    void enterAggregateFunction(final HqlParser.AggregateFunctionContext p0);
    
    void exitAggregateFunction(final HqlParser.AggregateFunctionContext p0);
    
    void enterEveryFunction(final HqlParser.EveryFunctionContext p0);
    
    void exitEveryFunction(final HqlParser.EveryFunctionContext p0);
    
    void enterAnyFunction(final HqlParser.AnyFunctionContext p0);
    
    void exitAnyFunction(final HqlParser.AnyFunctionContext p0);
    
    void enterEveryAllQuantifier(final HqlParser.EveryAllQuantifierContext p0);
    
    void exitEveryAllQuantifier(final HqlParser.EveryAllQuantifierContext p0);
    
    void enterAnySomeQuantifier(final HqlParser.AnySomeQuantifierContext p0);
    
    void exitAnySomeQuantifier(final HqlParser.AnySomeQuantifierContext p0);
    
    void enterListaggFunction(final HqlParser.ListaggFunctionContext p0);
    
    void exitListaggFunction(final HqlParser.ListaggFunctionContext p0);
    
    void enterOnOverflowClause(final HqlParser.OnOverflowClauseContext p0);
    
    void exitOnOverflowClause(final HqlParser.OnOverflowClauseContext p0);
    
    void enterWithinGroupClause(final HqlParser.WithinGroupClauseContext p0);
    
    void exitWithinGroupClause(final HqlParser.WithinGroupClauseContext p0);
    
    void enterFilterClause(final HqlParser.FilterClauseContext p0);
    
    void exitFilterClause(final HqlParser.FilterClauseContext p0);
    
    void enterNullsClause(final HqlParser.NullsClauseContext p0);
    
    void exitNullsClause(final HqlParser.NullsClauseContext p0);
    
    void enterNthSideClause(final HqlParser.NthSideClauseContext p0);
    
    void exitNthSideClause(final HqlParser.NthSideClauseContext p0);
    
    void enterOverClause(final HqlParser.OverClauseContext p0);
    
    void exitOverClause(final HqlParser.OverClauseContext p0);
    
    void enterPartitionClause(final HqlParser.PartitionClauseContext p0);
    
    void exitPartitionClause(final HqlParser.PartitionClauseContext p0);
    
    void enterFrameClause(final HqlParser.FrameClauseContext p0);
    
    void exitFrameClause(final HqlParser.FrameClauseContext p0);
    
    void enterFrameStart(final HqlParser.FrameStartContext p0);
    
    void exitFrameStart(final HqlParser.FrameStartContext p0);
    
    void enterFrameEnd(final HqlParser.FrameEndContext p0);
    
    void exitFrameEnd(final HqlParser.FrameEndContext p0);
    
    void enterFrameExclusion(final HqlParser.FrameExclusionContext p0);
    
    void exitFrameExclusion(final HqlParser.FrameExclusionContext p0);
    
    void enterStandardFunction(final HqlParser.StandardFunctionContext p0);
    
    void exitStandardFunction(final HqlParser.StandardFunctionContext p0);
    
    void enterCastFunction(final HqlParser.CastFunctionContext p0);
    
    void exitCastFunction(final HqlParser.CastFunctionContext p0);
    
    void enterCastTarget(final HqlParser.CastTargetContext p0);
    
    void exitCastTarget(final HqlParser.CastTargetContext p0);
    
    void enterCastTargetType(final HqlParser.CastTargetTypeContext p0);
    
    void exitCastTargetType(final HqlParser.CastTargetTypeContext p0);
    
    void enterSubstringFunction(final HqlParser.SubstringFunctionContext p0);
    
    void exitSubstringFunction(final HqlParser.SubstringFunctionContext p0);
    
    void enterSubstringFunctionStartArgument(final HqlParser.SubstringFunctionStartArgumentContext p0);
    
    void exitSubstringFunctionStartArgument(final HqlParser.SubstringFunctionStartArgumentContext p0);
    
    void enterSubstringFunctionLengthArgument(final HqlParser.SubstringFunctionLengthArgumentContext p0);
    
    void exitSubstringFunctionLengthArgument(final HqlParser.SubstringFunctionLengthArgumentContext p0);
    
    void enterTrimFunction(final HqlParser.TrimFunctionContext p0);
    
    void exitTrimFunction(final HqlParser.TrimFunctionContext p0);
    
    void enterTrimSpecification(final HqlParser.TrimSpecificationContext p0);
    
    void exitTrimSpecification(final HqlParser.TrimSpecificationContext p0);
    
    void enterTrimCharacter(final HqlParser.TrimCharacterContext p0);
    
    void exitTrimCharacter(final HqlParser.TrimCharacterContext p0);
    
    void enterPadFunction(final HqlParser.PadFunctionContext p0);
    
    void exitPadFunction(final HqlParser.PadFunctionContext p0);
    
    void enterPadSpecification(final HqlParser.PadSpecificationContext p0);
    
    void exitPadSpecification(final HqlParser.PadSpecificationContext p0);
    
    void enterPadCharacter(final HqlParser.PadCharacterContext p0);
    
    void exitPadCharacter(final HqlParser.PadCharacterContext p0);
    
    void enterPadLength(final HqlParser.PadLengthContext p0);
    
    void exitPadLength(final HqlParser.PadLengthContext p0);
    
    void enterOverlayFunction(final HqlParser.OverlayFunctionContext p0);
    
    void exitOverlayFunction(final HqlParser.OverlayFunctionContext p0);
    
    void enterOverlayFunctionStringArgument(final HqlParser.OverlayFunctionStringArgumentContext p0);
    
    void exitOverlayFunctionStringArgument(final HqlParser.OverlayFunctionStringArgumentContext p0);
    
    void enterOverlayFunctionReplacementArgument(final HqlParser.OverlayFunctionReplacementArgumentContext p0);
    
    void exitOverlayFunctionReplacementArgument(final HqlParser.OverlayFunctionReplacementArgumentContext p0);
    
    void enterOverlayFunctionStartArgument(final HqlParser.OverlayFunctionStartArgumentContext p0);
    
    void exitOverlayFunctionStartArgument(final HqlParser.OverlayFunctionStartArgumentContext p0);
    
    void enterOverlayFunctionLengthArgument(final HqlParser.OverlayFunctionLengthArgumentContext p0);
    
    void exitOverlayFunctionLengthArgument(final HqlParser.OverlayFunctionLengthArgumentContext p0);
    
    void enterCurrentDateFunction(final HqlParser.CurrentDateFunctionContext p0);
    
    void exitCurrentDateFunction(final HqlParser.CurrentDateFunctionContext p0);
    
    void enterCurrentTimeFunction(final HqlParser.CurrentTimeFunctionContext p0);
    
    void exitCurrentTimeFunction(final HqlParser.CurrentTimeFunctionContext p0);
    
    void enterCurrentTimestampFunction(final HqlParser.CurrentTimestampFunctionContext p0);
    
    void exitCurrentTimestampFunction(final HqlParser.CurrentTimestampFunctionContext p0);
    
    void enterInstantFunction(final HqlParser.InstantFunctionContext p0);
    
    void exitInstantFunction(final HqlParser.InstantFunctionContext p0);
    
    void enterLocalDateTimeFunction(final HqlParser.LocalDateTimeFunctionContext p0);
    
    void exitLocalDateTimeFunction(final HqlParser.LocalDateTimeFunctionContext p0);
    
    void enterOffsetDateTimeFunction(final HqlParser.OffsetDateTimeFunctionContext p0);
    
    void exitOffsetDateTimeFunction(final HqlParser.OffsetDateTimeFunctionContext p0);
    
    void enterLocalDateFunction(final HqlParser.LocalDateFunctionContext p0);
    
    void exitLocalDateFunction(final HqlParser.LocalDateFunctionContext p0);
    
    void enterLocalTimeFunction(final HqlParser.LocalTimeFunctionContext p0);
    
    void exitLocalTimeFunction(final HqlParser.LocalTimeFunctionContext p0);
    
    void enterFormatFunction(final HqlParser.FormatFunctionContext p0);
    
    void exitFormatFunction(final HqlParser.FormatFunctionContext p0);
    
    void enterFormat(final HqlParser.FormatContext p0);
    
    void exitFormat(final HqlParser.FormatContext p0);
    
    void enterExtractFunction(final HqlParser.ExtractFunctionContext p0);
    
    void exitExtractFunction(final HqlParser.ExtractFunctionContext p0);
    
    void enterTruncFunction(final HqlParser.TruncFunctionContext p0);
    
    void exitTruncFunction(final HqlParser.TruncFunctionContext p0);
    
    void enterExtractField(final HqlParser.ExtractFieldContext p0);
    
    void exitExtractField(final HqlParser.ExtractFieldContext p0);
    
    void enterDatetimeField(final HqlParser.DatetimeFieldContext p0);
    
    void exitDatetimeField(final HqlParser.DatetimeFieldContext p0);
    
    void enterDayField(final HqlParser.DayFieldContext p0);
    
    void exitDayField(final HqlParser.DayFieldContext p0);
    
    void enterWeekField(final HqlParser.WeekFieldContext p0);
    
    void exitWeekField(final HqlParser.WeekFieldContext p0);
    
    void enterTimeZoneField(final HqlParser.TimeZoneFieldContext p0);
    
    void exitTimeZoneField(final HqlParser.TimeZoneFieldContext p0);
    
    void enterDateOrTimeField(final HqlParser.DateOrTimeFieldContext p0);
    
    void exitDateOrTimeField(final HqlParser.DateOrTimeFieldContext p0);
    
    void enterPositionFunction(final HqlParser.PositionFunctionContext p0);
    
    void exitPositionFunction(final HqlParser.PositionFunctionContext p0);
    
    void enterPositionFunctionPatternArgument(final HqlParser.PositionFunctionPatternArgumentContext p0);
    
    void exitPositionFunctionPatternArgument(final HqlParser.PositionFunctionPatternArgumentContext p0);
    
    void enterPositionFunctionStringArgument(final HqlParser.PositionFunctionStringArgumentContext p0);
    
    void exitPositionFunctionStringArgument(final HqlParser.PositionFunctionStringArgumentContext p0);
    
    void enterCube(final HqlParser.CubeContext p0);
    
    void exitCube(final HqlParser.CubeContext p0);
    
    void enterRollup(final HqlParser.RollupContext p0);
    
    void exitRollup(final HqlParser.RollupContext p0);
    
    void enterNakedIdentifier(final HqlParser.NakedIdentifierContext p0);
    
    void exitNakedIdentifier(final HqlParser.NakedIdentifierContext p0);
    
    void enterIdentifier(final HqlParser.IdentifierContext p0);
    
    void exitIdentifier(final HqlParser.IdentifierContext p0);
}
