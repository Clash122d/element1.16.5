// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.LikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.AbstractUpdateOrDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.H2IdentityColumnSupport;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class H2SqlAstTranslator<T extends JdbcOperation> extends SqlAstTranslatorWithMerge<T>
{
    private boolean renderAsArray;
    
    public H2SqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
    }
    
    @Override
    public void visitStandardTableInsert(final TableInsertStandard tableInsert) {
        final boolean closeWrapper = this.renderReturningClause(tableInsert.getReturningColumns());
        super.visitStandardTableInsert(tableInsert);
        if (closeWrapper) {
            this.appendSql(')');
        }
    }
    
    @Override
    public void visitStandardTableUpdate(final TableUpdateStandard tableUpdate) {
        final boolean closeWrapper = this.renderReturningClause(tableUpdate.getReturningColumns());
        super.visitStandardTableUpdate(tableUpdate);
        if (closeWrapper) {
            this.appendSql(')');
        }
    }
    
    protected boolean renderReturningClause(final List<ColumnReference> returningColumns) {
        if (CollectionHelper.isEmpty(returningColumns)) {
            return false;
        }
        this.appendSql("select ");
        for (int i = 0; i < returningColumns.size(); ++i) {
            if (i > 0) {
                this.appendSql(", ");
            }
            this.appendSql(returningColumns.get(i).getColumnExpression());
        }
        this.appendSql(" from final table (");
        return true;
    }
    
    @Override
    protected void visitReturningColumns(final List<ColumnReference> returningColumns) {
    }
    
    @Deprecated(forRemoval = true, since = "6.5")
    public void visitReturningInsertStatement(final TableInsertStandard tableInsert) {
        assert tableInsert.getReturningColumns() != null && !tableInsert.getReturningColumns().isEmpty();
        final H2IdentityColumnSupport identitySupport = (H2IdentityColumnSupport)this.getSessionFactory().getJdbcServices().getDialect().getIdentityColumnSupport();
        identitySupport.render(tableInsert, this::appendSql, columnReference -> columnReference.accept(this), () -> super.visitStandardTableInsert(tableInsert), this.getSessionFactory());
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
    public void visitCteContainer(final CteContainer cteContainer) {
        this.withParameterRenderingMode(SqlAstNodeRenderingMode.INLINE_PARAMETERS, () -> super.visitCteContainer(cteContainer));
    }
    
    @Override
    protected boolean needsCteInlining() {
        return true;
    }
    
    @Override
    protected boolean shouldInlineCte(final TableGroup tableGroup) {
        return tableGroup instanceof CteTableGroup && !this.getCteStatement(tableGroup.getPrimaryTableReference().getTableId()).isRecursive();
    }
    
    @Override
    protected boolean supportsWithClauseInSubquery() {
        return false;
    }
    
    @Override
    protected boolean supportsRowConstructor() {
        return true;
    }
    
    @Override
    protected boolean supportsArrayConstructor() {
        return true;
    }
    
    @Override
    protected String getArrayContainsFunction() {
        return "array_contains";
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
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        if (this.isRowsOnlyFetchClauseType(queryPart)) {
            if (this.supportsOffsetFetchClause()) {
                this.renderOffsetFetchClause(queryPart, true);
            }
            else {
                this.renderLimitOffsetClause(queryPart);
            }
        }
        else {
            if (!this.supportsOffsetFetchClausePercentWithTies()) {
                throw new IllegalArgumentException("Can't emulate fetch clause type: " + queryPart.getFetchClauseType());
            }
            this.renderOffsetFetchClause(queryPart, true);
        }
    }
    
    @Override
    protected void renderSelectTupleComparison(final List<SqlSelection> lhsExpressions, final SqlTuple tuple, final ComparisonOperator operator) {
        this.emulateSelectTupleComparison(lhsExpressions, tuple.getExpressions(), operator, true);
    }
    
    @Override
    protected void visitSqlSelections(final SelectClause selectClause) {
        final boolean renderAsArray = this.renderAsArray;
        this.renderAsArray = false;
        if (renderAsArray) {
            this.append('(');
        }
        super.visitSqlSelections(selectClause);
        if (renderAsArray) {
            this.append(')');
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
    public void visitBinaryArithmeticExpression(final BinaryArithmeticExpression arithmeticExpression) {
        this.appendSql('(');
        this.visitArithmeticOperand(arithmeticExpression.getLeftHandOperand());
        this.appendSql(arithmeticExpression.getOperator().getOperatorSqlTextString());
        this.visitArithmeticOperand(arithmeticExpression.getRightHandOperand());
        this.appendSql(')');
    }
    
    @Override
    protected void visitArithmeticOperand(final Expression expression) {
        this.render(expression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
    }
    
    @Override
    protected boolean renderPrimaryTableReference(final TableGroup tableGroup, final LockMode lockMode) {
        final TableReference tableRef = tableGroup.getPrimaryTableReference();
        if (this.getSqlBuffer().charAt() == '(' && (tableRef instanceof QueryPartTableReference || tableRef.getTableId().startsWith("(select"))) {
            this.appendSql("dual cross join ");
        }
        return super.renderPrimaryTableReference(tableGroup, lockMode);
    }
    
    @Override
    public void visitLikePredicate(final LikePredicate likePredicate) {
        super.visitLikePredicate(likePredicate);
        if (likePredicate.getEscapeCharacter() == null) {
            this.appendSql(" escape ''");
        }
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntax() {
        return true;
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntaxInInList() {
        return true;
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntaxInQuantifiedPredicates() {
        return true;
    }
    
    @Override
    protected boolean supportsRowValueConstructorDistinctFromSyntax() {
        return true;
    }
    
    @Override
    protected boolean supportsNullPrecedence() {
        return true;
    }
    
    private boolean supportsOffsetFetchClause() {
        return true;
    }
    
    private boolean supportsOffsetFetchClausePercentWithTies() {
        return true;
    }
    
    @Override
    protected boolean supportsJoinInMutationStatementSubquery() {
        return false;
    }
    
    @Override
    public boolean supportsFilterClause() {
        return true;
    }
}
