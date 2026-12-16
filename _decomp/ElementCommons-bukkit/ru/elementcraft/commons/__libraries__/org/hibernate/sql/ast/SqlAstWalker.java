// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnWriteFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.Conversion;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.SelfRenderingPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ThruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.LikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InArrayPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.GroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.SqlFragmentPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.FilterPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SqlAstWalker
{
    void visitSelectStatement(final SelectStatement p0);
    
    void visitDeleteStatement(final DeleteStatement p0);
    
    void visitUpdateStatement(final UpdateStatement p0);
    
    void visitInsertStatement(final InsertSelectStatement p0);
    
    void visitAssignment(final Assignment p0);
    
    void visitQueryGroup(final QueryGroup p0);
    
    void visitQuerySpec(final QuerySpec p0);
    
    void visitSortSpecification(final SortSpecification p0);
    
    void visitOffsetFetchClause(final QueryPart p0);
    
    void visitSelectClause(final SelectClause p0);
    
    void visitSqlSelection(final SqlSelection p0);
    
    void visitFromClause(final FromClause p0);
    
    void visitTableGroup(final TableGroup p0);
    
    void visitTableGroupJoin(final TableGroupJoin p0);
    
    void visitNamedTableReference(final NamedTableReference p0);
    
    void visitValuesTableReference(final ValuesTableReference p0);
    
    void visitQueryPartTableReference(final QueryPartTableReference p0);
    
    void visitFunctionTableReference(final FunctionTableReference p0);
    
    void visitTableReferenceJoin(final TableReferenceJoin p0);
    
    void visitColumnReference(final ColumnReference p0);
    
    void visitNestedColumnReference(final NestedColumnReference p0);
    
    void visitAggregateColumnWriteExpression(final AggregateColumnWriteExpression p0);
    
    void visitExtractUnit(final ExtractUnit p0);
    
    void visitFormat(final Format p0);
    
    void visitDistinct(final Distinct p0);
    
    void visitOverflow(final Overflow p0);
    
    void visitStar(final Star p0);
    
    void visitTrimSpecification(final TrimSpecification p0);
    
    void visitCastTarget(final CastTarget p0);
    
    void visitBinaryArithmeticExpression(final BinaryArithmeticExpression p0);
    
    void visitCaseSearchedExpression(final CaseSearchedExpression p0);
    
    void visitCaseSimpleExpression(final CaseSimpleExpression p0);
    
    void visitAny(final Any p0);
    
    void visitEvery(final Every p0);
    
    void visitSummarization(final Summarization p0);
    
    void visitOver(final Over<?> p0);
    
    void visitSelfRenderingExpression(final SelfRenderingExpression p0);
    
    void visitSqlSelectionExpression(final SqlSelectionExpression p0);
    
    void visitEntityTypeLiteral(final EntityTypeLiteral p0);
    
    void visitEmbeddableTypeLiteral(final EmbeddableTypeLiteral p0);
    
    void visitTuple(final SqlTuple p0);
    
    void visitCollation(final Collation p0);
    
    void visitParameter(final JdbcParameter p0);
    
    void visitJdbcLiteral(final JdbcLiteral<?> p0);
    
    void visitQueryLiteral(final QueryLiteral<?> p0);
    
     <N extends Number> void visitUnparsedNumericLiteral(final UnparsedNumericLiteral<N> p0);
    
    void visitUnaryOperationExpression(final UnaryOperation p0);
    
    void visitModifiedSubQueryExpression(final ModifiedSubQueryExpression p0);
    
    void visitBooleanExpressionPredicate(final BooleanExpressionPredicate p0);
    
    void visitBetweenPredicate(final BetweenPredicate p0);
    
    void visitFilterPredicate(final FilterPredicate p0);
    
    void visitFilterFragmentPredicate(final FilterPredicate.FilterFragmentPredicate p0);
    
    void visitSqlFragmentPredicate(final SqlFragmentPredicate p0);
    
    void visitGroupedPredicate(final GroupedPredicate p0);
    
    void visitInListPredicate(final InListPredicate p0);
    
    void visitInSubQueryPredicate(final InSubQueryPredicate p0);
    
    void visitInArrayPredicate(final InArrayPredicate p0);
    
    void visitExistsPredicate(final ExistsPredicate p0);
    
    void visitJunction(final Junction p0);
    
    void visitLikePredicate(final LikePredicate p0);
    
    void visitNegatedPredicate(final NegatedPredicate p0);
    
    void visitNullnessPredicate(final NullnessPredicate p0);
    
    void visitThruthnessPredicate(final ThruthnessPredicate p0);
    
    void visitRelationalPredicate(final ComparisonPredicate p0);
    
    void visitSelfRenderingPredicate(final SelfRenderingPredicate p0);
    
    void visitDurationUnit(final DurationUnit p0);
    
    void visitDuration(final Duration p0);
    
    void visitConversion(final Conversion p0);
    
    void visitStandardTableInsert(final TableInsertStandard p0);
    
    void visitCustomTableInsert(final TableInsertCustomSql p0);
    
    void visitStandardTableDelete(final TableDeleteStandard p0);
    
    void visitCustomTableDelete(final TableDeleteCustomSql p0);
    
    void visitStandardTableUpdate(final TableUpdateStandard p0);
    
    void visitOptionalTableUpdate(final OptionalTableUpdate p0);
    
    void visitCustomTableUpdate(final TableUpdateCustomSql p0);
    
    void visitColumnWriteFragment(final ColumnWriteFragment p0);
}
