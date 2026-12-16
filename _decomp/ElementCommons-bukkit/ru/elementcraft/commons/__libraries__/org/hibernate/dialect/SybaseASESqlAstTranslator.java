// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.DerivedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSimpleExpression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class SybaseASESqlAstTranslator<T extends JdbcOperation> extends AbstractSqlAstTranslator<T>
{
    private static final String UNION_ALL = " union all ";
    
    public SybaseASESqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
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
    protected void renderDeleteClause(final DeleteStatement statement) {
        this.appendSql("delete ");
        final Stack<Clause> clauseStack = this.getClauseStack();
        try {
            clauseStack.push(Clause.DELETE);
            this.renderDmlTargetTableExpression(statement.getTargetTable());
            if (statement.getFromClause().getRoots().isEmpty()) {
                this.appendSql(" from ");
                this.renderDmlTargetTableExpression(statement.getTargetTable());
                this.renderTableReferenceIdentificationVariable(statement.getTargetTable());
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
    protected boolean supportsJoinsInDelete() {
        return true;
    }
    
    @Override
    protected void renderFromClauseAfterUpdateSet(final UpdateStatement statement) {
        if (statement.getFromClause().getRoots().isEmpty()) {
            this.appendSql(" from ");
            this.renderDmlTargetTableExpression(statement.getTargetTable());
            this.renderTableReferenceIdentificationVariable(statement.getTargetTable());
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
    protected boolean supportsWithClause() {
        return false;
    }
    
    @Override
    protected void visitAnsiCaseSearchedExpression(final CaseSearchedExpression caseSearchedExpression, final Consumer<Expression> resultRenderer) {
        if (this.getParameterRenderingMode() == SqlAstNodeRenderingMode.DEFAULT && this.areAllResultsParameters(caseSearchedExpression)) {
            final List<CaseSearchedExpression.WhenFragment> whenFragments = caseSearchedExpression.getWhenFragments();
            final Expression firstResult = whenFragments.get(0).getResult();
            super.visitAnsiCaseSearchedExpression(caseSearchedExpression, e -> {
                if (e == firstResult) {
                    this.renderCasted(e);
                }
                else {
                    resultRenderer.accept(e);
                }
            });
        }
        else {
            super.visitAnsiCaseSearchedExpression(caseSearchedExpression, resultRenderer);
        }
    }
    
    @Override
    protected void visitAnsiCaseSimpleExpression(final CaseSimpleExpression caseSimpleExpression, final Consumer<Expression> resultRenderer) {
        if (this.getParameterRenderingMode() == SqlAstNodeRenderingMode.DEFAULT && this.areAllResultsParameters(caseSimpleExpression)) {
            final List<CaseSimpleExpression.WhenFragment> whenFragments = caseSimpleExpression.getWhenFragments();
            final Expression firstResult = whenFragments.get(0).getResult();
            super.visitAnsiCaseSimpleExpression(caseSimpleExpression, e -> {
                if (e == firstResult) {
                    this.renderCasted(e);
                }
                else {
                    resultRenderer.accept(e);
                }
            });
        }
        else {
            super.visitAnsiCaseSimpleExpression(caseSimpleExpression, resultRenderer);
        }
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
        Label_0105: {
            switch (lockMode) {
                case PESSIMISTIC_READ:
                case PESSIMISTIC_WRITE:
                case WRITE: {
                    switch (effectiveLockTimeout) {
                        case -2: {
                            this.appendSql(" holdlock readpast");
                            break Label_0105;
                        }
                        default: {
                            this.appendSql(" holdlock");
                            break Label_0105;
                        }
                    }
                    break;
                }
                case UPGRADE_SKIPLOCKED: {
                    this.appendSql(" holdlock readpast");
                    break;
                }
                case UPGRADE_NOWAIT: {
                    this.appendSql(" holdlock");
                    break;
                }
            }
        }
    }
    
    @Override
    protected void renderTableGroupJoin(final TableGroupJoin tableGroupJoin, final List<TableGroupJoin> tableGroupJoinCollector) {
        this.appendSql(' ');
        if (tableGroupJoin.getJoinType() != SqlAstJoinType.CROSS) {
            this.appendSql(tableGroupJoin.getJoinType().getText());
        }
        this.appendSql("join ");
        Predicate predicate;
        if (tableGroupJoin.getPredicate() == null) {
            predicate = new BooleanExpressionPredicate(new QueryLiteral<Object>((Object)true, this.getBooleanType()));
        }
        else {
            predicate = tableGroupJoin.getPredicate();
        }
        if (predicate != null && !predicate.isEmpty()) {
            this.renderTableGroup(tableGroupJoin.getJoinedGroup(), predicate, tableGroupJoinCollector);
        }
        else {
            this.renderTableGroup(tableGroupJoin.getJoinedGroup(), null, tableGroupJoinCollector);
        }
    }
    
    @Override
    protected LockStrategy determineLockingStrategy(final QuerySpec querySpec, final ForUpdateClause forUpdateClause, final Boolean followOnLocking) {
        return LockStrategy.CLAUSE;
    }
    
    @Override
    protected void renderForUpdateClause(final QuerySpec querySpec, final ForUpdateClause forUpdateClause) {
    }
    
    @Override
    protected void visitSqlSelections(final SelectClause selectClause) {
        this.renderTopClause(this.getQueryPartStack().getCurrent(), true, false);
        super.visitSqlSelections(selectClause);
    }
    
    @Override
    protected void renderFetchPlusOffsetExpression(final Expression fetchClauseExpression, final Expression offsetClauseExpression, final int offset) {
        this.renderFetchPlusOffsetExpressionAsLiteral(fetchClauseExpression, offsetClauseExpression, offset);
    }
    
    @Override
    public void visitQueryGroup(final QueryGroup queryGroup) {
        if (queryGroup.hasSortSpecifications() || queryGroup.hasOffsetOrFetchClause()) {
            this.appendSql("select ");
            this.renderTopClause(queryGroup.getOffsetClauseExpression(), queryGroup.getFetchClauseExpression(), queryGroup.getFetchClauseType(), true, false);
            this.appendSql("* from (");
            this.renderQueryGroup(queryGroup, false);
            this.appendSql(") grp_(c0");
            for (int itemCount = queryGroup.getFirstQuerySpec().getSelectClause().getSqlSelections().size(), i = 1; i < itemCount; ++i) {
                this.appendSql(",c");
                this.appendSql(i);
            }
            this.appendSql(')');
            this.visitOrderBy(queryGroup.getSortSpecifications());
        }
        else {
            super.visitQueryGroup(queryGroup);
        }
    }
    
    @Override
    protected void visitValuesList(final List<Values> valuesList) {
        this.visitValuesListEmulateSelectUnion(valuesList);
    }
    
    @Override
    public void visitValuesTableReference(final ValuesTableReference tableReference) {
        this.append('(');
        this.visitValuesListEmulateSelectUnion(tableReference.getValuesList());
        this.append(')');
        this.renderDerivedTableReference(tableReference);
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        this.assertRowsOnlyFetchClauseType(queryPart);
        if (!queryPart.isRoot() && queryPart.hasOffsetOrFetchClause() && queryPart.getFetchClauseExpression() != null && queryPart.getOffsetClauseExpression() != null) {
            throw new IllegalArgumentException("Can't emulate offset fetch clause in subquery");
        }
    }
    
    @Override
    protected void renderFetchExpression(final Expression fetchExpression) {
        if (this.supportsParameterOffsetFetchExpression()) {
            super.renderFetchExpression(fetchExpression);
        }
        else {
            this.renderExpressionAsLiteral(fetchExpression, this.getJdbcParameterBindings());
        }
    }
    
    @Override
    protected void renderOffsetExpression(final Expression offsetExpression) {
        if (this.supportsParameterOffsetFetchExpression()) {
            super.renderOffsetExpression(offsetExpression);
        }
        else {
            this.renderExpressionAsLiteral(offsetExpression, this.getJdbcParameterBindings());
        }
    }
    
    @Override
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        if (this.getDialect().isAnsiNullOn()) {
            if (this.supportsDistinctFromPredicate()) {
                this.renderComparisonEmulateIntersect(lhs, operator, rhs);
            }
            else {
                this.renderComparisonEmulateCase(lhs, operator, rhs);
            }
        }
        else {
            boolean rhsNotNullPredicate = lhs instanceof Literal || this.isParameter(lhs);
            boolean lhsNotNullPredicate = rhs instanceof Literal || this.isParameter(rhs);
            if (rhsNotNullPredicate || lhsNotNullPredicate) {
                lhs.accept(this);
                Label_0177: {
                    switch (operator) {
                        case DISTINCT_FROM: {
                            this.appendSql("<>");
                            break Label_0177;
                        }
                        case NOT_DISTINCT_FROM: {
                            this.appendSql('=');
                            break Label_0177;
                        }
                        case LESS_THAN:
                        case GREATER_THAN:
                        case LESS_THAN_OR_EQUAL:
                        case GREATER_THAN_OR_EQUAL: {
                            lhsNotNullPredicate = false;
                            rhsNotNullPredicate = false;
                            break;
                        }
                    }
                    this.appendSql(operator.sqlText());
                }
                rhs.accept(this);
                if (lhsNotNullPredicate) {
                    this.appendSql(" and ");
                    lhs.accept(this);
                    this.appendSql(" is not null");
                }
                if (rhsNotNullPredicate) {
                    this.appendSql(" and ");
                    rhs.accept(this);
                    this.appendSql(" is not null");
                }
            }
            else if (this.supportsDistinctFromPredicate()) {
                this.renderComparisonEmulateIntersect(lhs, operator, rhs);
            }
            else {
                this.renderComparisonEmulateCase(lhs, operator, rhs);
            }
        }
    }
    
    @Override
    protected boolean supportsIntersect() {
        return false;
    }
    
    @Override
    protected void renderSelectTupleComparison(final List<SqlSelection> lhsExpressions, final SqlTuple tuple, final ComparisonOperator operator) {
        this.emulateSelectTupleComparison(lhsExpressions, tuple.getExpressions(), operator, true);
    }
    
    @Override
    protected void renderPartitionItem(final Expression expression) {
        if (expression instanceof Literal) {
            this.appendSql("dummy_.x");
        }
        else {
            if (expression instanceof Summarization) {
                throw new UnsupportedOperationException("Summarization is not supported by DBMS");
            }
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
    protected String determineColumnReferenceQualifier(final ColumnReference columnReference) {
        final DmlTargetColumnQualifierSupport qualifierSupport = this.getDialect().getDmlTargetColumnQualifierSupport();
        final MutationStatement currentDmlStatement;
        final String dmlAlias;
        if (qualifierSupport == DmlTargetColumnQualifierSupport.TABLE_ALIAS || (currentDmlStatement = this.getCurrentDmlStatement()) == null || (dmlAlias = currentDmlStatement.getTargetTable().getIdentificationVariable()) == null || !dmlAlias.equals(columnReference.getQualifier())) {
            return columnReference.getQualifier();
        }
        final QuerySpec currentQuerySpec = this.getQueryPartStack().getCurrent();
        final List<TableGroup> roots;
        if (currentQuerySpec != null && !currentQuerySpec.isRoot() && (roots = currentQuerySpec.getFromClause().getRoots()).size() == 1 && roots.get(0).getPrimaryTableReference() instanceof UnionTableReference) {
            return columnReference.getQualifier();
        }
        if (columnReference.isColumnExpressionFormula()) {
            return null;
        }
        return this.getCurrentDmlStatement().getTargetTable().getTableExpression();
    }
    
    @Override
    protected boolean needsRowsToSkip() {
        return true;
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
    
    private boolean supportsParameterOffsetFetchExpression() {
        return false;
    }
}
