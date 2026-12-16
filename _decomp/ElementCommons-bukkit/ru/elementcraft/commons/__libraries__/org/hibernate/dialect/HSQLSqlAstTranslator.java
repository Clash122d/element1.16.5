// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSimpleExpression;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InArrayPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class HSQLSqlAstTranslator<T extends JdbcOperation> extends AbstractSqlAstTranslator<T>
{
    public HSQLSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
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
            this.visitUpdateStatementEmulateMerge(statement);
        }
        else {
            super.visitUpdateStatementOnly(statement);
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
    protected void visitConflictClause(final ConflictClause conflictClause) {
        if (conflictClause != null && conflictClause.isDoUpdate() && conflictClause.getConstraintName() != null) {
            throw new IllegalQueryOperationException("Insert conflict 'do update' clause with constraint name is not supported");
        }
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
    public void visitInArrayPredicate(final InArrayPredicate inArrayPredicate) {
        inArrayPredicate.getTestExpression().accept(this);
        this.appendSql(" in (unnest(");
        inArrayPredicate.getArrayParameter().accept(this);
        this.appendSql("))");
    }
    
    @Override
    protected boolean supportsArrayConstructor() {
        return true;
    }
    
    @Override
    protected boolean supportsWithClauseInSubquery() {
        return false;
    }
    
    @Override
    protected boolean supportsRecursiveClauseArrayAndRowEmulation() {
        return false;
    }
    
    @Override
    protected void visitRecursivePath(final Expression recursivePath, final int sizeEstimate) {
        if (sizeEstimate == -1) {
            super.visitRecursivePath(recursivePath, sizeEstimate);
        }
        else {
            this.appendSql("cast(");
            recursivePath.accept(this);
            this.appendSql(" as varchar(");
            this.appendSql(sizeEstimate);
            this.appendSql("))");
        }
    }
    
    @Override
    protected void visitAnsiCaseSearchedExpression(final CaseSearchedExpression expression, final Consumer<Expression> resultRenderer) {
        if (this.areAllResultsPlainParametersOrStringLiterals(expression)) {
            final List<CaseSearchedExpression.WhenFragment> whenFragments = expression.getWhenFragments();
            final Expression firstResult = whenFragments.get(0).getResult();
            super.visitAnsiCaseSearchedExpression(expression, e -> {
                if (e == firstResult) {
                    this.renderCasted(e);
                }
                else {
                    resultRenderer.accept(e);
                }
            });
        }
        else {
            super.visitAnsiCaseSearchedExpression(expression, resultRenderer);
        }
    }
    
    @Override
    protected void visitAnsiCaseSimpleExpression(final CaseSimpleExpression expression, final Consumer<Expression> resultRenderer) {
        if (this.areAllResultsPlainParametersOrStringLiterals(expression)) {
            final List<CaseSimpleExpression.WhenFragment> whenFragments = expression.getWhenFragments();
            final Expression firstResult = whenFragments.get(0).getResult();
            super.visitAnsiCaseSimpleExpression(expression, e -> {
                if (e == firstResult) {
                    this.renderCasted(e);
                }
                else {
                    resultRenderer.accept(e);
                }
            });
        }
        else {
            super.visitAnsiCaseSimpleExpression(expression, resultRenderer);
        }
    }
    
    protected boolean areAllResultsPlainParametersOrStringLiterals(final CaseSearchedExpression caseSearchedExpression) {
        final List<CaseSearchedExpression.WhenFragment> whenFragments = caseSearchedExpression.getWhenFragments();
        final Expression firstResult = whenFragments.get(0).getResult();
        if ((this.isParameter(firstResult) && this.getParameterRenderingMode() == SqlAstNodeRenderingMode.DEFAULT) || this.isStringLiteral(firstResult)) {
            for (int i = 1; i < whenFragments.size(); ++i) {
                final Expression result = whenFragments.get(i).getResult();
                if (this.isParameter(result)) {
                    if (this.getParameterRenderingMode() != SqlAstNodeRenderingMode.DEFAULT) {
                        return false;
                    }
                }
                else if (!this.isStringLiteral(result)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    protected boolean areAllResultsPlainParametersOrStringLiterals(final CaseSimpleExpression caseSimpleExpression) {
        final List<CaseSimpleExpression.WhenFragment> whenFragments = caseSimpleExpression.getWhenFragments();
        final Expression firstResult = whenFragments.get(0).getResult();
        if ((this.isParameter(firstResult) && this.getParameterRenderingMode() == SqlAstNodeRenderingMode.DEFAULT) || this.isStringLiteral(firstResult)) {
            for (int i = 1; i < whenFragments.size(); ++i) {
                final Expression result = whenFragments.get(i).getResult();
                if (this.isParameter(result)) {
                    if (this.getParameterRenderingMode() != SqlAstNodeRenderingMode.DEFAULT) {
                        return false;
                    }
                }
                else if (!this.isStringLiteral(result)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    private boolean isStringLiteral(final Expression expression) {
        return expression instanceof Literal && ((Literal)expression).getJdbcMapping().getJdbcType().isStringLike();
    }
    
    @Override
    public boolean supportsFilterClause() {
        return true;
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        if (this.supportsOffsetFetchClause()) {
            this.assertRowsOnlyFetchClauseType(queryPart);
            this.renderOffsetFetchClause(queryPart, true);
        }
        else {
            this.renderLimitOffsetClause(queryPart);
        }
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
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        final JdbcMappingContainer lhsExpressionType = lhs.getExpressionType();
        if (lhsExpressionType == null || lhsExpressionType.getJdbcTypeCount() != 1) {
            this.renderComparisonStandard(lhs, operator, rhs);
            return;
        }
        switch (operator) {
            case DISTINCT_FROM:
            case NOT_DISTINCT_FROM: {
                if (lhsExpressionType.getSingleJdbcMapping().getJdbcType() instanceof ArrayJdbcType) {
                    lhs.accept(this);
                    this.appendSql((operator == ComparisonOperator.DISTINCT_FROM) ? "<>" : "=");
                    rhs.accept(this);
                    break;
                }
                this.renderComparisonEmulateIntersect(lhs, operator, rhs);
                break;
            }
            default: {
                this.renderComparisonStandard(lhs, operator, rhs);
                break;
            }
        }
    }
    
    @Override
    protected void renderPartitionItem(final Expression expression) {
        if (expression instanceof Literal) {
            this.appendSql("'0' || '0'");
        }
        else {
            if (expression instanceof Summarization) {
                throw new UnsupportedOperationException("Summarization is not supported by DBMS");
            }
            expression.accept(this);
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
    
    private boolean supportsOffsetFetchClause() {
        return true;
    }
    
    @Override
    protected void visitArithmeticOperand(final Expression expression) {
        this.render(expression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
    }
}
