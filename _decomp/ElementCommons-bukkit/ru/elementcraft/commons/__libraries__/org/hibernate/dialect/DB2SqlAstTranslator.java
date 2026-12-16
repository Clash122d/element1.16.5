// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSimpleExpression;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class DB2SqlAstTranslator<T extends JdbcOperation> extends AbstractSqlAstTranslator<T>
{
    private boolean inLateral;
    
    public DB2SqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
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
    protected void renderTableReferenceJoins(final TableGroup tableGroup, final int swappedJoinIndex, final boolean forceLeftJoin) {
        if (this.isInRecursiveQueryPart()) {
            final List<TableReferenceJoin> joins = tableGroup.getTableReferenceJoins();
            if (joins == null || joins.isEmpty()) {
                return;
            }
            for (final TableReferenceJoin tableJoin : joins) {
                switch (tableJoin.getJoinType()) {
                    case CROSS:
                    case INNER: {
                        this.appendSql(',');
                        this.renderNamedTableReference(tableJoin.getJoinedTableReference(), LockMode.NONE);
                        if (tableJoin.getPredicate() == null || tableJoin.getPredicate().isEmpty()) {
                            continue;
                        }
                        this.addAdditionalWherePredicate(tableJoin.getPredicate());
                        continue;
                    }
                    default: {
                        throw new UnsupportedOperationException("Can't emulate '" + tableJoin.getJoinType().getText() + "join' in a DB2 recursive query part");
                    }
                }
            }
        }
        else {
            super.renderTableReferenceJoins(tableGroup, swappedJoinIndex, forceLeftJoin);
        }
    }
    
    @Override
    protected void renderTableGroupJoin(final TableGroupJoin tableGroupJoin, final List<TableGroupJoin> tableGroupJoinCollector) {
        if (this.isInRecursiveQueryPart()) {
            switch (tableGroupJoin.getJoinType()) {
                case CROSS:
                case INNER: {
                    this.appendSql(',');
                    this.renderTableGroup(tableGroupJoin.getJoinedGroup(), null, tableGroupJoinCollector);
                    if (tableGroupJoin.getPredicate() != null && !tableGroupJoin.getPredicate().isEmpty()) {
                        this.addAdditionalWherePredicate(tableGroupJoin.getPredicate());
                        break;
                    }
                    break;
                }
                default: {
                    throw new UnsupportedOperationException("Can't emulate '" + tableGroupJoin.getJoinType().getText() + "join' in a DB2 recursive query part");
                }
            }
        }
        else {
            super.renderTableGroupJoin(tableGroupJoin, tableGroupJoinCollector);
        }
    }
    
    @Override
    protected void renderExpressionAsClauseItem(final Expression expression) {
        if (expression instanceof Predicate && this.getDB2Version().isBefore(11)) {
            super.renderExpressionAsClauseItem(expression);
        }
        else {
            expression.accept(this);
        }
    }
    
    @Override
    protected void visitArithmeticOperand(final Expression expression) {
        this.render(expression, SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER);
    }
    
    @Override
    public void visitBooleanExpressionPredicate(final BooleanExpressionPredicate booleanExpressionPredicate) {
        if (this.getDB2Version().isSameOrAfter(11)) {
            final boolean isNegated = booleanExpressionPredicate.isNegated();
            if (isNegated) {
                this.appendSql("not(");
            }
            booleanExpressionPredicate.getExpression().accept(this);
            if (isNegated) {
                this.appendSql(')');
            }
        }
        else {
            super.visitBooleanExpressionPredicate(booleanExpressionPredicate);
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
    protected String getForUpdate() {
        return " for read only with rs use and keep update locks";
    }
    
    @Override
    protected String getForShare(final int timeoutMillis) {
        return " for read only with rs use and keep share locks";
    }
    
    @Override
    protected String getSkipLocked() {
        return " skip locked data";
    }
    
    protected boolean shouldEmulateFetchClause(final QueryPart queryPart) {
        return this.getQueryPartForRowNumbering() != queryPart && ((this.useOffsetFetchClause(queryPart) && !this.isRowsOnlyFetchClauseType(queryPart)) || (this.getDB2Version().isBefore(11, 1) && queryPart.getFetchClauseExpression() != null && !(queryPart.getFetchClauseExpression() instanceof Literal)));
    }
    
    protected boolean supportsOffsetClause() {
        return this.getDB2Version().isSameOrAfter(11, 1);
    }
    
    @Override
    public void visitQueryPartTableReference(final QueryPartTableReference tableReference) {
        final boolean oldLateral = this.inLateral;
        this.inLateral = tableReference.isLateral();
        super.visitQueryPartTableReference(tableReference);
        this.inLateral = oldLateral;
    }
    
    @Override
    public void visitSelectStatement(final SelectStatement statement) {
        if (this.getQueryPartForRowNumbering() == statement.getQueryPart() && this.inLateral) {
            this.appendSql("lateral ");
        }
        super.visitSelectStatement(statement);
    }
    
    @Override
    protected void emulateFetchOffsetWithWindowFunctionsVisitQueryPart(final QueryPart queryPart) {
        if (this.inLateral) {
            this.appendSql("lateral ");
            final boolean oldLateral = this.inLateral;
            this.inLateral = false;
            super.emulateFetchOffsetWithWindowFunctionsVisitQueryPart(queryPart);
            this.inLateral = oldLateral;
        }
        else {
            super.emulateFetchOffsetWithWindowFunctionsVisitQueryPart(queryPart);
        }
    }
    
    @Override
    public void visitQueryGroup(final QueryGroup queryGroup) {
        final boolean emulateFetchClause = this.shouldEmulateFetchClause(queryGroup);
        if (emulateFetchClause || (this.getQueryPartForRowNumbering() != queryGroup && !this.supportsOffsetClause() && this.hasOffset(queryGroup))) {
            this.emulateFetchOffsetWithWindowFunctions(queryGroup, true);
        }
        else {
            super.visitQueryGroup(queryGroup);
        }
    }
    
    @Override
    public void visitQuerySpec(final QuerySpec querySpec) {
        final boolean emulateFetchClause = this.shouldEmulateFetchClause(querySpec);
        if (emulateFetchClause || (this.getQueryPartForRowNumbering() != querySpec && !this.supportsOffsetClause() && this.hasOffset(querySpec))) {
            this.emulateFetchOffsetWithWindowFunctions(querySpec, true);
        }
        else {
            super.visitQuerySpec(querySpec);
        }
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        if (!this.isRowNumberingCurrentQueryPart()) {
            if (this.supportsOffsetClause() || !this.hasOffset(queryPart)) {
                this.renderOffsetFetchClause(queryPart, true);
            }
            else if (queryPart.isRoot() && this.hasLimit()) {
                this.renderFetch(this.getLimitParameter(), null, FetchClauseType.ROWS_ONLY);
            }
            else if (queryPart.getFetchClauseExpression() != null) {
                this.renderFetch(queryPart.getFetchClauseExpression(), null, queryPart.getFetchClauseType());
            }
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
    protected void renderFetchExpression(final Expression fetchExpression) {
        if (this.supportsParameterOffsetFetchExpression()) {
            super.renderFetchExpression(fetchExpression);
        }
        else {
            this.renderExpressionAsLiteral(fetchExpression, this.getJdbcParameterBindings());
        }
    }
    
    @Override
    protected void visitDeleteStatementOnly(final DeleteStatement statement) {
        final boolean closeWrapper = this.renderReturningClause(statement);
        super.visitDeleteStatementOnly(statement);
        if (closeWrapper) {
            this.appendSql(')');
        }
    }
    
    @Override
    protected void visitUpdateStatementOnly(final UpdateStatement statement) {
        final boolean closeWrapper = this.renderReturningClause(statement);
        if (this.supportsFromClauseInUpdate() || !AbstractSqlAstTranslator.hasNonTrivialFromClause(statement.getFromClause())) {
            super.visitUpdateStatementOnly(statement);
        }
        else if (closeWrapper) {
            this.visitUpdateStatementEmulateTupleSet(statement);
        }
        else {
            this.visitUpdateStatementEmulateMerge(statement);
        }
        if (closeWrapper) {
            this.appendSql(')');
        }
    }
    
    protected boolean supportsFromClauseInUpdate() {
        return this.getDB2Version().isSameOrAfter(11);
    }
    
    @Override
    protected void visitInsertStatementOnly(final InsertSelectStatement statement) {
        final boolean closeWrapper = this.renderReturningClause(statement);
        if (statement.getConflictClause() == null || statement.getConflictClause().isDoNothing()) {
            super.visitInsertStatementOnly(statement);
        }
        else {
            this.visitInsertStatementEmulateMerge(statement);
        }
        if (closeWrapper) {
            this.appendSql(')');
        }
    }
    
    @Override
    protected void visitConflictClause(final ConflictClause conflictClause) {
        if (conflictClause != null && conflictClause.isDoUpdate() && conflictClause.getConstraintName() != null) {
            throw new IllegalQueryOperationException("Insert conflict 'do update' clause with constraint name is not supported");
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
    protected void renderFromClauseAfterUpdateSet(final UpdateStatement statement) {
        this.renderFromClauseExcludingDmlTargetReference(statement);
    }
    
    protected boolean renderReturningClause(final MutationStatement statement) {
        final List<ColumnReference> returningColumns = statement.getReturningColumns();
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
        if (statement instanceof DeleteStatement) {
            this.appendSql(" from old table (");
        }
        else {
            this.appendSql(" from ");
            this.appendSql(this.getNewTableChangeModifier());
            this.appendSql(" table (");
        }
        return true;
    }
    
    protected String getNewTableChangeModifier() {
        return "new";
    }
    
    @Override
    public void visitStandardTableInsert(final TableInsertStandard tableInsert) {
        final List<ColumnReference> returningColumns = tableInsert.getReturningColumns();
        if (CollectionHelper.isNotEmpty(returningColumns)) {
            this.appendSql("select ");
            for (int i = 0; i < returningColumns.size(); ++i) {
                if (i > 0) {
                    this.appendSql(", ");
                }
                this.appendSql(returningColumns.get(i).getColumnExpression());
            }
            this.appendSql(" from ");
            this.appendSql(this.getNewTableChangeModifier());
            this.appendSql(" table (");
            super.visitStandardTableInsert(tableInsert);
            this.appendSql(")");
        }
        else {
            super.visitStandardTableInsert(tableInsert);
        }
    }
    
    @Override
    public void visitStandardTableUpdate(final TableUpdateStandard tableUpdate) {
        final List<ColumnReference> returningColumns = tableUpdate.getReturningColumns();
        if (CollectionHelper.isNotEmpty(returningColumns)) {
            this.appendSql("select ");
            for (int i = 0; i < returningColumns.size(); ++i) {
                if (i > 0) {
                    this.appendSql(", ");
                }
                this.appendSql(returningColumns.get(i).getColumnExpression());
            }
            this.appendSql(" from final table (");
            super.visitStandardTableUpdate(tableUpdate);
            this.appendSql(")");
        }
        else {
            super.visitStandardTableUpdate(tableUpdate);
        }
    }
    
    @Override
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        if (this.getDB2Version().isSameOrAfter(11, 1)) {
            this.renderComparisonStandard(lhs, operator, rhs);
        }
        else {
            final JdbcMappingContainer lhsExpressionType = lhs.getExpressionType();
            if (lhsExpressionType != null && lhsExpressionType.getJdbcTypeCount() == 1 && lhsExpressionType.getSingleJdbcMapping().getJdbcType().getDdlTypeCode() == 2009) {
                switch (operator) {
                    case DISTINCT_FROM: {
                        this.appendSql("decode(");
                        this.appendSql("xmlserialize(");
                        lhs.accept(this);
                        this.appendSql(" as varchar(32672))");
                        this.appendSql(',');
                        this.appendSql("xmlserialize(");
                        rhs.accept(this);
                        this.appendSql(" as varchar(32672))");
                        this.appendSql(",0,1)=1");
                        return;
                    }
                    case NOT_DISTINCT_FROM: {
                        this.appendSql("decode(");
                        this.appendSql("xmlserialize(");
                        lhs.accept(this);
                        this.appendSql(" as varchar(32672))");
                        this.appendSql(',');
                        this.appendSql("xmlserialize(");
                        rhs.accept(this);
                        this.appendSql(" as varchar(32672))");
                        this.appendSql(",0,1)=0");
                        return;
                    }
                    case EQUAL:
                    case NOT_EQUAL: {
                        this.appendSql("xmlserialize(");
                        lhs.accept(this);
                        this.appendSql(" as varchar(32672))");
                        this.appendSql(operator.sqlText());
                        this.appendSql("xmlserialize(");
                        rhs.accept(this);
                        this.appendSql(" as varchar(32672))");
                        return;
                    }
                }
            }
            this.renderComparisonEmulateDecode(lhs, operator, rhs, SqlAstNodeRenderingMode.NO_UNTYPED);
        }
    }
    
    @Override
    protected void renderComparisonStandard(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        final JdbcMappingContainer lhsExpressionType = lhs.getExpressionType();
        if (lhsExpressionType != null && lhsExpressionType.getJdbcTypeCount() == 1 && lhsExpressionType.getSingleJdbcMapping().getJdbcType().getDdlTypeCode() == 2009) {
            switch (operator) {
                case DISTINCT_FROM:
                case NOT_DISTINCT_FROM:
                case EQUAL:
                case NOT_EQUAL: {
                    this.appendSql("xmlserialize(");
                    lhs.accept(this);
                    this.appendSql(" as varchar(32672))");
                    this.appendSql(operator.sqlText());
                    this.appendSql("xmlserialize(");
                    rhs.accept(this);
                    this.appendSql(" as varchar(32672))");
                    return;
                }
            }
        }
        super.renderComparisonStandard(lhs, operator, rhs);
    }
    
    @Override
    protected void renderSelectExpression(final Expression expression) {
        this.renderSelectExpressionWithCastedOrInlinedPlainParameters(expression);
    }
    
    @Override
    protected void renderSelectTupleComparison(final List<SqlSelection> lhsExpressions, final SqlTuple tuple, final ComparisonOperator operator) {
        this.emulateSelectTupleComparison(lhsExpressions, tuple.getExpressions(), operator, true);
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
    protected void visitReturningColumns(final List<ColumnReference> returningColumns) {
    }
    
    public DatabaseVersion getDB2Version() {
        return this.getDialect().getVersion();
    }
    
    protected boolean supportsParameterOffsetFetchExpression() {
        return this.getDB2Version().isSameOrAfter(11);
    }
}
