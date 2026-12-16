// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ExpressionReplacementWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlSelectionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.ResolvedSqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingAggregateFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.HashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Over;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryTransformer;

public class AggregateWindowEmulationQueryTransformer implements QueryTransformer
{
    private final Over<Object> windowFunction;
    private final List<SortSpecification> withinGroup;
    private final List<SqlAstNode> arguments;
    
    public AggregateWindowEmulationQueryTransformer(final Over<Object> windowFunction, final List<SortSpecification> withinGroup, final List<SqlAstNode> arguments) {
        this.windowFunction = windowFunction;
        this.withinGroup = withinGroup;
        this.arguments = arguments;
    }
    
    @Override
    public QuerySpec transform(final CteContainer cteContainer, final QuerySpec querySpec, final SqmToSqlAstConverter converter) {
        final SessionFactoryImplementor factory = converter.getCreationContext().getSessionFactory();
        final QuerySpec outerQuerySpec = new QuerySpec(querySpec.isRoot());
        final String identifierVariable = "hhh_";
        final NavigablePath navigablePath = new NavigablePath("hhh_", "hhh_");
        final SelectClause selectClause = outerQuerySpec.getSelectClause();
        final QuerySpec subQuerySpec = querySpec.asSubQuery();
        final SelectClause subSelectClause = subQuerySpec.getSelectClause();
        final List<SqlSelection> subSelections = subSelectClause.getSqlSelections();
        final List<String> columnNames = new ArrayList<String>(subSelections.size());
        final Map<Expression, Integer> selectionMapping = new HashMap<Expression, Integer>(subSelections.size());
        for (int i = 0; i < subSelections.size(); ++i) {
            final BasicValuedMapping mapping = (BasicValuedMapping)subSelections.get(i).getExpressionType();
            final String columnName = "col" + i;
            final ColumnReference columnReference = new ColumnReference("hhh_", columnName, false, null, mapping.getJdbcMapping());
            final Expression expression = subSelections.get(i).getExpression();
            Expression finalExpression;
            if (expression == this.windowFunction) {
                finalExpression = new SelfRenderingAggregateFunctionSqlAstExpression("min", (sqlAppender, sqlAstArguments, returnType, walker1) -> {
                    sqlAppender.appendSql("min(");
                    sqlAstArguments.get(0).accept(walker1);
                    sqlAppender.append(')');
                    return;
                }, Collections.singletonList(columnReference), null, (ReturnableType<?>)mapping.getMappedType(), expression.getExpressionType());
            }
            else {
                finalExpression = columnReference;
                selectionMapping.put(expression, i);
            }
            columnNames.add(columnName);
            selectClause.addSqlSelection(new ResolvedSqlSelection(i, finalExpression, (BasicType<Object>)mapping.getJdbcMapping()));
        }
        final List<Expression> groupByExpressions = new ArrayList<Expression>(subQuerySpec.getGroupByClauseExpressions().size());
        for (Expression groupByClauseExpression : subQuerySpec.getGroupByClauseExpressions()) {
            Expression outerGroupByExpression;
            Expression realExpression;
            if (groupByClauseExpression instanceof SqlSelectionExpression) {
                final SqlSelection selection = ((SqlSelectionExpression)groupByClauseExpression).getSelection();
                outerGroupByExpression = new SqlSelectionExpression(selectClause.getSqlSelections().get(selection.getValuesArrayPosition()));
                realExpression = selection.getExpression();
            }
            else {
                if (groupByClauseExpression instanceof SqmPathInterpretation) {
                    realExpression = ((SqmPathInterpretation)groupByClauseExpression).getSqlExpression();
                }
                else {
                    realExpression = groupByClauseExpression;
                }
                final Integer position = selectionMapping.get(realExpression);
                if (position == null) {
                    final int valuesPosition = selectClause.getSqlSelections().size();
                    final String columnName2 = "col" + valuesPosition;
                    final JdbcMapping jdbcMapping = realExpression.getExpressionType().getSingleJdbcMapping();
                    final ColumnReference columnReference2 = new ColumnReference("hhh_", columnName2, false, null, jdbcMapping);
                    final int subValuesPosition = subSelectClause.getSqlSelections().size();
                    final SqlSelection subSelection = new ResolvedSqlSelection(subValuesPosition, realExpression, (BasicType<Object>)jdbcMapping);
                    columnNames.add(columnName2);
                    subSelectClause.addSqlSelection(subSelection);
                    outerGroupByExpression = columnReference2;
                    selectionMapping.put(realExpression, subValuesPosition);
                }
                else {
                    outerGroupByExpression = new SqlSelectionExpression(selectClause.getSqlSelections().get(position));
                }
            }
            this.windowFunction.getPartitions().add(realExpression);
            groupByExpressions.add(outerGroupByExpression);
        }
        outerQuerySpec.setGroupByClauseExpressions(groupByExpressions);
        subQuerySpec.setGroupByClauseExpressions(null);
        if (subQuerySpec.getHavingClauseRestrictions() != null) {
            final Predicate predicate = new ExpressionReplacementWalker() {
                @Override
                protected <X extends SqlAstNode> X replaceExpression(final X expression) {
                    if (expression instanceof Literal || expression instanceof JdbcParameter) {
                        return expression;
                    }
                    Expression outerExpression;
                    if (expression instanceof SqlSelectionExpression) {
                        final SqlSelection selection = ((SqlSelectionExpression)expression).getSelection();
                        outerExpression = selectClause.getSqlSelections().get(selection.getValuesArrayPosition()).getExpression();
                    }
                    else {
                        Expression realExpression;
                        if (expression instanceof SqmPathInterpretation) {
                            realExpression = ((SqmPathInterpretation)expression).getSqlExpression();
                        }
                        else {
                            realExpression = (Expression)expression;
                        }
                        final Integer position = selectionMapping.get(realExpression);
                        if (position == null) {
                            final int valuesPosition = selectClause.getSqlSelections().size();
                            final String columnName = "col" + valuesPosition;
                            final JdbcMapping jdbcMapping = realExpression.getExpressionType().getSingleJdbcMapping();
                            final ColumnReference columnReference = new ColumnReference("hhh_", columnName, false, null, jdbcMapping);
                            final int subValuesPosition = subSelectClause.getSqlSelections().size();
                            final SqlSelection subSelection = new ResolvedSqlSelection(subValuesPosition, realExpression, (BasicType<Object>)jdbcMapping);
                            columnNames.add(columnName);
                            subSelectClause.addSqlSelection(subSelection);
                            outerExpression = columnReference;
                            selectionMapping.put(realExpression, subValuesPosition);
                        }
                        else {
                            outerExpression = selectClause.getSqlSelections().get(position).getExpression();
                        }
                    }
                    return (X)outerExpression;
                }
            }.replaceExpressions(subQuerySpec.getHavingClauseRestrictions());
            outerQuerySpec.setHavingClauseRestrictions(predicate);
            subQuerySpec.setHavingClauseRestrictions(null);
        }
        if (subQuerySpec.hasSortSpecifications()) {
            for (SortSpecification sortSpecification : subQuerySpec.getSortSpecifications()) {
                final Expression sortExpression = sortSpecification.getSortExpression();
                Expression outerSortExpression;
                if (sortExpression instanceof SqlSelectionExpression) {
                    final SqlSelection selection = ((SqlSelectionExpression)sortExpression).getSelection();
                    outerSortExpression = new SqlSelectionExpression(selectClause.getSqlSelections().get(selection.getValuesArrayPosition()));
                }
                else {
                    Expression realExpression2;
                    if (sortExpression instanceof SqmPathInterpretation) {
                        realExpression2 = ((SqmPathInterpretation)sortExpression).getSqlExpression();
                    }
                    else {
                        realExpression2 = sortExpression;
                    }
                    final Integer position2 = selectionMapping.get(realExpression2);
                    if (position2 == null) {
                        final int valuesPosition2 = selectClause.getSqlSelections().size();
                        final String columnName3 = "col" + valuesPosition2;
                        final JdbcMapping jdbcMapping2 = realExpression2.getExpressionType().getSingleJdbcMapping();
                        final ColumnReference columnReference3 = new ColumnReference("hhh_", columnName3, false, null, jdbcMapping2);
                        final int subValuesPosition2 = subSelectClause.getSqlSelections().size();
                        final SqlSelection subSelection2 = new ResolvedSqlSelection(subValuesPosition2, realExpression2, (BasicType<Object>)jdbcMapping2);
                        columnNames.add(columnName3);
                        subSelectClause.addSqlSelection(subSelection2);
                        outerSortExpression = columnReference3;
                        selectionMapping.put(realExpression2, subValuesPosition2);
                    }
                    else {
                        outerSortExpression = new SqlSelectionExpression(selectClause.getSqlSelections().get(position2));
                    }
                }
                outerQuerySpec.addSortSpecification(new SortSpecification(outerSortExpression, sortSpecification.getSortOrder(), sortSpecification.getNullPrecedence()));
            }
            subQuerySpec.getSortSpecifications().clear();
        }
        final int selectionOffset = columnNames.size();
        final List<ColumnReference> sortingColumns = new ArrayList<ColumnReference>(this.withinGroup.size());
        for (int j = 0; j < this.withinGroup.size(); ++j) {
            final int valueIndex = selectionOffset + j;
            final Expression sortExpression2 = this.withinGroup.get(j).getSortExpression();
            final BasicValuedMapping mapping2 = (BasicValuedMapping)sortExpression2.getExpressionType();
            final String columnName2 = "col" + valueIndex;
            final int oldValueIndex = subSelectClause.getSqlSelections().size();
            columnNames.add(columnName2);
            subSelectClause.addSqlSelection(new ResolvedSqlSelection(oldValueIndex, sortExpression2, (BasicType<Object>)mapping2.getJdbcMapping()));
            sortingColumns.add(new ColumnReference("hhh_", columnName2, false, null, mapping2.getJdbcMapping()));
        }
        if (this.arguments != null) {
            switch (this.arguments.size()) {
                case 0: {
                    break;
                }
                case 1: {
                    outerQuerySpec.applyPredicate(new ComparisonPredicate(sortingColumns.get(0), ComparisonOperator.EQUAL, this.arguments.get(0)));
                    break;
                }
                default: {
                    outerQuerySpec.applyPredicate(new ComparisonPredicate(new SqlTuple(sortingColumns, null), ComparisonOperator.EQUAL, new SqlTuple((List<? extends Expression>)this.arguments, null)));
                    break;
                }
            }
        }
        final QueryPartTableGroup queryPartTableGroup = new QueryPartTableGroup(navigablePath, null, new SelectStatement(subQuerySpec), "hhh_", columnNames, false, true, factory);
        outerQuerySpec.getFromClause().addRoot(queryPartTableGroup);
        outerQuerySpec.setOffsetClauseExpression(subQuerySpec.getOffsetClauseExpression());
        outerQuerySpec.setFetchClauseExpression(subQuerySpec.getFetchClauseExpression(), subQuerySpec.getFetchClauseType());
        subQuerySpec.setOffsetClauseExpression(null);
        subQuerySpec.setFetchClauseExpression(null, null);
        return outerQuerySpec;
    }
}
