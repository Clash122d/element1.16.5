// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class SQLServerSqlAstTranslator<T extends JdbcOperation> extends SqlAstTranslatorWithMerge<T>
{
    private static final String UNION_ALL = " union all ";
    private Predicate lateralPredicate;
    
    public SQLServerSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
    }
    
    @Override
    protected void visitInsertStatementOnly(final InsertSelectStatement statement) {
        if (statement.getConflictClause() == null || statement.getConflictClause().isDoNothing()) {
            super.visitInsertStatementOnly(statement);
        }
        else {
            this.visitInsertStatementEmulateMerge(statement);
            this.appendSql(';');
        }
    }
    
    @Override
    protected void renderDeleteClause(final DeleteStatement statement) {
        this.appendSql("delete");
        final Stack<Clause> clauseStack = this.getClauseStack();
        try {
            clauseStack.push(Clause.DELETE);
            this.renderTableReferenceIdentificationVariable(statement.getTargetTable());
            if (statement.getFromClause().getRoots().isEmpty()) {
                this.appendSql(" from ");
                this.renderDmlTargetTableExpression(statement.getTargetTable());
            }
            else {
                this.visitFromClause(statement.getFromClause());
            }
        }
        finally {
            clauseStack.pop();
        }
    }
    
    @Override
    protected void renderUpdateClause(final UpdateStatement updateStatement) {
        this.appendSql("update");
        final Stack<Clause> clauseStack = this.getClauseStack();
        try {
            clauseStack.push(Clause.UPDATE);
            this.renderTableReferenceIdentificationVariable(updateStatement.getTargetTable());
        }
        finally {
            clauseStack.pop();
        }
    }
    
    @Override
    protected void renderDmlTargetTableExpression(final NamedTableReference tableReference) {
        super.renderDmlTargetTableExpression(tableReference);
        if (this.getClauseStack().getCurrent() != Clause.INSERT) {
            this.renderTableReferenceIdentificationVariable(tableReference);
        }
    }
    
    @Override
    protected boolean supportsJoinsInDelete() {
        return true;
    }
    
    @Override
    protected void renderFromClauseAfterUpdateSet(final UpdateStatement statement) {
        if (statement.getFromClause().getRoots().isEmpty()) {
            this.appendSql(" from ");
            this.renderDmlTargetTableExpression(statement.getTargetTable());
        }
        else {
            this.visitFromClause(statement.getFromClause());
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
    protected void renderTableGroupJoin(final TableGroupJoin tableGroupJoin, final List<TableGroupJoin> tableGroupJoinCollector) {
        this.appendSql(' ');
        if (tableGroupJoin.getJoinedGroup().isLateral()) {
            if (tableGroupJoin.getJoinType() == SqlAstJoinType.LEFT) {
                this.appendSql("outer apply ");
            }
            else {
                this.appendSql("cross apply ");
            }
        }
        else {
            this.appendSql(tableGroupJoin.getJoinType().getText());
            this.appendSql("join ");
        }
        final Predicate predicate = tableGroupJoin.getPredicate();
        if (predicate != null && !predicate.isEmpty()) {
            if (tableGroupJoin.getJoinedGroup().isLateral()) {
                final Predicate lateralPredicate = this.lateralPredicate;
                this.lateralPredicate = predicate;
                this.renderTableGroup(tableGroupJoin.getJoinedGroup(), null, tableGroupJoinCollector);
                this.lateralPredicate = lateralPredicate;
            }
            else {
                this.renderTableGroup(tableGroupJoin.getJoinedGroup(), predicate, tableGroupJoinCollector);
            }
        }
        else {
            this.renderTableGroup(tableGroupJoin.getJoinedGroup(), null, tableGroupJoinCollector);
        }
    }
    
    @Override
    protected boolean renderPrimaryTableReference(final TableGroup tableGroup, final LockMode lockMode) {
        if (this.shouldInlineCte(tableGroup)) {
            this.inlineCteTableGroup(tableGroup, lockMode);
            return false;
        }
        final TableReference tableReference = tableGroup.getPrimaryTableReference();
        if (tableReference instanceof NamedTableReference) {
            return this.renderNamedTableReference((NamedTableReference)tableReference, lockMode);
        }
        tableReference.accept(this);
        return false;
    }
    
    @Override
    protected boolean renderNamedTableReference(final NamedTableReference tableReference, final LockMode lockMode) {
        final String tableExpression = tableReference.getTableExpression();
        if (tableReference instanceof UnionTableReference && lockMode != LockMode.NONE && tableExpression.charAt(0) == '(') {
            int searchIndex;
            int unionIndex;
            for (searchIndex = 0; (unionIndex = tableExpression.indexOf(" union all ", searchIndex)) != -1; searchIndex = unionIndex + " union all ".length()) {
                this.append(tableExpression, searchIndex, unionIndex);
                this.renderLockHint(lockMode);
                this.appendSql(" union all ");
            }
            this.append(tableExpression, searchIndex, tableExpression.length() - 1);
            this.renderLockHint(lockMode);
            this.appendSql(" )");
            this.registerAffectedTable(tableReference);
            this.renderTableReferenceIdentificationVariable(tableReference);
        }
        else {
            super.renderNamedTableReference(tableReference, lockMode);
            this.renderLockHint(lockMode);
        }
        return true;
    }
    
    private void renderLockHint(final LockMode lockMode) {
        final int effectiveLockTimeout = this.getEffectiveLockTimeout(lockMode);
        Label_0193: {
            switch (lockMode) {
                case PESSIMISTIC_WRITE:
                case WRITE: {
                    switch (effectiveLockTimeout) {
                        case -2: {
                            this.appendSql(" with (updlock,rowlock,readpast)");
                            break Label_0193;
                        }
                        case 0: {
                            this.appendSql(" with (updlock,holdlock,rowlock,nowait)");
                            break Label_0193;
                        }
                        default: {
                            this.appendSql(" with (updlock,holdlock,rowlock)");
                            break Label_0193;
                        }
                    }
                    break;
                }
                case PESSIMISTIC_READ: {
                    switch (effectiveLockTimeout) {
                        case -2: {
                            this.appendSql(" with (updlock,rowlock,readpast)");
                            break Label_0193;
                        }
                        case 0: {
                            this.appendSql(" with (holdlock,rowlock,nowait)");
                            break Label_0193;
                        }
                        default: {
                            this.appendSql(" with (holdlock,rowlock)");
                            break Label_0193;
                        }
                    }
                    break;
                }
                case UPGRADE_SKIPLOCKED: {
                    if (effectiveLockTimeout == 0) {
                        this.appendSql(" with (updlock,rowlock,readpast,nowait)");
                        break;
                    }
                    this.appendSql(" with (updlock,rowlock,readpast)");
                    break;
                }
                case UPGRADE_NOWAIT: {
                    this.appendSql(" with (updlock,holdlock,rowlock,nowait)");
                    break;
                }
            }
        }
    }
    
    @Override
    protected LockStrategy determineLockingStrategy(final QuerySpec querySpec, final ForUpdateClause forUpdateClause, final Boolean followOnLocking) {
        return LockStrategy.CLAUSE;
    }
    
    @Override
    protected void renderForUpdateClause(final QuerySpec querySpec, final ForUpdateClause forUpdateClause) {
    }
    
    protected OffsetFetchClauseMode getOffsetFetchClauseMode(final QueryPart queryPart) {
        boolean hasLimit;
        boolean hasOffset;
        if (queryPart.isRoot() && this.hasLimit()) {
            hasLimit = (this.getLimit().getMaxRows() != null);
            hasOffset = (this.getLimit().getFirstRow() != null);
        }
        else {
            hasLimit = (queryPart.getFetchClauseExpression() != null);
            hasOffset = (queryPart.getOffsetClauseExpression() != null);
        }
        if (queryPart instanceof QueryGroup) {
            if (!hasOffset && !hasLimit) {
                return null;
            }
            if (!this.isRowsOnlyFetchClauseType(queryPart)) {
                return OffsetFetchClauseMode.EMULATED;
            }
            return OffsetFetchClauseMode.STANDARD;
        }
        else {
            if (!hasOffset) {
                return hasLimit ? OffsetFetchClauseMode.TOP_ONLY : null;
            }
            if (!this.isRowsOnlyFetchClauseType(queryPart)) {
                return OffsetFetchClauseMode.EMULATED;
            }
            if (!queryPart.hasSortSpecifications() && ((QuerySpec)queryPart).getSelectClause().isDistinct()) {
                return OffsetFetchClauseMode.EMULATED;
            }
            return OffsetFetchClauseMode.STANDARD;
        }
    }
    
    @Override
    protected boolean supportsSimpleQueryGrouping() {
        return false;
    }
    
    protected boolean shouldEmulateFetchClause(final QueryPart queryPart) {
        return this.getQueryPartForRowNumbering() != queryPart && this.getOffsetFetchClauseMode(queryPart) == OffsetFetchClauseMode.EMULATED;
    }
    
    @Override
    public void visitQueryGroup(final QueryGroup queryGroup) {
        final Predicate lateralPredicate = this.lateralPredicate;
        if (lateralPredicate != null) {
            this.lateralPredicate = null;
            this.addAdditionalWherePredicate(lateralPredicate);
        }
        if (this.shouldEmulateFetchClause(queryGroup)) {
            this.emulateFetchOffsetWithWindowFunctions(queryGroup, !this.isRowsOnlyFetchClauseType(queryGroup));
        }
        else {
            super.visitQueryGroup(queryGroup);
        }
    }
    
    @Override
    public void visitQuerySpec(final QuerySpec querySpec) {
        if (this.shouldEmulateFetchClause(querySpec)) {
            this.emulateFetchOffsetWithWindowFunctions(querySpec, !this.isRowsOnlyFetchClauseType(querySpec));
        }
        else {
            super.visitQuerySpec(querySpec);
        }
    }
    
    @Override
    public void visitSelectClause(final SelectClause selectClause) {
        if (this.lateralPredicate != null) {
            this.addAdditionalWherePredicate(this.lateralPredicate);
            this.lateralPredicate = null;
        }
        super.visitSelectClause(selectClause);
    }
    
    @Override
    protected void visitSqlSelections(final SelectClause selectClause) {
        final QuerySpec querySpec = this.getQueryPartStack().getCurrent();
        final OffsetFetchClauseMode offsetFetchClauseMode = this.getOffsetFetchClauseMode(querySpec);
        if (offsetFetchClauseMode == OffsetFetchClauseMode.TOP_ONLY) {
            this.renderTopClause(querySpec, true, true);
        }
        else if (offsetFetchClauseMode == OffsetFetchClauseMode.EMULATED) {
            this.renderTopClause(querySpec, this.isRowsOnlyFetchClauseType(querySpec), true);
        }
        else if (this.getQueryPartStack().depth() > 1 && querySpec.hasSortSpecifications() && this.getQueryPartStack().peek(1) instanceof QueryGroup) {
            this.appendSql("top 100 percent ");
        }
        super.visitSqlSelections(selectClause);
    }
    
    @Override
    protected void renderOrderBy(final boolean addWhitespace, final List<SortSpecification> sortSpecifications) {
        if (sortSpecifications != null && !sortSpecifications.isEmpty()) {
            super.renderOrderBy(addWhitespace, sortSpecifications);
        }
        else if (this.getClauseStack().getCurrent() == Clause.OVER) {
            if (addWhitespace) {
                this.appendSql(' ');
            }
            this.renderEmptyOrderBy();
        }
    }
    
    protected void renderEmptyOrderBy() {
        this.appendSql("order by (select 0)");
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        if (!this.isRowNumberingCurrentQueryPart()) {
            final OffsetFetchClauseMode offsetFetchClauseMode = this.getOffsetFetchClauseMode(queryPart);
            if (offsetFetchClauseMode == OffsetFetchClauseMode.STANDARD) {
                if (!queryPart.hasSortSpecifications()) {
                    this.appendSql(' ');
                    this.renderEmptyOrderBy();
                }
                Expression offsetExpression;
                Expression fetchExpression;
                FetchClauseType fetchClauseType;
                if (queryPart.isRoot() && this.hasLimit()) {
                    this.prepareLimitOffsetParameters();
                    offsetExpression = this.getOffsetParameter();
                    fetchExpression = this.getLimitParameter();
                    fetchClauseType = FetchClauseType.ROWS_ONLY;
                }
                else {
                    offsetExpression = queryPart.getOffsetClauseExpression();
                    fetchExpression = queryPart.getFetchClauseExpression();
                    fetchClauseType = queryPart.getFetchClauseType();
                }
                if (offsetExpression == null) {
                    this.appendSql(" offset 0 rows");
                }
                else {
                    this.renderOffset(offsetExpression, true);
                }
                if (fetchExpression != null) {
                    this.renderFetch(fetchExpression, null, fetchClauseType);
                }
            }
        }
    }
    
    @Override
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        final JdbcMappingContainer lhsExpressionType = lhs.getExpressionType();
        if (lhsExpressionType != null && lhsExpressionType.getJdbcTypeCount() == 1 && lhsExpressionType.getSingleJdbcMapping().getJdbcType().getDdlTypeCode() == 2009) {
            switch (operator) {
                case EQUAL:
                case NOT_DISTINCT_FROM:
                case NOT_EQUAL:
                case DISTINCT_FROM: {
                    this.appendSql("cast(");
                    lhs.accept(this);
                    this.appendSql(" as nvarchar(max))");
                    this.appendSql(operator.sqlText());
                    this.appendSql("cast(");
                    rhs.accept(this);
                    this.appendSql(" as nvarchar(max))");
                    return;
                }
            }
        }
        this.renderComparisonEmulateIntersect(lhs, operator, rhs);
    }
    
    @Override
    protected void renderSelectTupleComparison(final List<SqlSelection> lhsExpressions, final SqlTuple tuple, final ComparisonOperator operator) {
        this.emulateSelectTupleComparison(lhsExpressions, tuple.getExpressions(), operator, true);
    }
    
    @Override
    protected void renderPartitionItem(final Expression expression) {
        if (expression instanceof Literal) {
            this.appendSql("()");
        }
        else if (expression instanceof Summarization) {
            final Summarization summarization = (Summarization)expression;
            this.renderCommaSeparated(summarization.getGroupings());
            this.appendSql(" with ");
            this.appendSql(summarization.getKind().sqlText());
        }
        else {
            expression.accept(this);
        }
    }
    
    @Override
    public void visitBinaryArithmeticExpression(final BinaryArithmeticExpression arithmeticExpression) {
        this.appendSql('(');
        this.visitArithmeticOperand(arithmeticExpression.getLeftHandOperand());
        this.appendSql(arithmeticExpression.getOperator().getOperatorSqlTextString());
        this.visitArithmeticOperand(arithmeticExpression.getRightHandOperand());
        this.appendSql(')');
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntax() {
        return false;
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntaxInInList() {
        return false;
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntaxInQuantifiedPredicates() {
        return false;
    }
    
    @Override
    protected void renderMergeStatement(final OptionalTableUpdate optionalTableUpdate) {
        super.renderMergeStatement(optionalTableUpdate);
        this.appendSql(";");
    }
    
    @Override
    protected void renderStringContainsExactlyPredicate(final Expression haystack, final Expression needle) {
        this.appendSql("charindex(");
        needle.accept(this);
        this.appendSql(" collate Latin1_General_100_BIN2,");
        haystack.accept(this);
        this.append(")>0");
    }
    
    enum OffsetFetchClauseMode
    {
        STANDARD, 
        TOP_ONLY, 
        EMULATED;
    }
}
