// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnWriteFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.FilterPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.SelfRenderingPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ThruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.LikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InArrayPredicate;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.GroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.SqlFragmentPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.Conversion;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.UnaryOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.UnparsedNumericLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Collation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EmbeddableTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EntityTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlSelectionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Over;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Every;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSimpleExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.TrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Star;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Overflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Format;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AggregateColumnWriteExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.NestedColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;

public class ExpressionReplacementWalker implements SqlAstWalker
{
    private SqlAstNode returnedNode;
    
    public final <X extends SqlAstNode> X replaceExpressions(final X expression) {
        expression.accept(this);
        return (X)this.returnedNode;
    }
    
    protected <X extends SqlAstNode> X replaceExpression(final X expression) {
        return expression;
    }
    
    private void doReplaceExpression(final SqlAstNode expression) {
        this.returnedNode = this.replaceExpression(expression);
    }
    
    @Override
    public void visitColumnReference(final ColumnReference columnReference) {
        this.doReplaceExpression(columnReference);
    }
    
    @Override
    public void visitNestedColumnReference(final NestedColumnReference nestedColumnReference) {
        this.doReplaceExpression(nestedColumnReference);
    }
    
    @Override
    public void visitAggregateColumnWriteExpression(final AggregateColumnWriteExpression aggregateColumnWriteExpression) {
        this.doReplaceExpression(aggregateColumnWriteExpression);
    }
    
    @Override
    public void visitExtractUnit(final ExtractUnit extractUnit) {
        this.doReplaceExpression(extractUnit);
    }
    
    @Override
    public void visitFormat(final Format format) {
        this.doReplaceExpression(format);
    }
    
    @Override
    public void visitDistinct(final Distinct distinct) {
        this.doReplaceExpression(distinct);
    }
    
    @Override
    public void visitOverflow(final Overflow overflow) {
        this.doReplaceExpression(overflow);
    }
    
    @Override
    public void visitStar(final Star star) {
        this.doReplaceExpression(star);
    }
    
    @Override
    public void visitTrimSpecification(final TrimSpecification trimSpecification) {
        this.doReplaceExpression(trimSpecification);
    }
    
    @Override
    public void visitCastTarget(final CastTarget castTarget) {
        this.doReplaceExpression(castTarget);
    }
    
    @Override
    public void visitBinaryArithmeticExpression(final BinaryArithmeticExpression arithmeticExpression) {
        this.doReplaceExpression(arithmeticExpression);
    }
    
    @Override
    public void visitCaseSearchedExpression(final CaseSearchedExpression caseSearchedExpression) {
        this.doReplaceExpression(caseSearchedExpression);
    }
    
    @Override
    public void visitCaseSimpleExpression(final CaseSimpleExpression caseSimpleExpression) {
        this.doReplaceExpression(caseSimpleExpression);
    }
    
    @Override
    public void visitAny(final Any any) {
        this.doReplaceExpression(any);
    }
    
    @Override
    public void visitEvery(final Every every) {
        this.doReplaceExpression(every);
    }
    
    @Override
    public void visitSummarization(final Summarization every) {
        this.doReplaceExpression(every);
    }
    
    @Override
    public void visitOver(final Over<?> over) {
        this.doReplaceExpression(over);
    }
    
    @Override
    public void visitSelfRenderingExpression(final SelfRenderingExpression expression) {
        this.doReplaceExpression(expression);
    }
    
    @Override
    public void visitSqlSelectionExpression(final SqlSelectionExpression expression) {
        this.doReplaceExpression(expression);
    }
    
    @Override
    public void visitEntityTypeLiteral(final EntityTypeLiteral expression) {
        this.doReplaceExpression(expression);
    }
    
    @Override
    public void visitEmbeddableTypeLiteral(final EmbeddableTypeLiteral expression) {
        this.doReplaceExpression(expression);
    }
    
    @Override
    public void visitTuple(final SqlTuple tuple) {
        this.doReplaceExpression(tuple);
    }
    
    @Override
    public void visitCollation(final Collation collation) {
        this.doReplaceExpression(collation);
    }
    
    @Override
    public void visitParameter(final JdbcParameter jdbcParameter) {
        this.doReplaceExpression(jdbcParameter);
    }
    
    @Override
    public void visitJdbcLiteral(final JdbcLiteral<?> jdbcLiteral) {
        this.doReplaceExpression(jdbcLiteral);
    }
    
    @Override
    public void visitQueryLiteral(final QueryLiteral<?> queryLiteral) {
        this.doReplaceExpression(queryLiteral);
    }
    
    @Override
    public <N extends Number> void visitUnparsedNumericLiteral(final UnparsedNumericLiteral<N> literal) {
        this.doReplaceExpression(literal);
    }
    
    @Override
    public void visitUnaryOperationExpression(final UnaryOperation unaryOperationExpression) {
        this.doReplaceExpression(unaryOperationExpression);
    }
    
    @Override
    public void visitModifiedSubQueryExpression(final ModifiedSubQueryExpression expression) {
        this.doReplaceExpression(expression);
    }
    
    @Override
    public void visitDurationUnit(final DurationUnit durationUnit) {
        this.doReplaceExpression(durationUnit);
    }
    
    @Override
    public void visitDuration(final Duration duration) {
        this.doReplaceExpression(duration);
    }
    
    @Override
    public void visitConversion(final Conversion conversion) {
        this.doReplaceExpression(conversion);
    }
    
    @Override
    public void visitBooleanExpressionPredicate(final BooleanExpressionPredicate booleanExpressionPredicate) {
        this.doReplaceExpression(booleanExpressionPredicate);
    }
    
    @Override
    public void visitSqlFragmentPredicate(final SqlFragmentPredicate predicate) {
        this.doReplaceExpression(predicate);
    }
    
    @Override
    public void visitBetweenPredicate(final BetweenPredicate betweenPredicate) {
        final Expression expression = this.replaceExpression(betweenPredicate.getExpression());
        final Expression lowerBound = this.replaceExpression(betweenPredicate.getLowerBound());
        final Expression upperBound = this.replaceExpression(betweenPredicate.getUpperBound());
        if (expression != betweenPredicate.getExpression() || lowerBound != betweenPredicate.getLowerBound() || upperBound != betweenPredicate.getUpperBound()) {
            this.returnedNode = new BetweenPredicate(expression, lowerBound, upperBound, betweenPredicate.isNegated(), betweenPredicate.getExpressionType());
        }
        else {
            this.returnedNode = betweenPredicate;
        }
    }
    
    @Override
    public void visitGroupedPredicate(final GroupedPredicate groupedPredicate) {
        groupedPredicate.getSubPredicate().accept(this);
        if (this.returnedNode != groupedPredicate.getSubPredicate()) {
            this.returnedNode = new GroupedPredicate((Predicate)this.returnedNode);
        }
        else {
            this.returnedNode = groupedPredicate;
        }
    }
    
    @Override
    public void visitInListPredicate(final InListPredicate inListPredicate) {
        final Expression testExpression = this.replaceExpression(inListPredicate.getTestExpression());
        List<Expression> items = null;
        final List<Expression> listExpressions = inListPredicate.getListExpressions();
        for (int i = 0; i < listExpressions.size(); ++i) {
            final Expression listExpression = listExpressions.get(i);
            final Expression newListExpression = this.replaceExpression(listExpression);
            if (newListExpression != listExpression) {
                if (items == null) {
                    items = new ArrayList<Expression>(listExpressions);
                }
                items.set(i, newListExpression);
            }
        }
        if (testExpression != inListPredicate.getTestExpression() || items != null) {
            this.returnedNode = new InListPredicate(testExpression, (items == null) ? listExpressions : items, inListPredicate.isNegated(), inListPredicate.getExpressionType());
        }
        else {
            this.returnedNode = inListPredicate;
        }
    }
    
    @Override
    public void visitInArrayPredicate(final InArrayPredicate inArrayPredicate) {
        final Expression replacedTestExpression = this.replaceExpression(inArrayPredicate.getTestExpression());
        this.returnedNode = new InArrayPredicate(replacedTestExpression, inArrayPredicate.getArrayParameter());
    }
    
    @Override
    public void visitInSubQueryPredicate(final InSubQueryPredicate inSubQueryPredicate) {
        final Expression testExpression = this.replaceExpression(inSubQueryPredicate.getTestExpression());
        final SelectStatement subQuery = this.replaceExpression(inSubQueryPredicate.getSubQuery());
        if (testExpression != inSubQueryPredicate.getTestExpression() || subQuery != inSubQueryPredicate.getSubQuery()) {
            this.returnedNode = new InSubQueryPredicate(testExpression, subQuery, inSubQueryPredicate.isNegated(), inSubQueryPredicate.getExpressionType());
        }
        else {
            this.returnedNode = inSubQueryPredicate;
        }
    }
    
    @Override
    public void visitExistsPredicate(final ExistsPredicate existsPredicate) {
        final SelectStatement selectStatement = this.replaceExpression(existsPredicate.getExpression());
        if (selectStatement != existsPredicate.getExpression()) {
            this.returnedNode = new ExistsPredicate(selectStatement, existsPredicate.isNegated(), existsPredicate.getExpressionType());
        }
        else {
            this.returnedNode = existsPredicate;
        }
    }
    
    @Override
    public void visitJunction(final Junction junction) {
        final List<Predicate> predicates = junction.getPredicates();
        List<Predicate> newPredicates = null;
        for (int i = 0; i < predicates.size(); ++i) {
            predicates.get(i).accept(this);
            if (this.returnedNode != predicates.get(i)) {
                if (newPredicates == null) {
                    newPredicates = new ArrayList<Predicate>(predicates);
                }
                newPredicates.set(i, (Predicate)this.returnedNode);
            }
        }
        if (newPredicates != null) {
            this.returnedNode = new Junction(junction.getNature(), newPredicates, junction.getExpressionType());
        }
        else {
            this.returnedNode = junction;
        }
    }
    
    @Override
    public void visitLikePredicate(final LikePredicate likePredicate) {
        final Expression matchExpression = this.replaceExpression(likePredicate.getMatchExpression());
        final Expression patternExpression = this.replaceExpression(likePredicate.getPattern());
        final Expression escapeExpression = (likePredicate.getEscapeCharacter() == null) ? null : this.replaceExpression(likePredicate.getEscapeCharacter());
        if (matchExpression != likePredicate.getMatchExpression() || patternExpression != likePredicate.getPattern() || escapeExpression != likePredicate.getEscapeCharacter()) {
            this.returnedNode = new LikePredicate(matchExpression, patternExpression, escapeExpression, likePredicate.isNegated(), likePredicate.isCaseSensitive(), likePredicate.getExpressionType());
        }
        else {
            this.returnedNode = likePredicate;
        }
    }
    
    @Override
    public void visitNegatedPredicate(final NegatedPredicate negatedPredicate) {
        negatedPredicate.getPredicate().accept(this);
        if (this.returnedNode != negatedPredicate.getPredicate()) {
            this.returnedNode = new NegatedPredicate((Predicate)this.returnedNode);
        }
        else {
            this.returnedNode = negatedPredicate;
        }
    }
    
    @Override
    public void visitNullnessPredicate(final NullnessPredicate nullnessPredicate) {
        final Expression expression = this.replaceExpression(nullnessPredicate.getExpression());
        if (expression != nullnessPredicate.getExpression()) {
            this.returnedNode = new NullnessPredicate(expression, nullnessPredicate.isNegated(), nullnessPredicate.getExpressionType());
        }
        else {
            this.returnedNode = nullnessPredicate;
        }
    }
    
    @Override
    public void visitThruthnessPredicate(final ThruthnessPredicate thruthnessPredicate) {
        final Expression expression = this.replaceExpression(thruthnessPredicate.getExpression());
        if (expression != thruthnessPredicate.getExpression()) {
            this.returnedNode = new ThruthnessPredicate(expression, thruthnessPredicate.getBooleanValue(), thruthnessPredicate.isNegated(), thruthnessPredicate.getExpressionType());
        }
        else {
            this.returnedNode = thruthnessPredicate;
        }
    }
    
    @Override
    public void visitRelationalPredicate(final ComparisonPredicate comparisonPredicate) {
        final Expression lhs = this.replaceExpression(comparisonPredicate.getLeftHandExpression());
        final Expression rhs = this.replaceExpression(comparisonPredicate.getRightHandExpression());
        if (lhs != comparisonPredicate.getLeftHandExpression() || rhs != comparisonPredicate.getRightHandExpression()) {
            this.returnedNode = new ComparisonPredicate(lhs, comparisonPredicate.getOperator(), rhs, comparisonPredicate.getExpressionType());
        }
        else {
            this.returnedNode = comparisonPredicate;
        }
    }
    
    @Override
    public void visitSelfRenderingPredicate(final SelfRenderingPredicate selfRenderingPredicate) {
        final SelfRenderingExpression selfRenderingExpression = this.replaceExpression(selfRenderingPredicate.getSelfRenderingExpression());
        if (selfRenderingExpression != selfRenderingPredicate.getSelfRenderingExpression()) {
            this.returnedNode = new SelfRenderingPredicate(selfRenderingExpression);
        }
        else {
            this.returnedNode = selfRenderingPredicate;
        }
    }
    
    @Override
    public void visitSelectStatement(final SelectStatement statement) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitDeleteStatement(final DeleteStatement statement) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitUpdateStatement(final UpdateStatement statement) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitInsertStatement(final InsertSelectStatement statement) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitAssignment(final Assignment assignment) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitQueryGroup(final QueryGroup queryGroup) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitQuerySpec(final QuerySpec querySpec) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitSortSpecification(final SortSpecification sortSpecification) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart querySpec) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitSelectClause(final SelectClause selectClause) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitSqlSelection(final SqlSelection sqlSelection) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitFromClause(final FromClause fromClause) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitTableGroup(final TableGroup tableGroup) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitTableGroupJoin(final TableGroupJoin tableGroupJoin) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitNamedTableReference(final NamedTableReference tableReference) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitValuesTableReference(final ValuesTableReference tableReference) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitQueryPartTableReference(final QueryPartTableReference tableReference) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitFunctionTableReference(final FunctionTableReference tableReference) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitTableReferenceJoin(final TableReferenceJoin tableReferenceJoin) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitFilterPredicate(final FilterPredicate filterPredicate) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitFilterFragmentPredicate(final FilterPredicate.FilterFragmentPredicate fragmentPredicate) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitStandardTableInsert(final TableInsertStandard tableInsert) {
        throw new UnsupportedOperationException();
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
    public void visitStandardTableDelete(final TableDeleteStandard tableDelete) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitCustomTableDelete(final TableDeleteCustomSql tableDelete) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitColumnWriteFragment(final ColumnWriteFragment columnWriteFragment) {
        throw new UnsupportedOperationException();
    }
}
