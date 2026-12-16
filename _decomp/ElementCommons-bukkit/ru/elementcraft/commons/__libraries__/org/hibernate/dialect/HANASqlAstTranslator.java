// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class HANASqlAstTranslator<T extends JdbcOperation> extends AbstractSqlAstTranslator<T>
{
    private boolean inLateral;
    
    public HANASqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
    }
    
    @Override
    public void visitBinaryArithmeticExpression(final BinaryArithmeticExpression arithmeticExpression) {
        if (this.isIntegerDivisionEmulationRequired(arithmeticExpression)) {
            this.appendSql("cast(");
            this.visitArithmeticOperand(arithmeticExpression.getLeftHandOperand());
            this.appendSql(arithmeticExpression.getOperator().getOperatorSqlTextString());
            this.visitArithmeticOperand(arithmeticExpression.getRightHandOperand());
            this.appendSql(" as int)");
        }
        else {
            super.visitBinaryArithmeticExpression(arithmeticExpression);
        }
    }
    
    @Override
    protected void visitArithmeticOperand(final Expression expression) {
        this.render(expression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
    }
    
    private boolean isHanaCloud() {
        return ((AbstractHANADialect)this.getDialect()).isCloud();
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
        if (this.isHanaCloud() && AbstractSqlAstTranslator.hasNonTrivialFromClause(statement.getFromClause())) {
            this.visitUpdateStatementEmulateMerge(statement);
        }
        else {
            super.visitUpdateStatementOnly(statement);
        }
    }
    
    @Override
    protected void renderUpdateClause(final UpdateStatement updateStatement) {
        if (this.isHanaCloud()) {
            super.renderUpdateClause(updateStatement);
        }
        else {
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
    }
    
    @Override
    protected void renderFromClauseAfterUpdateSet(final UpdateStatement statement) {
        if (!this.isHanaCloud()) {
            if (statement.getFromClause().getRoots().isEmpty()) {
                this.appendSql(" from ");
                this.renderDmlTargetTableExpression(statement.getTargetTable());
            }
            else {
                this.visitFromClause(statement.getFromClause());
            }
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
    
    protected boolean shouldEmulateFetchClause(final QueryPart queryPart) {
        return this.useOffsetFetchClause(queryPart) && this.getQueryPartForRowNumbering() != queryPart && !this.isRowsOnlyFetchClauseType(queryPart);
    }
    
    @Override
    protected boolean supportsWithClauseInSubquery() {
        return false;
    }
    
    @Override
    protected boolean isCorrelated(final CteStatement cteStatement) {
        return false;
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
        if (this.shouldEmulateFetchClause(querySpec)) {
            this.emulateFetchOffsetWithWindowFunctions(querySpec, true);
        }
        else {
            super.visitQuerySpec(querySpec);
        }
    }
    
    @Override
    public void visitQueryPartTableReference(final QueryPartTableReference tableReference) {
        if (tableReference.isLateral() && !this.inLateral) {
            this.inLateral = true;
            this.emulateQueryPartTableReferenceColumnAliasing(tableReference);
            this.inLateral = false;
        }
        else {
            this.emulateQueryPartTableReferenceColumnAliasing(tableReference);
        }
    }
    
    @Override
    protected SqlAstNodeRenderingMode getParameterRenderingMode() {
        return this.inLateral ? SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS : super.getParameterRenderingMode();
    }
    
    @Override
    public void visitFunctionTableReference(final FunctionTableReference tableReference) {
        tableReference.getFunctionExpression().accept(this);
        this.renderTableReferenceIdentificationVariable(tableReference);
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        if (!this.isRowNumberingCurrentQueryPart()) {
            this.renderLimitOffsetClause(queryPart);
        }
    }
    
    @Override
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        if (operator == ComparisonOperator.DISTINCT_FROM || operator == ComparisonOperator.NOT_DISTINCT_FROM) {
            this.withParameterRenderingMode(SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER, () -> this.renderComparisonEmulateIntersect(lhs, operator, rhs));
        }
        else {
            this.renderComparisonEmulateIntersect(lhs, operator, rhs);
        }
    }
    
    @Override
    protected void renderPartitionItem(final Expression expression) {
        if (expression instanceof Literal) {
            this.appendSql("grouping sets (())");
        }
        else {
            if (expression instanceof Summarization) {
                throw new UnsupportedOperationException("Summarization is not supported by DBMS");
            }
            expression.accept(this);
        }
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntaxInQuantifiedPredicates() {
        return false;
    }
    
    @Override
    protected boolean supportsRowValueConstructorGtLtSyntax() {
        return false;
    }
    
    @Override
    protected void renderInsertIntoNoColumns(final TableInsertStandard tableInsert) {
        throw new MappingException(String.format("The INSERT statement for table [%s] contains no column, and this is not supported by [%s]", tableInsert.getMutatingTable().getTableId(), this.getDialect()));
    }
    
    @Override
    protected void visitValuesList(final List<Values> valuesList) {
        this.visitValuesListEmulateSelectUnion(valuesList);
    }
    
    @Override
    public void visitValuesTableReference(final ValuesTableReference tableReference) {
        this.emulateValuesTableReferenceColumnAliasing(tableReference);
    }
    
    @Override
    protected String getSkipLocked() {
        return " ignore locked";
    }
}
