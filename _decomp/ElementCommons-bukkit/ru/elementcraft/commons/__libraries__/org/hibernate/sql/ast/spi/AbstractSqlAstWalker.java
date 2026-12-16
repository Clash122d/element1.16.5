// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnWriteFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EmbeddableTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EntityTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.UnparsedNumericLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.SqlFragmentPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.FilterPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.TrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Star;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Format;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AggregateColumnWriteExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.NestedColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlSelectionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InArrayPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.Conversion;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Overflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Over;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.SelfRenderingPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ThruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.LikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.GroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.UnaryOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Collation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSimpleExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.OrderedSetAggregateFunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AggregateFunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.FunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Every;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;

public class AbstractSqlAstWalker implements SqlAstWalker
{
    @Override
    public void visitAny(final Any any) {
        any.getSubquery().accept(this);
    }
    
    @Override
    public void visitEvery(final Every every) {
        every.getSubquery().accept(this);
    }
    
    @Override
    public void visitSelfRenderingExpression(final SelfRenderingExpression expression) {
        if (expression instanceof FunctionExpression) {
            final FunctionExpression functionExpression = (FunctionExpression)expression;
            for (final SqlAstNode argument : functionExpression.getArguments()) {
                argument.accept(this);
            }
            if (expression instanceof AggregateFunctionExpression) {
                final AggregateFunctionExpression aggregateFunctionExpression = (AggregateFunctionExpression)expression;
                if (aggregateFunctionExpression.getFilter() != null) {
                    aggregateFunctionExpression.getFilter().accept(this);
                }
                if (expression instanceof OrderedSetAggregateFunctionExpression) {
                    for (final SortSpecification specification : ((OrderedSetAggregateFunctionExpression)expression).getWithinGroup()) {
                        specification.accept(this);
                    }
                }
            }
        }
    }
    
    @Override
    public void visitSortSpecification(final SortSpecification sortSpecification) {
        sortSpecification.getSortExpression().accept(this);
    }
    
    @Override
    public void visitSelectClause(final SelectClause selectClause) {
        for (final SqlSelection sqlSelection : selectClause.getSqlSelections()) {
            sqlSelection.accept(this);
        }
    }
    
    @Override
    public void visitSqlSelection(final SqlSelection sqlSelection) {
        sqlSelection.getExpression().accept(this);
    }
    
    @Override
    public void visitBinaryArithmeticExpression(final BinaryArithmeticExpression arithmeticExpression) {
        arithmeticExpression.getLeftHandOperand().accept(this);
        arithmeticExpression.getRightHandOperand().accept(this);
    }
    
    @Override
    public void visitCaseSearchedExpression(final CaseSearchedExpression caseSearchedExpression) {
        for (final CaseSearchedExpression.WhenFragment whenFragment : caseSearchedExpression.getWhenFragments()) {
            whenFragment.getPredicate().accept(this);
            whenFragment.getResult().accept(this);
        }
        if (caseSearchedExpression.getOtherwise() != null) {
            caseSearchedExpression.getOtherwise().accept(this);
        }
    }
    
    @Override
    public void visitCaseSimpleExpression(final CaseSimpleExpression caseSimpleExpression) {
        caseSimpleExpression.getFixture().accept(this);
        for (final CaseSimpleExpression.WhenFragment whenFragment : caseSimpleExpression.getWhenFragments()) {
            whenFragment.getCheckValue().accept(this);
            whenFragment.getResult().accept(this);
        }
        if (caseSimpleExpression.getOtherwise() != null) {
            caseSimpleExpression.getOtherwise().accept(this);
        }
    }
    
    @Override
    public void visitTuple(final SqlTuple tuple) {
        for (final Expression expression : tuple.getExpressions()) {
            expression.accept(this);
        }
    }
    
    @Override
    public void visitCollation(final Collation collation) {
    }
    
    @Override
    public void visitUnaryOperationExpression(final UnaryOperation unaryOperationExpression) {
        unaryOperationExpression.getOperand().accept(this);
    }
    
    @Override
    public void visitModifiedSubQueryExpression(final ModifiedSubQueryExpression expression) {
        expression.getSubQuery().accept(this);
    }
    
    @Override
    public void visitBooleanExpressionPredicate(final BooleanExpressionPredicate booleanExpressionPredicate) {
        booleanExpressionPredicate.getExpression().accept(this);
    }
    
    @Override
    public void visitBetweenPredicate(final BetweenPredicate betweenPredicate) {
        betweenPredicate.getExpression().accept(this);
        betweenPredicate.getLowerBound().accept(this);
        betweenPredicate.getUpperBound().accept(this);
    }
    
    @Override
    public void visitGroupedPredicate(final GroupedPredicate groupedPredicate) {
        groupedPredicate.getSubPredicate().accept(this);
    }
    
    @Override
    public void visitJunction(final Junction junction) {
        for (final Predicate predicate : junction.getPredicates()) {
            predicate.accept(this);
        }
    }
    
    @Override
    public void visitLikePredicate(final LikePredicate likePredicate) {
        likePredicate.getMatchExpression().accept(this);
        if (likePredicate.getEscapeCharacter() != null) {
            likePredicate.getEscapeCharacter().accept(this);
        }
        likePredicate.getPattern().accept(this);
    }
    
    @Override
    public void visitNegatedPredicate(final NegatedPredicate negatedPredicate) {
        negatedPredicate.getPredicate().accept(this);
    }
    
    @Override
    public void visitNullnessPredicate(final NullnessPredicate nullnessPredicate) {
        nullnessPredicate.getExpression().accept(this);
    }
    
    @Override
    public void visitThruthnessPredicate(final ThruthnessPredicate thruthnessPredicate) {
        thruthnessPredicate.getExpression().accept(this);
    }
    
    @Override
    public void visitRelationalPredicate(final ComparisonPredicate comparisonPredicate) {
        comparisonPredicate.getLeftHandExpression().accept(this);
        comparisonPredicate.getRightHandExpression().accept(this);
    }
    
    @Override
    public void visitSelfRenderingPredicate(final SelfRenderingPredicate selfRenderingPredicate) {
        selfRenderingPredicate.getSelfRenderingExpression().accept(this);
    }
    
    @Override
    public void visitOver(final Over<?> over) {
        over.getExpression().accept(this);
        for (final Expression partition : over.getPartitions()) {
            partition.accept(this);
        }
        for (final SortSpecification sortSpecification : over.getOrderList()) {
            sortSpecification.accept(this);
        }
        if (over.getStartExpression() != null) {
            over.getStartExpression().accept(this);
        }
        if (over.getEndExpression() != null) {
            over.getEndExpression().accept(this);
        }
    }
    
    @Override
    public void visitSelectStatement(final SelectStatement statement) {
        for (final CteStatement cteStatement : statement.getCteStatements().values()) {
            cteStatement.getCteDefinition().accept(this);
        }
        statement.getQueryPart().accept(this);
    }
    
    @Override
    public void visitDeleteStatement(final DeleteStatement statement) {
        for (final CteStatement cteStatement : statement.getCteStatements().values()) {
            cteStatement.getCteDefinition().accept(this);
        }
        statement.getRestriction().accept(this);
    }
    
    @Override
    public void visitUpdateStatement(final UpdateStatement statement) {
        for (final CteStatement cteStatement : statement.getCteStatements().values()) {
            cteStatement.getCteDefinition().accept(this);
        }
        for (final Assignment assignment : statement.getAssignments()) {
            assignment.accept(this);
        }
        statement.getRestriction().accept(this);
    }
    
    @Override
    public void visitInsertStatement(final InsertSelectStatement statement) {
        for (final CteStatement cteStatement : statement.getCteStatements().values()) {
            cteStatement.getCteDefinition().accept(this);
        }
        if (statement.getSourceSelectStatement() != null) {
            statement.getSourceSelectStatement().accept(this);
        }
        else if (statement.getValuesList() != null) {
            for (final Values values : statement.getValuesList()) {
                for (final Expression expression : values.getExpressions()) {
                    expression.accept(this);
                }
            }
        }
    }
    
    @Override
    public void visitAssignment(final Assignment assignment) {
        assignment.getAssignedValue().accept(this);
    }
    
    @Override
    public void visitQueryGroup(final QueryGroup queryGroup) {
        for (final QueryPart queryPart : queryGroup.getQueryParts()) {
            queryPart.accept(this);
        }
        this.visitOffsetFetchClause(queryGroup);
    }
    
    @Override
    public void visitQuerySpec(final QuerySpec querySpec) {
        querySpec.getSelectClause().accept(this);
        querySpec.getFromClause().accept(this);
        if (querySpec.getWhereClauseRestrictions() != null) {
            querySpec.getWhereClauseRestrictions().accept(this);
        }
        for (final Expression groupByClauseExpression : querySpec.getGroupByClauseExpressions()) {
            groupByClauseExpression.accept(this);
        }
        if (querySpec.getHavingClauseRestrictions() != null) {
            querySpec.getHavingClauseRestrictions().accept(this);
        }
        this.visitOffsetFetchClause(querySpec);
    }
    
    @Override
    public void visitDistinct(final Distinct distinct) {
        distinct.getExpression().accept(this);
    }
    
    @Override
    public void visitOverflow(final Overflow overflow) {
        overflow.getSeparatorExpression().accept(this);
        if (overflow.getFillerExpression() != null) {
            overflow.getFillerExpression().accept(this);
        }
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart querySpec) {
        if (querySpec.getSortSpecifications() != null) {
            for (final SortSpecification sortSpecification : querySpec.getSortSpecifications()) {
                sortSpecification.accept(this);
            }
        }
        if (querySpec.getOffsetClauseExpression() != null) {
            querySpec.getOffsetClauseExpression().accept(this);
        }
        if (querySpec.getFetchClauseExpression() != null) {
            querySpec.getFetchClauseExpression().accept(this);
        }
    }
    
    @Override
    public void visitDuration(final Duration duration) {
        duration.getMagnitude().accept(this);
    }
    
    @Override
    public void visitConversion(final Conversion conversion) {
        conversion.getDuration().accept(this);
    }
    
    @Override
    public void visitInListPredicate(final InListPredicate inListPredicate) {
        inListPredicate.getTestExpression().accept(this);
        for (final Expression listExpression : inListPredicate.getListExpressions()) {
            listExpression.accept(this);
        }
    }
    
    @Override
    public void visitInArrayPredicate(final InArrayPredicate predicate) {
        predicate.getTestExpression().accept(this);
        predicate.getArrayParameter().accept(this);
    }
    
    @Override
    public void visitInSubQueryPredicate(final InSubQueryPredicate inSubQueryPredicate) {
        inSubQueryPredicate.getTestExpression().accept(this);
        inSubQueryPredicate.getSubQuery().accept(this);
    }
    
    @Override
    public void visitExistsPredicate(final ExistsPredicate existsPredicate) {
        existsPredicate.getExpression().accept(this);
    }
    
    @Override
    public void visitSummarization(final Summarization every) {
        for (final Expression grouping : every.getGroupings()) {
            grouping.accept(this);
        }
    }
    
    @Override
    public void visitSqlSelectionExpression(final SqlSelectionExpression expression) {
        expression.accept(this);
    }
    
    @Override
    public void visitTableReferenceJoin(final TableReferenceJoin tableReferenceJoin) {
        tableReferenceJoin.getJoinedTableReference().accept(this);
        if (tableReferenceJoin.getPredicate() != null) {
            tableReferenceJoin.getPredicate().accept(this);
        }
    }
    
    @Override
    public void visitFromClause(final FromClause fromClause) {
        for (final TableGroup root : fromClause.getRoots()) {
            root.accept(this);
        }
    }
    
    @Override
    public void visitTableGroup(final TableGroup tableGroup) {
        tableGroup.getPrimaryTableReference().accept(this);
        for (final TableReferenceJoin tableReferenceJoin : tableGroup.getTableReferenceJoins()) {
            tableReferenceJoin.accept(this);
        }
        for (final TableGroupJoin tableGroupJoin : tableGroup.getTableGroupJoins()) {
            tableGroupJoin.accept(this);
        }
        for (final TableGroupJoin nestedTableGroupJoin : tableGroup.getNestedTableGroupJoins()) {
            nestedTableGroupJoin.accept(this);
        }
    }
    
    @Override
    public void visitTableGroupJoin(final TableGroupJoin tableGroupJoin) {
        final TableGroup joinedGroup = tableGroupJoin.getJoinedGroup();
        if (joinedGroup.isInitialized()) {
            joinedGroup.accept(this);
        }
        if (tableGroupJoin.getPredicate() != null) {
            tableGroupJoin.getPredicate().accept(this);
        }
    }
    
    @Override
    public void visitColumnReference(final ColumnReference columnReference) {
    }
    
    @Override
    public void visitNestedColumnReference(final NestedColumnReference nestedColumnReference) {
    }
    
    @Override
    public void visitAggregateColumnWriteExpression(final AggregateColumnWriteExpression aggregateColumnWriteExpression) {
    }
    
    @Override
    public void visitExtractUnit(final ExtractUnit extractUnit) {
    }
    
    @Override
    public void visitFormat(final Format format) {
    }
    
    @Override
    public void visitStar(final Star star) {
    }
    
    @Override
    public void visitTrimSpecification(final TrimSpecification trimSpecification) {
    }
    
    @Override
    public void visitCastTarget(final CastTarget castTarget) {
    }
    
    @Override
    public void visitDurationUnit(final DurationUnit durationUnit) {
    }
    
    @Override
    public void visitFilterPredicate(final FilterPredicate filterPredicate) {
    }
    
    @Override
    public void visitFilterFragmentPredicate(final FilterPredicate.FilterFragmentPredicate fragmentPredicate) {
    }
    
    @Override
    public void visitSqlFragmentPredicate(final SqlFragmentPredicate predicate) {
    }
    
    @Override
    public void visitParameter(final JdbcParameter jdbcParameter) {
    }
    
    @Override
    public void visitJdbcLiteral(final JdbcLiteral<?> jdbcLiteral) {
    }
    
    @Override
    public void visitQueryLiteral(final QueryLiteral<?> queryLiteral) {
    }
    
    @Override
    public <N extends Number> void visitUnparsedNumericLiteral(final UnparsedNumericLiteral<N> literal) {
    }
    
    @Override
    public void visitEntityTypeLiteral(final EntityTypeLiteral expression) {
    }
    
    @Override
    public void visitEmbeddableTypeLiteral(final EmbeddableTypeLiteral expression) {
    }
    
    @Override
    public void visitNamedTableReference(final NamedTableReference tableReference) {
    }
    
    @Override
    public void visitValuesTableReference(final ValuesTableReference tableReference) {
        for (final Values values : tableReference.getValuesList()) {
            for (final Expression expression : values.getExpressions()) {
                expression.accept(this);
            }
        }
    }
    
    @Override
    public void visitQueryPartTableReference(final QueryPartTableReference tableReference) {
        tableReference.getStatement().accept(this);
    }
    
    @Override
    public void visitFunctionTableReference(final FunctionTableReference tableReference) {
        for (final SqlAstNode argument : tableReference.getFunctionExpression().getArguments()) {
            argument.accept(this);
        }
    }
    
    @Override
    public void visitStandardTableInsert(final TableInsertStandard tableInsert) {
        tableInsert.getMutatingTable().accept(this);
        tableInsert.forEachValueBinding((integer, columnValueBinding) -> {
            columnValueBinding.getColumnReference().accept(this);
            columnValueBinding.getValueExpression().accept(this);
            return;
        });
        tableInsert.forEachReturningColumn((integer, columnReference) -> columnReference.accept(this));
    }
    
    @Override
    public void visitCustomTableInsert(final TableInsertCustomSql tableInsert) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitStandardTableUpdate(final TableUpdateStandard tableUpdate) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitOptionalTableUpdate(final OptionalTableUpdate tableUpdate) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitCustomTableUpdate(final TableUpdateCustomSql tableUpdate) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitColumnWriteFragment(final ColumnWriteFragment columnWriteFragment) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitStandardTableDelete(final TableDeleteStandard tableDelete) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitCustomTableDelete(final TableDeleteCustomSql tableDelete) {
        throw new UnsupportedOperationException();
    }
}
