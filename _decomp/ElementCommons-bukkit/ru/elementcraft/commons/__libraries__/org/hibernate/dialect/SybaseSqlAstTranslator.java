// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.DerivedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class SybaseSqlAstTranslator<T extends JdbcOperation> extends AbstractSqlAstTranslator<T>
{
    private static final String UNION_ALL = " union all ";
    
    public SybaseSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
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
        this.appendSql("delete ");
        final Stack<Clause> clauseStack = this.getClauseStack();
        try {
            clauseStack.push(Clause.DELETE);
            this.renderDmlTargetTableExpression(statement.getTargetTable());
        }
        finally {
            clauseStack.pop();
        }
        this.visitFromClause(statement.getFromClause());
    }
    
    @Override
    protected void renderFromClauseAfterUpdateSet(final UpdateStatement statement) {
        this.visitFromClause(statement.getFromClause());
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
        if (LockMode.READ.lessThan(lockMode)) {
            this.appendSql(" holdlock");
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
        if (!queryPart.isRoot() && queryPart.getOffsetClauseExpression() != null) {
            throw new IllegalArgumentException("Can't emulate offset clause in subquery");
        }
    }
    
    @Override
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        this.renderComparisonEmulateIntersect(lhs, operator, rhs);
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
    protected boolean needsRowsToSkip() {
        return true;
    }
    
    @Override
    protected boolean needsMaxRows() {
        return true;
    }
}
