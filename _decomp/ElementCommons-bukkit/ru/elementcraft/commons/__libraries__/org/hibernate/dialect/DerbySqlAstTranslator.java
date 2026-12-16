// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSimpleExpression;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.AbstractUpdateOrDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class DerbySqlAstTranslator<T extends JdbcOperation> extends AbstractSqlAstTranslator<T>
{
    public DerbySqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
    }
    
    @Override
    protected void visitDeleteStatementOnly(final DeleteStatement statement) {
        if (AbstractSqlAstTranslator.hasNonTrivialFromClause(statement.getFromClause())) {
            this.appendSql("delete from ");
            final Stack<Clause> clauseStack = this.getClauseStack();
            try {
                clauseStack.push(Clause.DELETE);
                super.renderDmlTargetTableExpression(statement.getTargetTable());
                this.append(" dml_target_");
            }
            finally {
                clauseStack.pop();
            }
            this.visitWhereClause(this.determineWhereClauseRestrictionWithJoinEmulation(statement, "dml_target_"));
            this.visitReturningColumns(statement.getReturningColumns());
        }
        else {
            super.visitDeleteStatementOnly(statement);
        }
    }
    
    @Override
    protected void visitUpdateStatementOnly(final UpdateStatement statement) {
        if (AbstractSqlAstTranslator.hasNonTrivialFromClause(statement.getFromClause())) {
            this.appendSql("update ");
            final Stack<Clause> clauseStack = this.getClauseStack();
            try {
                clauseStack.push(Clause.UPDATE);
                super.renderDmlTargetTableExpression(statement.getTargetTable());
                this.append(" dml_target_");
            }
            finally {
                clauseStack.pop();
            }
            this.renderSetClause(statement.getAssignments());
            this.visitWhereClause(this.determineWhereClauseRestrictionWithJoinEmulation(statement, "dml_target_"));
            this.visitReturningColumns(statement.getReturningColumns());
        }
        else {
            super.visitUpdateStatementOnly(statement);
        }
    }
    
    @Override
    protected void visitSetAssignment(final Assignment assignment) {
        final Statement currentStatement = this.getStatementStack().getCurrent();
        final UpdateStatement statement;
        if (currentStatement instanceof UpdateStatement && AbstractSqlAstTranslator.hasNonTrivialFromClause((statement = (UpdateStatement)currentStatement).getFromClause())) {
            this.visitSetAssignmentEmulateJoin(assignment, statement);
        }
        else {
            super.visitSetAssignment(assignment);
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
    protected boolean supportsWithClause() {
        return false;
    }
    
    @Override
    protected void renderExpressionAsClauseItem(final Expression expression) {
        expression.accept(this);
    }
    
    @Override
    public void visitBooleanExpressionPredicate(final BooleanExpressionPredicate booleanExpressionPredicate) {
        final boolean isNegated = booleanExpressionPredicate.isNegated();
        if (isNegated) {
            this.appendSql("not(");
        }
        booleanExpressionPredicate.getExpression().accept(this);
        if (isNegated) {
            this.appendSql(')');
        }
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
    protected String getForShare(final int timeoutMillis) {
        return " for read only";
    }
    
    @Override
    protected String getForUpdateWithClause() {
        return " with rs";
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        this.assertRowsOnlyFetchClauseType(queryPart);
        if (this.supportsOffsetFetchClause()) {
            this.renderOffsetFetchClause(queryPart, true);
        }
        else if (!this.getClauseStack().isEmpty()) {
            throw new IllegalArgumentException("Can't render offset and fetch clause for subquery");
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
        this.renderComparisonEmulateIntersect(lhs, operator, rhs);
    }
    
    @Override
    protected void renderSelectExpression(final Expression expression) {
        if (this.isInSubquery() && expression instanceof Literal) {
            this.renderCasted(expression);
        }
        else {
            this.renderSelectExpressionWithCastedOrInlinedPlainParameters(expression);
        }
    }
    
    @Override
    protected void renderSelectTupleComparison(final List<SqlSelection> lhsExpressions, final SqlTuple tuple, final ComparisonOperator operator) {
        this.emulateSelectTupleComparison(lhsExpressions, tuple.getExpressions(), operator, true);
    }
    
    @Override
    protected void renderPartitionItem(final Expression expression) {
        if (expression instanceof Literal) {
            this.appendSql("'0'");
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
    public void visitInListPredicate(final InListPredicate inListPredicate) {
        final List<Expression> listExpressions = inListPredicate.getListExpressions();
        if (listExpressions.isEmpty()) {
            this.appendSql("1=" + (inListPredicate.isNegated() ? "1" : "0"));
            return;
        }
        final Expression testExpression = inListPredicate.getTestExpression();
        if (this.isParameter(testExpression)) {
            this.renderCasted(testExpression);
            if (inListPredicate.isNegated()) {
                this.appendSql(" not");
            }
            this.appendSql(" in (");
            this.renderCommaSeparated(listExpressions);
            this.appendSql(')');
        }
        else {
            super.visitInListPredicate(inListPredicate);
        }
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
        return !this.supportsOffsetFetchClause();
    }
    
    @Override
    protected boolean needsMaxRows() {
        return !this.supportsOffsetFetchClause();
    }
    
    private boolean supportsParameterOffsetFetchExpression() {
        return true;
    }
    
    private boolean supportsOffsetFetchClause() {
        return true;
    }
    
    @Override
    protected boolean supportsJoinInMutationStatementSubquery() {
        return false;
    }
    
    @Override
    protected void visitArithmeticOperand(final Expression expression) {
        this.render(expression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
    }
}
