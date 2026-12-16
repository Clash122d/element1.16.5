// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlSelectionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EmbeddableTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EntityTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.FilterPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Every;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InArrayPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.Conversion;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.TrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Star;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Overflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Format;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Over;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.FunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AggregateFunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class AggregateFunctionChecker extends AbstractSqlAstWalker
{
    private static final AggregateFunctionChecker INSTANCE;
    
    public static boolean hasAggregateFunctions(final Expression expression) {
        try {
            expression.accept(AggregateFunctionChecker.INSTANCE);
            return false;
        }
        catch (final AggregateFunctionException ex) {
            return true;
        }
    }
    
    public static boolean hasAggregateFunctions(final QuerySpec querySpec) {
        try {
            querySpec.getSelectClause().accept(AggregateFunctionChecker.INSTANCE);
            final AggregateFunctionChecker instance = AggregateFunctionChecker.INSTANCE;
            Objects.requireNonNull(instance);
            querySpec.visitSortSpecifications(instance::visitSortSpecification);
            return false;
        }
        catch (final AggregateFunctionException ex) {
            return true;
        }
    }
    
    @Override
    public void visitSelfRenderingExpression(final SelfRenderingExpression expression) {
        if (expression instanceof AggregateFunctionExpression) {
            throw new AggregateFunctionException();
        }
        if (expression instanceof FunctionExpression) {
            for (final SqlAstNode argument : ((FunctionExpression)expression).getArguments()) {
                argument.accept(this);
            }
        }
    }
    
    @Override
    public void visitOver(final Over<?> over) {
        if (over.getExpression() instanceof AggregateFunctionExpression) {
            final AggregateFunctionExpression aggregate = (AggregateFunctionExpression)over.getExpression();
            for (final SqlAstNode argument : aggregate.getArguments()) {
                argument.accept(this);
            }
            if (aggregate.getFilter() != null) {
                aggregate.getFilter().accept(this);
            }
        }
        else {
            over.getExpression().accept(this);
        }
    }
    
    @Override
    public void visitSelectStatement(final SelectStatement statement) {
    }
    
    @Override
    public void visitDeleteStatement(final DeleteStatement statement) {
    }
    
    @Override
    public void visitUpdateStatement(final UpdateStatement statement) {
    }
    
    @Override
    public void visitInsertStatement(final InsertSelectStatement statement) {
    }
    
    @Override
    public void visitAssignment(final Assignment assignment) {
    }
    
    @Override
    public void visitQueryGroup(final QueryGroup queryGroup) {
    }
    
    @Override
    public void visitQuerySpec(final QuerySpec querySpec) {
    }
    
    @Override
    public void visitColumnReference(final ColumnReference columnReference) {
    }
    
    @Override
    public void visitExtractUnit(final ExtractUnit extractUnit) {
    }
    
    @Override
    public void visitFormat(final Format format) {
    }
    
    @Override
    public void visitDistinct(final Distinct distinct) {
    }
    
    @Override
    public void visitOverflow(final Overflow overflow) {
    }
    
    @Override
    public void visitStar(final Star star) {
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart querySpec) {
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
    public void visitDuration(final Duration duration) {
    }
    
    @Override
    public void visitConversion(final Conversion conversion) {
    }
    
    @Override
    public void visitInListPredicate(final InListPredicate inListPredicate) {
    }
    
    @Override
    public void visitInArrayPredicate(final InArrayPredicate predicate) {
    }
    
    @Override
    public void visitInSubQueryPredicate(final InSubQueryPredicate inSubQueryPredicate) {
    }
    
    @Override
    public void visitModifiedSubQueryExpression(final ModifiedSubQueryExpression expression) {
    }
    
    @Override
    public void visitAny(final Any any) {
    }
    
    @Override
    public void visitEvery(final Every every) {
    }
    
    @Override
    public void visitExistsPredicate(final ExistsPredicate existsPredicate) {
    }
    
    @Override
    public void visitFilterPredicate(final FilterPredicate filterPredicate) {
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
    public void visitSummarization(final Summarization every) {
    }
    
    @Override
    public void visitEntityTypeLiteral(final EntityTypeLiteral expression) {
    }
    
    @Override
    public void visitEmbeddableTypeLiteral(final EmbeddableTypeLiteral expression) {
    }
    
    @Override
    public void visitSqlSelectionExpression(final SqlSelectionExpression expression) {
    }
    
    @Override
    public void visitNamedTableReference(final NamedTableReference tableReference) {
    }
    
    @Override
    public void visitValuesTableReference(final ValuesTableReference tableReference) {
    }
    
    @Override
    public void visitQueryPartTableReference(final QueryPartTableReference tableReference) {
    }
    
    @Override
    public void visitFunctionTableReference(final FunctionTableReference tableReference) {
    }
    
    @Override
    public void visitTableReferenceJoin(final TableReferenceJoin tableReferenceJoin) {
    }
    
    @Override
    public void visitFromClause(final FromClause fromClause) {
    }
    
    @Override
    public void visitTableGroup(final TableGroup tableGroup) {
    }
    
    @Override
    public void visitTableGroupJoin(final TableGroupJoin tableGroupJoin) {
    }
    
    static {
        INSTANCE = new AggregateFunctionChecker();
    }
    
    private static class AggregateFunctionException extends RuntimeException
    {
    }
}
