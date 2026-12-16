// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameExclusion;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.FunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Over;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteMaterialization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class OracleSqlAstTranslator<T extends JdbcOperation> extends SqlAstTranslatorWithUpsert<T>
{
    public OracleSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
    }
    
    @Override
    protected void visitInsertStatementOnly(final InsertSelectStatement statement) {
        if (statement.getConflictClause() == null || statement.getConflictClause().isDoNothing()) {
            super.visitInsertStatementOnly(statement);
        }
        else {
            this.visitInsertStatementEmulateMerge(statement);
        }
    }
    
    @Override
    protected void visitUpdateStatementOnly(final UpdateStatement statement) {
        if (AbstractSqlAstTranslator.hasNonTrivialFromClause(statement.getFromClause())) {
            this.visitUpdateStatementEmulateInlineView(statement);
        }
        else {
            this.renderUpdateClause(statement);
            this.renderSetClause(statement.getAssignments());
            this.visitWhereClause(statement.getRestriction());
            this.visitReturningColumns(statement.getReturningColumns());
        }
    }
    
    @Override
    protected void renderMergeUpdateClause(final List<Assignment> assignments, final Predicate wherePredicate) {
        this.appendSql(" then update");
        this.renderSetClause(assignments);
        this.visitWhereClause(wherePredicate);
    }
    
    @Override
    protected void renderDmlTargetTableExpression(final NamedTableReference tableReference) {
        super.renderDmlTargetTableExpression(tableReference);
        if (this.getClauseStack().getCurrent() != Clause.INSERT) {
            this.renderTableReferenceIdentificationVariable(tableReference);
        }
    }
    
    @Override
    protected void visitConflictClause(final ConflictClause conflictClause) {
        if (conflictClause != null && conflictClause.isDoUpdate() && conflictClause.getConstraintName() != null) {
            throw new IllegalQueryOperationException("Insert conflict 'do update' clause with constraint name is not supported");
        }
    }
    
    @Override
    protected boolean needsRecursiveKeywordInWithClause() {
        return false;
    }
    
    @Override
    protected boolean supportsWithClauseInSubquery() {
        return false;
    }
    
    @Override
    protected boolean supportsRecursiveSearchClause() {
        return true;
    }
    
    @Override
    protected boolean supportsRecursiveCycleClause() {
        return true;
    }
    
    @Override
    public void visitSqlSelection(final SqlSelection sqlSelection) {
        if (this.getCurrentCteStatement() != null && this.getCurrentCteStatement().getMaterialization() == CteMaterialization.MATERIALIZED) {
            this.appendSql("/*+ materialize */ ");
        }
        super.visitSqlSelection(sqlSelection);
    }
    
    @Override
    protected LockStrategy determineLockingStrategy(final QuerySpec querySpec, final ForUpdateClause forUpdateClause, final Boolean followOnLocking) {
        LockStrategy strategy = super.determineLockingStrategy(querySpec, forUpdateClause, followOnLocking);
        final boolean followOnLockingDisabled = Boolean.FALSE.equals(followOnLocking);
        if (strategy != LockStrategy.FOLLOW_ON && this.isPartOfQueryGroup()) {
            if (followOnLockingDisabled) {
                throw new IllegalQueryOperationException("Locking with set operators is not supported");
            }
            strategy = LockStrategy.FOLLOW_ON;
        }
        if (strategy != LockStrategy.FOLLOW_ON && this.hasSetOperations(querySpec)) {
            if (followOnLockingDisabled) {
                throw new IllegalQueryOperationException("Locking with set operators is not supported");
            }
            strategy = LockStrategy.FOLLOW_ON;
        }
        if (strategy != LockStrategy.FOLLOW_ON && this.needsLockingWrapper(querySpec) && !this.canApplyLockingWrapper(querySpec)) {
            if (followOnLockingDisabled) {
                throw new IllegalQueryOperationException("Locking with OFFSET/FETCH is not supported");
            }
            strategy = LockStrategy.FOLLOW_ON;
        }
        return strategy;
    }
    
    private boolean hasSetOperations(final QuerySpec querySpec) {
        return querySpec.getFromClause().queryTableGroups(group -> (group instanceof UnionTableGroup) ? group : null) != null;
    }
    
    private boolean isPartOfQueryGroup() {
        return this.getQueryPartStack().findCurrentFirst(OracleSqlAstTranslator::partIsQueryGroup) != null;
    }
    
    private static QueryPart partIsQueryGroup(final QueryPart part) {
        return (part instanceof QueryGroup) ? part : null;
    }
    
    @Override
    protected boolean shouldEmulateLateralWithIntersect(final QueryPart queryPart) {
        return !queryPart.hasOffsetOrFetchClause();
    }
    
    @Override
    protected boolean supportsNestedSubqueryCorrelation() {
        return false;
    }
    
    protected boolean shouldEmulateFetchClause(final QueryPart queryPart) {
        if (this.getQueryPartForRowNumbering() == queryPart) {
            return false;
        }
        final boolean hasLimit = (queryPart.isRoot() && this.hasLimit()) || queryPart.getFetchClauseExpression() != null || queryPart.getOffsetClauseExpression() != null;
        return hasLimit && (!this.supportsOffsetFetchClause() || (queryPart instanceof QueryGroup && this.getClauseStack().isEmpty() && this.getStatement() instanceof InsertSelectStatement));
    }
    
    @Override
    protected void visitValuesList(final List<Values> valuesList) {
        if (this.getDialect().getVersion().isSameOrAfter(23) || valuesList.size() < 2) {
            this.visitValuesListStandard(valuesList);
        }
        else {
            this.visitValuesListEmulateSelectUnion(valuesList);
        }
    }
    
    @Override
    public void visitValuesTableReference(final ValuesTableReference tableReference) {
        this.emulateValuesTableReferenceColumnAliasing(tableReference);
    }
    
    @Override
    public void visitQueryPartTableReference(final QueryPartTableReference tableReference) {
        this.emulateQueryPartTableReferenceColumnAliasing(tableReference);
    }
    
    @Override
    public void visitFunctionTableReference(final FunctionTableReference tableReference) {
        this.append("table(");
        tableReference.getFunctionExpression().accept(this);
        this.append(')');
        this.renderTableReferenceIdentificationVariable(tableReference);
    }
    
    @Override
    public void visitQueryGroup(final QueryGroup queryGroup) {
        if (this.shouldEmulateFetchClause(queryGroup)) {
            this.emulateFetchOffsetWithWindowFunctions(queryGroup, true);
        }
        else {
            super.visitQueryGroup(queryGroup);
        }
    }
    
    @Override
    public void visitQuerySpec(final QuerySpec querySpec) {
        final EntityIdentifierMapping identifierMappingForLockingWrapper = this.identifierMappingForLockingWrapper(querySpec);
        Expression offsetExpression;
        Expression fetchExpression;
        FetchClauseType fetchClauseType;
        if (querySpec.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            offsetExpression = this.getOffsetParameter();
            fetchExpression = this.getLimitParameter();
            fetchClauseType = FetchClauseType.ROWS_ONLY;
        }
        else {
            offsetExpression = querySpec.getOffsetClauseExpression();
            fetchExpression = querySpec.getFetchClauseExpression();
            fetchClauseType = querySpec.getFetchClauseType();
        }
        if (this.shouldEmulateFetchClause(querySpec)) {
            if (identifierMappingForLockingWrapper == null) {
                this.emulateFetchOffsetWithWindowFunctions(querySpec, offsetExpression, fetchExpression, fetchClauseType, true);
            }
            else {
                super.visitQuerySpec(this.createLockingWrapper(querySpec, offsetExpression, fetchExpression, fetchClauseType, identifierMappingForLockingWrapper));
                this.visitForUpdateClause(querySpec);
            }
        }
        else if (identifierMappingForLockingWrapper == null) {
            super.visitQuerySpec(querySpec);
        }
        else {
            super.visitQuerySpec(this.createLockingWrapper(querySpec, offsetExpression, fetchExpression, fetchClauseType, identifierMappingForLockingWrapper));
            this.visitForUpdateClause(querySpec);
        }
    }
    
    private QuerySpec createLockingWrapper(final QuerySpec querySpec, final Expression offsetExpression, final Expression fetchExpression, final FetchClauseType fetchClauseType, final EntityIdentifierMapping identifierMappingForLockingWrapper) {
        final TableGroup rootTableGroup = querySpec.getFromClause().getRoots().get(0);
        final List<ColumnReference> idColumnReferences = new ArrayList<ColumnReference>(identifierMappingForLockingWrapper.getJdbcTypeCount());
        identifierMappingForLockingWrapper.forEachSelectable(0, (selectionIndex, selectableMapping) -> idColumnReferences.add(new ColumnReference(rootTableGroup.getPrimaryTableReference(), selectableMapping)));
        Expression idExpression;
        if (identifierMappingForLockingWrapper instanceof EmbeddableValuedModelPart) {
            idExpression = new SqlTuple(idColumnReferences, identifierMappingForLockingWrapper);
        }
        else {
            idExpression = idColumnReferences.get(0);
        }
        final QuerySpec subquery = new QuerySpec(false, 1);
        for (final ColumnReference idColumnReference : idColumnReferences) {
            subquery.getSelectClause().addSqlSelection(new SqlSelectionImpl(idColumnReference));
        }
        subquery.getFromClause().addRoot(rootTableGroup);
        subquery.applyPredicate(querySpec.getWhereClauseRestrictions());
        if (querySpec.hasSortSpecifications()) {
            for (final SortSpecification sortSpecification : querySpec.getSortSpecifications()) {
                subquery.addSortSpecification(sortSpecification);
            }
        }
        subquery.setOffsetClauseExpression(offsetExpression);
        subquery.setFetchClauseExpression(fetchExpression, fetchClauseType);
        final QuerySpec lockingWrapper = new QuerySpec(false, 1);
        lockingWrapper.getFromClause().addRoot(rootTableGroup);
        for (final SqlSelection sqlSelection : querySpec.getSelectClause().getSqlSelections()) {
            lockingWrapper.getSelectClause().addSqlSelection(sqlSelection);
        }
        lockingWrapper.applyPredicate(new InSubQueryPredicate(idExpression, subquery, false));
        return lockingWrapper;
    }
    
    private EntityIdentifierMapping identifierMappingForLockingWrapper(final QuerySpec querySpec) {
        if (this.canApplyLockingWrapper(querySpec) && this.needsLocking(querySpec) && this.needsLockingWrapper(querySpec) && querySpec.getGroupByClauseExpressions().isEmpty() && querySpec.getHavingClauseRestrictions() == null && !querySpec.getSelectClause().isDistinct() && !this.hasAggregateFunctions(querySpec)) {
            return ((EntityMappingType)querySpec.getFromClause().getRoots().get(0).getModelPart()).getIdentifierMapping();
        }
        return null;
    }
    
    private boolean canApplyLockingWrapper(final QuerySpec querySpec) {
        final FromClause fromClause;
        return querySpec.isRoot() && (fromClause = querySpec.getFromClause()).getRoots().size() == 1 && !fromClause.hasJoins() && fromClause.getRoots().get(0).getModelPart() instanceof EntityMappingType;
    }
    
    private boolean needsLockingWrapper(final QuerySpec querySpec) {
        return querySpec.getFetchClauseType() != FetchClauseType.ROWS_ONLY || this.hasOffset(querySpec) || this.hasLimit(querySpec);
    }
    
    @Override
    protected boolean supportsSimpleQueryGrouping() {
        return this.supportsOffsetFetchClause();
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        if (!this.isRowNumberingCurrentQueryPart()) {
            if (this.supportsOffsetFetchClause()) {
                if (this.getQueryPartStack().depth() > 1 && queryPart.hasSortSpecifications() && this.getQueryPartStack().peek(1) instanceof QueryGroup && ((queryPart.isRoot() && !this.hasLimit()) || !queryPart.hasOffsetOrFetchClause())) {
                    this.appendSql(" offset 0 rows");
                }
                else {
                    this.renderOffsetFetchClause(queryPart, true);
                }
            }
            else {
                this.assertRowsOnlyFetchClauseType(queryPart);
            }
        }
    }
    
    @Override
    protected void renderRowNumber(final SelectClause selectClause, final QueryPart queryPart) {
        if (!queryPart.hasSortSpecifications()) {
            this.appendSql("rownum");
        }
        else {
            super.renderRowNumber(selectClause, queryPart);
        }
    }
    
    @Override
    public void visitOver(final Over<?> over) {
        final Expression expression = over.getExpression();
        if (expression instanceof FunctionExpression && "row_number".equals(((FunctionExpression)expression).getFunctionName()) && over.getPartitions().isEmpty() && over.getOrderList().isEmpty() && over.getStartKind() == FrameKind.UNBOUNDED_PRECEDING && over.getEndKind() == FrameKind.CURRENT_ROW && over.getExclusion() == FrameExclusion.NO_OTHERS) {
            this.append("row_number() over(order by 1)");
            return;
        }
        super.visitOver(over);
    }
    
    @Override
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        final JdbcMappingContainer lhsExpressionType = lhs.getExpressionType();
        if (lhsExpressionType == null || lhsExpressionType.getJdbcTypeCount() != 1) {
            this.renderComparisonEmulateDecode(lhs, operator, rhs);
            return;
        }
        final JdbcType jdbcType = lhsExpressionType.getSingleJdbcMapping().getJdbcType();
        switch (jdbcType.getDdlTypeCode()) {
            case 2009: {
                switch (operator) {
                    case EQUAL:
                    case NOT_DISTINCT_FROM: {
                        this.appendSql("0=");
                        break;
                    }
                    case NOT_EQUAL:
                    case DISTINCT_FROM: {
                        this.appendSql("1=");
                        break;
                    }
                    default: {
                        this.renderComparisonEmulateDecode(lhs, operator, rhs);
                        return;
                    }
                }
                this.appendSql("existsnode(xmldiff(");
                lhs.accept(this);
                this.appendSql(',');
                rhs.accept(this);
                this.appendSql("),'/*[local-name()=''xdiff'']/*')");
                break;
            }
            case 2004:
            case 2005:
            case 2011: {
                switch (operator) {
                    case EQUAL: {
                        this.appendSql("0=");
                        break;
                    }
                    case NOT_EQUAL: {
                        this.appendSql("-1=");
                        break;
                    }
                    default: {
                        this.renderComparisonEmulateDecode(lhs, operator, rhs);
                        return;
                    }
                }
                this.appendSql("dbms_lob.compare(");
                lhs.accept(this);
                this.appendSql(',');
                rhs.accept(this);
                this.appendSql(')');
                break;
            }
            case 2003: {
                final String arrayTypeName = ((OracleArrayJdbcType)jdbcType).getSqlTypeName();
                switch (operator) {
                    case NOT_DISTINCT_FROM:
                    case DISTINCT_FROM: {
                        this.appendSql(arrayTypeName);
                        this.appendSql("_distinct(");
                        this.visitSqlSelectExpression(lhs);
                        this.appendSql(',');
                        this.visitSqlSelectExpression(rhs);
                        this.appendSql(")");
                        break;
                    }
                    default: {
                        this.appendSql(arrayTypeName);
                        this.appendSql("_cmp(");
                        this.visitSqlSelectExpression(lhs);
                        this.appendSql(',');
                        this.visitSqlSelectExpression(rhs);
                        this.appendSql(")");
                        break;
                    }
                }
                switch (operator) {
                    case DISTINCT_FROM: {
                        this.appendSql("=1");
                        break;
                    }
                    case NOT_DISTINCT_FROM: {
                        this.appendSql("=0");
                        break;
                    }
                    case EQUAL: {
                        this.appendSql("=0");
                        break;
                    }
                    case NOT_EQUAL: {
                        this.appendSql("<>0");
                        break;
                    }
                    case LESS_THAN: {
                        this.appendSql("=-1");
                        break;
                    }
                    case GREATER_THAN: {
                        this.appendSql("=1");
                        break;
                    }
                    case LESS_THAN_OR_EQUAL: {
                        this.appendSql("<=0");
                        break;
                    }
                    case GREATER_THAN_OR_EQUAL: {
                        this.appendSql(">=0");
                        break;
                    }
                }
                break;
            }
            default: {
                this.renderComparisonEmulateDecode(lhs, operator, rhs);
                break;
            }
        }
    }
    
    @Override
    protected void renderSelectTupleComparison(final List<SqlSelection> lhsExpressions, final SqlTuple tuple, final ComparisonOperator operator) {
        if (this.getDialect().getVersion().isSameOrAfter(23)) {
            super.renderSelectTupleComparison(lhsExpressions, tuple, operator);
        }
        else {
            this.emulateSelectTupleComparison(lhsExpressions, tuple.getExpressions(), operator, true);
        }
    }
    
    @Override
    protected void renderPartitionItem(final Expression expression) {
        if (expression instanceof Literal) {
            this.appendSql("()");
        }
        else if (expression instanceof Summarization) {
            final Summarization summarization = (Summarization)expression;
            this.appendSql(summarization.getKind().sqlText());
            this.appendSql('(');
            this.renderCommaSeparated(summarization.getGroupings());
            this.appendSql(')');
        }
        else {
            expression.accept(this);
        }
    }
    
    @Override
    public void visitBinaryArithmeticExpression(final BinaryArithmeticExpression arithmeticExpression) {
        if (this.isIntegerDivisionEmulationRequired(arithmeticExpression)) {
            this.appendSql("floor");
        }
        super.visitBinaryArithmeticExpression(arithmeticExpression);
    }
    
    @Override
    protected boolean supportsDuplicateSelectItemsInQueryGroup() {
        return false;
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntax() {
        return false;
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntaxInQuantifiedPredicates() {
        return false;
    }
    
    private boolean supportsOffsetFetchClause() {
        return this.getDialect().supportsFetchClause(FetchClauseType.ROWS_ONLY);
    }
    
    @Override
    protected void visitSetAssignment(final Assignment assignment) {
        final List<ColumnReference> columnReferences = assignment.getAssignable().getColumnReferences();
        if (columnReferences.size() == 1) {
            columnReferences.get(0).appendColumnForWrite(this);
            this.appendSql('=');
            final Expression assignedValue = assignment.getAssignedValue();
            final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(assignedValue);
            if (sqlTuple != null) {
                assert sqlTuple.getExpressions().size() == 1;
                ((Expression)sqlTuple.getExpressions().get(0)).accept(this);
            }
            else {
                assignedValue.accept(this);
            }
        }
        else {
            char separator = '(';
            for (final ColumnReference columnReference : columnReferences) {
                this.appendSql(separator);
                columnReference.appendColumnForWrite(this);
                separator = ',';
            }
            this.appendSql(")=");
            assignment.getAssignedValue().accept(this);
        }
    }
    
    @Override
    protected void renderMergeTargetAlias() {
        this.appendSql(" t");
    }
    
    @Override
    protected void renderMergeSourceAlias() {
        this.appendSql(" s");
    }
    
    @Override
    protected void renderMergeSource(final OptionalTableUpdate optionalTableUpdate) {
        final List<ColumnValueBinding> valueBindings = optionalTableUpdate.getValueBindings();
        final List<ColumnValueBinding> keyBindings = optionalTableUpdate.getKeyBindings();
        this.appendSql("(select ");
        for (int i = 0; i < keyBindings.size(); ++i) {
            final ColumnValueBinding keyBinding = keyBindings.get(i);
            if (i > 0) {
                this.appendSql(", ");
            }
            this.renderCasted(keyBinding.getValueExpression());
            this.appendSql(" ");
            this.appendSql(keyBinding.getColumnReference().getColumnExpression());
        }
        for (int i = 0; i < valueBindings.size(); ++i) {
            this.appendSql(", ");
            final ColumnValueBinding valueBinding = valueBindings.get(i);
            this.renderCasted(valueBinding.getValueExpression());
            this.appendSql(" ");
            this.appendSql(valueBinding.getColumnReference().getColumnExpression());
        }
        this.appendSql(this.getFromDualForSelectOnly());
        this.appendSql(")");
        this.renderMergeSourceAlias();
    }
}
