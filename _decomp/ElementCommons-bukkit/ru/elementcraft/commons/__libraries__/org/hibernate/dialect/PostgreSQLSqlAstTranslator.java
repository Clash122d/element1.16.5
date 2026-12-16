// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.LikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteMaterialization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcOperationQueryInsertImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InArrayPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class PostgreSQLSqlAstTranslator<T extends JdbcOperation> extends SqlAstTranslatorWithMerge<T>
{
    public PostgreSQLSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
    }
    
    @Override
    public void visitInArrayPredicate(final InArrayPredicate inArrayPredicate) {
        inArrayPredicate.getTestExpression().accept(this);
        this.appendSql(" = any (");
        inArrayPredicate.getArrayParameter().accept(this);
        this.appendSql(")");
    }
    
    @Override
    protected String getArrayContainsFunction() {
        return super.getArrayContainsFunction();
    }
    
    @Override
    protected void renderInsertIntoNoColumns(final TableInsertStandard tableInsert) {
        this.renderIntoIntoAndTable(tableInsert);
        this.appendSql("default values");
    }
    
    @Override
    protected JdbcOperationQueryInsert translateInsert(final InsertSelectStatement sqlAst) {
        this.visitInsertStatement(sqlAst);
        return new JdbcOperationQueryInsertImpl(this.getSql(), this.getParameterBinders(), this.getAffectedTableNames(), (String)null);
    }
    
    @Override
    protected void renderTableReferenceIdentificationVariable(final TableReference tableReference) {
        final String identificationVariable = tableReference.getIdentificationVariable();
        if (identificationVariable != null) {
            final Clause currentClause = this.getClauseStack().getCurrent();
            if (currentClause == Clause.INSERT) {
                this.appendSql(" as ");
            }
            else {
                this.append(' ');
            }
            this.append(tableReference.getIdentificationVariable());
        }
    }
    
    @Override
    protected void renderDmlTargetTableExpression(final NamedTableReference tableReference) {
        super.renderDmlTargetTableExpression(tableReference);
        final Statement currentStatement = this.getStatementStack().getCurrent();
        if (!(currentStatement instanceof UpdateStatement) || !AbstractSqlAstTranslator.hasNonTrivialFromClause(((UpdateStatement)currentStatement).getFromClause())) {
            this.renderTableReferenceIdentificationVariable(tableReference);
        }
    }
    
    @Override
    protected void renderFromClauseAfterUpdateSet(final UpdateStatement statement) {
        this.renderFromClauseJoiningDmlTargetReference(statement);
    }
    
    @Override
    protected void visitConflictClause(final ConflictClause conflictClause) {
        this.visitStandardConflictClause(conflictClause);
    }
    
    @Override
    protected void renderExpressionAsClauseItem(final Expression expression) {
        expression.accept(this);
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
                    this.appendSql(" as text)");
                    this.appendSql(operator.sqlText());
                    this.appendSql("cast(");
                    rhs.accept(this);
                    this.appendSql(" as text)");
                    return;
                }
            }
        }
        this.renderComparisonStandard(lhs, operator, rhs);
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
    public void visitNullnessPredicate(final NullnessPredicate nullnessPredicate) {
        final Expression expression = nullnessPredicate.getExpression();
        final JdbcMappingContainer expressionType = expression.getExpressionType();
        if (this.isStruct(expressionType)) {
            expression.accept(this);
            if (nullnessPredicate.isNegated()) {
                this.appendSql(" is distinct from null");
            }
            else {
                this.appendSql(" is not distinct from null");
            }
        }
        else {
            super.visitNullnessPredicate(nullnessPredicate);
        }
    }
    
    @Override
    protected void renderMaterializationHint(final CteMaterialization materialization) {
        if (materialization == CteMaterialization.NOT_MATERIALIZED) {
            this.appendSql("not ");
        }
        this.appendSql("materialized ");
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
    public boolean supportsFilterClause() {
        return true;
    }
    
    @Override
    protected String getForUpdate() {
        return " for no key update";
    }
    
    @Override
    protected String getForShare(final int timeoutMillis) {
        return " for share";
    }
    
    protected boolean shouldEmulateFetchClause(final QueryPart queryPart) {
        return this.getQueryPartForRowNumbering() != queryPart && !this.isRowsOnlyFetchClauseType(queryPart) && !this.getDialect().supportsFetchClause(queryPart.getFetchClauseType());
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
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        if (!this.isRowNumberingCurrentQueryPart()) {
            if (this.getDialect().supportsFetchClause(FetchClauseType.ROWS_ONLY)) {
                this.renderOffsetFetchClause(queryPart, true);
            }
            else {
                this.renderLimitOffsetClause(queryPart);
            }
        }
    }
    
    @Override
    protected boolean supportsRecursiveSearchClause() {
        return this.getDialect().getVersion().isSameOrAfter(14);
    }
    
    @Override
    protected boolean supportsRecursiveCycleClause() {
        return this.getDialect().getVersion().isSameOrAfter(14);
    }
    
    @Override
    protected boolean supportsRecursiveCycleUsingClause() {
        return this.getDialect().getVersion().isSameOrAfter(14);
    }
    
    @Override
    protected void renderStandardCycleClause(final CteStatement cte) {
        super.renderStandardCycleClause(cte);
        if (cte.getCycleMarkColumn() != null && cte.getCyclePathColumn() == null && this.supportsRecursiveCycleUsingClause()) {
            this.appendSql(" using ");
            this.appendSql(this.determineCyclePathColumnName(cte));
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
    public void visitLikePredicate(final LikePredicate likePredicate) {
        likePredicate.getMatchExpression().accept(this);
        if (likePredicate.isNegated()) {
            this.appendSql(" not");
        }
        if (likePredicate.isCaseSensitive()) {
            this.appendSql(" like ");
        }
        else {
            this.appendSql(' ');
            this.appendSql(this.getDialect().getCaseInsensitiveLike());
            this.appendSql(' ');
        }
        likePredicate.getPattern().accept(this);
        if (likePredicate.getEscapeCharacter() != null) {
            this.appendSql(" escape ");
            likePredicate.getEscapeCharacter().accept(this);
        }
        else {
            this.appendSql(" escape ''");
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
}
