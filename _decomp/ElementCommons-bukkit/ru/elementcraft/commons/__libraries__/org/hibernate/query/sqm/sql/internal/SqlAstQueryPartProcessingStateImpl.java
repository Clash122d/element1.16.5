// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstQueryPartProcessingState;

public class SqlAstQueryPartProcessingStateImpl extends AbstractSqlAstQueryNodeProcessingStateImpl implements SqlAstQueryPartProcessingState
{
    private final QueryPart queryPart;
    private final boolean deduplicateSelectionItems;
    private FetchParent nestingFetchParent;
    private Map<?, ?> sqlSelectionMap;
    private int nextJdbcPosition;
    
    public SqlAstQueryPartProcessingStateImpl(final QueryPart queryPart, final SqlAstProcessingState parent, final SqlAstCreationState creationState, final Supplier<Clause> currentClauseAccess, final boolean deduplicateSelectionItems) {
        super(parent, creationState, currentClauseAccess);
        this.nextJdbcPosition = 1;
        this.queryPart = queryPart;
        this.deduplicateSelectionItems = deduplicateSelectionItems;
    }
    
    public SqlAstQueryPartProcessingStateImpl(final QueryPart queryPart, final SqlAstProcessingState parent, final SqlAstCreationState creationState, final Function<SqlExpressionResolver, SqlExpressionResolver> expressionResolverDecorator, final Supplier<Clause> currentClauseAccess, final boolean deduplicateSelectionItems) {
        super(parent, creationState, expressionResolverDecorator, currentClauseAccess);
        this.nextJdbcPosition = 1;
        this.queryPart = queryPart;
        this.deduplicateSelectionItems = deduplicateSelectionItems;
    }
    
    public FetchParent getNestingFetchParent() {
        return this.nestingFetchParent;
    }
    
    public void setNestingFetchParent(final FetchParent nestedParent) {
        this.nestingFetchParent = nestedParent;
    }
    
    @Override
    public QueryPart getInflightQueryPart() {
        return this.queryPart;
    }
    
    @Override
    public FromClause getFromClause() {
        return this.queryPart.getLastQuerySpec().getFromClause();
    }
    
    @Override
    public void applyPredicate(final Predicate predicate) {
        this.queryPart.getLastQuerySpec().applyPredicate(predicate);
    }
    
    @Override
    public SqlSelection resolveSqlSelection(final Expression expression, final JavaType<?> javaType, final FetchParent fetchParent, final TypeConfiguration typeConfiguration) {
        if (this.nestingFetchParent != null) {
            if (!(expression instanceof ColumnReference)) {
                throw new IllegalArgumentException("Illegal expression passed for nested fetching: " + expression);
            }
            final String selectableName = ((ColumnReference)expression).getSelectableName();
            final int selectableIndex = this.nestingFetchParent.getReferencedMappingType().getSelectableIndex(selectableName);
            if (selectableIndex != -1) {
                return expression.createSqlSelection(-1, selectableIndex, javaType, true, typeConfiguration);
            }
        }
        Map<Expression, Object> selectionMap;
        if (this.deduplicateSelectionItems) {
            if (this.sqlSelectionMap == null) {
                this.sqlSelectionMap = new HashMap<Object, Object>();
            }
            selectionMap = (Map<Expression, Object>)this.sqlSelectionMap;
        }
        else if (fetchParent != null) {
            final FetchParent root = fetchParent.getRoot();
            if (this.sqlSelectionMap == null) {
                final Map<FetchParent, Map<Expression, Object>> fetchParentSqlSelectionMap = (Map<FetchParent, Map<Expression, Object>>)(this.sqlSelectionMap = new HashMap<Object, Object>());
                fetchParentSqlSelectionMap.put(root, selectionMap = new HashMap<Expression, Object>());
            }
            else {
                final Map<FetchParent, Map<Expression, Object>> fetchParentSqlSelectionMap = (Map<FetchParent, Map<Expression, Object>>)this.sqlSelectionMap;
                final Map<Expression, Object> map = fetchParentSqlSelectionMap.get(root);
                if (map == null) {
                    fetchParentSqlSelectionMap.put(root, selectionMap = new HashMap<Expression, Object>());
                }
                else {
                    selectionMap = map;
                }
            }
        }
        else {
            selectionMap = null;
        }
        Object existingSelection;
        int jdbcPosition;
        if (selectionMap != null) {
            existingSelection = selectionMap.get(expression);
            if (existingSelection != null) {
                if (existingSelection instanceof SqlSelection) {
                    final SqlSelection sqlSelection = (SqlSelection)existingSelection;
                    if (sqlSelection.getExpressionType() == expression.getExpressionType()) {
                        return sqlSelection;
                    }
                    jdbcPosition = sqlSelection.getJdbcResultSetIndex();
                }
                else {
                    final SqlSelection[] array;
                    final SqlSelection[] selections = array = (SqlSelection[])existingSelection;
                    for (final SqlSelection sqlSelection2 : array) {
                        if (sqlSelection2.getExpressionType() == expression.getExpressionType()) {
                            return sqlSelection2;
                        }
                    }
                    jdbcPosition = selections[0].getJdbcResultSetIndex();
                }
            }
            else {
                jdbcPosition = this.nextJdbcPosition++;
            }
        }
        else {
            jdbcPosition = this.nextJdbcPosition++;
            existingSelection = null;
        }
        final boolean virtual = existingSelection != null;
        final SelectClause selectClause = ((QuerySpec)this.queryPart).getSelectClause();
        final int valuesArrayPosition = selectClause.getSqlSelections().size();
        SqlSelection sqlSelection3;
        if (this.isTopLevel()) {
            sqlSelection3 = expression.createDomainResultSqlSelection(jdbcPosition, valuesArrayPosition, javaType, virtual, typeConfiguration);
        }
        else {
            sqlSelection3 = expression.createSqlSelection(jdbcPosition, valuesArrayPosition, javaType, virtual, typeConfiguration);
        }
        selectClause.addSqlSelection(sqlSelection3);
        if (selectionMap != null) {
            if (virtual) {
                SqlSelection[] selections2;
                if (existingSelection instanceof SqlSelection) {
                    selections2 = new SqlSelection[] { (SqlSelection)existingSelection, null };
                }
                else {
                    final SqlSelection[] existingSelections = (SqlSelection[])existingSelection;
                    selections2 = new SqlSelection[existingSelections.length + 1];
                    System.arraycopy(existingSelections, 0, selections2, 0, existingSelections.length);
                }
                selections2[selections2.length - 1] = sqlSelection3;
                selectionMap.put(expression, selections2);
            }
            else {
                selectionMap.put(expression, sqlSelection3);
            }
        }
        return sqlSelection3;
    }
}
