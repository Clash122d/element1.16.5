// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.LikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcOperationQueryInsertImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class MySQLSqlAstTranslator<T extends JdbcOperation> extends AbstractSqlAstTranslator<T>
{
    public MySQLSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
    }
    
    @Deprecated(forRemoval = true)
    public static String getSqlType(final CastTarget castTarget, final Dialect dialect) {
        return getSqlType(castTarget, castTarget.getSqlType(), dialect);
    }
    
    public static String getSqlType(final CastTarget castTarget, final SessionFactoryImplementor factory) {
        final String sqlType = AbstractSqlAstTranslator.getCastTypeName(castTarget, factory.getTypeConfiguration());
        return getSqlType(castTarget, sqlType, factory.getJdbcServices().getDialect());
    }
    
    private static String getSqlType(final CastTarget castTarget, final String sqlType, final Dialect dialect) {
        if (sqlType != null) {
            final int parenthesesIndex = sqlType.indexOf(40);
            final String baseName = (parenthesesIndex == -1) ? sqlType : sqlType.substring(0, parenthesesIndex);
            final String lowerCase = baseName.toLowerCase(Locale.ROOT);
            switch (lowerCase) {
                case "bit": {
                    return "unsigned";
                }
                case "tinyint":
                case "smallint":
                case "integer":
                case "bigint": {
                    return "signed";
                }
                case "float":
                case "real":
                case "double precision": {
                    final int precision = (castTarget.getPrecision() == null) ? dialect.getDefaultDecimalPrecision() : castTarget.getPrecision();
                    final int scale = (castTarget.getScale() == null) ? 2 : castTarget.getScale();
                    return "decimal(" + precision + "," + scale;
                }
                case "char":
                case "varchar":
                case "nchar":
                case "nvarchar": {
                    return (castTarget.getLength() == null) ? "char" : ("char(" + castTarget.getLength());
                }
                case "binary":
                case "varbinary": {
                    return (castTarget.getLength() == null) ? "binary" : ("binary(" + castTarget.getLength());
                }
            }
        }
        return sqlType;
    }
    
    @Override
    public void visitBinaryArithmeticExpression(final BinaryArithmeticExpression arithmeticExpression) {
        if (this.isIntegerDivisionEmulationRequired(arithmeticExpression)) {
            this.appendSql('(');
            this.visitArithmeticOperand(arithmeticExpression.getLeftHandOperand());
            this.appendSql(" div ");
            this.visitArithmeticOperand(arithmeticExpression.getRightHandOperand());
            this.appendSql(')');
        }
        else {
            super.visitBinaryArithmeticExpression(arithmeticExpression);
        }
    }
    
    @Override
    protected void visitInsertSource(final InsertSelectStatement statement) {
        if (statement.getSourceSelectStatement() != null) {
            if (statement.getConflictClause() != null) {
                final List<ColumnReference> targetColumnReferences = statement.getTargetColumns();
                final List<String> columnNames = new ArrayList<String>(targetColumnReferences.size());
                for (final ColumnReference targetColumnReference : targetColumnReferences) {
                    columnNames.add(targetColumnReference.getColumnExpression());
                }
                this.appendSql("select * from ");
                this.emulateQueryPartTableReferenceColumnAliasing(new QueryPartTableReference(new SelectStatement(statement.getSourceSelectStatement()), "excluded", columnNames, false, this.getSessionFactory()));
            }
            else {
                statement.getSourceSelectStatement().accept(this);
            }
        }
        else {
            this.visitValuesList(statement.getValuesList());
            if (statement.getConflictClause() != null && this.getDialect().getMySQLVersion().isSameOrAfter(8, 0, 19)) {
                this.appendSql(" as excluded");
                char separator = '(';
                for (final ColumnReference targetColumn : statement.getTargetColumns()) {
                    this.appendSql(separator);
                    this.appendSql(targetColumn.getColumnExpression());
                    separator = ',';
                }
                this.appendSql(')');
            }
        }
    }
    
    @Override
    public void visitColumnReference(final ColumnReference columnReference) {
        final Statement currentStatement;
        if (this.getDialect().getMySQLVersion().isBefore(8, 0, 19) && "excluded".equals(columnReference.getQualifier()) && (currentStatement = this.getStatementStack().getCurrent()) instanceof InsertSelectStatement && ((InsertSelectStatement)currentStatement).getSourceSelectStatement() == null) {
            this.appendSql("values(");
            columnReference.appendReadExpression(this, null);
            this.append(')');
        }
        else {
            super.visitColumnReference(columnReference);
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
        if (updateStatement.getFromClause().getRoots().isEmpty()) {
            super.renderUpdateClause(updateStatement);
        }
        else {
            this.appendSql("update ");
            this.renderFromClauseSpaces(updateStatement.getFromClause());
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
    protected JdbcOperationQueryInsert translateInsert(final InsertSelectStatement sqlAst) {
        this.visitInsertStatement(sqlAst);
        return new JdbcOperationQueryInsertImpl(this.getSql(), this.getParameterBinders(), this.getAffectedTableNames(), this.getUniqueConstraintNameThatMayFail(sqlAst));
    }
    
    @Override
    protected void visitConflictClause(final ConflictClause conflictClause) {
        this.visitOnDuplicateKeyConflictClause(conflictClause);
    }
    
    @Override
    protected String determineColumnReferenceQualifier(final ColumnReference columnReference) {
        final DmlTargetColumnQualifierSupport qualifierSupport = this.getDialect().getDmlTargetColumnQualifierSupport();
        final MutationStatement currentDmlStatement;
        final String dmlAlias;
        if (this.getClauseStack().getCurrent() != Clause.SET || !((currentDmlStatement = this.getCurrentDmlStatement()) instanceof InsertSelectStatement) || (dmlAlias = currentDmlStatement.getTargetTable().getIdentificationVariable()) == null || !dmlAlias.equals(columnReference.getQualifier())) {
            return columnReference.getQualifier();
        }
        if (qualifierSupport != DmlTargetColumnQualifierSupport.NONE || !this.getQueryPartStack().isEmpty()) {
            return this.getCurrentDmlStatement().getTargetTable().getTableExpression();
        }
        return null;
    }
    
    @Override
    protected void renderExpressionAsClauseItem(final Expression expression) {
        expression.accept(this);
    }
    
    @Override
    protected void visitRecursivePath(final Expression recursivePath, final int sizeEstimate) {
        if (sizeEstimate == -1) {
            super.visitRecursivePath(recursivePath, sizeEstimate);
        }
        else {
            this.appendSql("cast(");
            recursivePath.accept(this);
            this.appendSql(" as char(");
            this.appendSql(sizeEstimate);
            this.appendSql("))");
        }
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
    protected String getForShare(final int timeoutMillis) {
        return " for share";
    }
    
    protected boolean shouldEmulateFetchClause(final QueryPart queryPart) {
        return this.useOffsetFetchClause(queryPart) && this.getQueryPartForRowNumbering() != queryPart && this.getDialect().supportsWindowFunctions() && !this.isRowsOnlyFetchClauseType(queryPart);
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
    public void visitValuesTableReference(final ValuesTableReference tableReference) {
        this.emulateValuesTableReferenceColumnAliasing(tableReference);
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        if (!this.isRowNumberingCurrentQueryPart()) {
            this.renderCombinedLimitClause(queryPart);
        }
    }
    
    @Override
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        this.renderComparisonDistinctOperator(lhs, operator, rhs);
    }
    
    @Override
    protected void renderPartitionItem(final Expression expression) {
        if (expression instanceof Literal) {
            this.appendSql("'0'");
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
    public void visitLikePredicate(final LikePredicate likePredicate) {
        if (this.getDialect().getVersion().isSameOrAfter(8, 0, 24)) {
            super.visitLikePredicate(likePredicate);
            if (!this.getDialect().isNoBackslashEscapesEnabled() && likePredicate.getEscapeCharacter() == null) {
                this.appendSql(" escape ''");
            }
        }
        else {
            if (likePredicate.isCaseSensitive()) {
                likePredicate.getMatchExpression().accept(this);
                if (likePredicate.isNegated()) {
                    this.appendSql(" not");
                }
                this.appendSql(" like ");
                this.renderBackslashEscapedLikePattern(likePredicate.getPattern(), likePredicate.getEscapeCharacter(), this.getDialect().isNoBackslashEscapesEnabled());
            }
            else {
                this.appendSql(this.getDialect().getLowercaseFunction());
                this.appendSql('(');
                likePredicate.getMatchExpression().accept(this);
                this.appendSql(')');
                if (likePredicate.isNegated()) {
                    this.appendSql(" not");
                }
                this.appendSql(" like ");
                this.appendSql(this.getDialect().getLowercaseFunction());
                this.appendSql('(');
                this.renderBackslashEscapedLikePattern(likePredicate.getPattern(), likePredicate.getEscapeCharacter(), this.getDialect().isNoBackslashEscapesEnabled());
                this.appendSql(')');
            }
            if (likePredicate.getEscapeCharacter() != null) {
                this.appendSql(" escape ");
                likePredicate.getEscapeCharacter().accept(this);
            }
        }
    }
    
    public boolean supportsRowValueConstructorSyntaxInSet() {
        return false;
    }
    
    public boolean supportsRowValueConstructorSyntaxInInList() {
        return true;
    }
    
    @Override
    protected boolean supportsRowValueConstructorSyntaxInQuantifiedPredicates() {
        return false;
    }
    
    @Override
    protected boolean supportsIntersect() {
        return false;
    }
    
    @Override
    protected boolean supportsDistinctFromPredicate() {
        return true;
    }
    
    @Override
    protected boolean supportsSimpleQueryGrouping() {
        return true;
    }
    
    @Override
    protected boolean supportsNestedSubqueryCorrelation() {
        return false;
    }
    
    @Override
    protected boolean supportsWithClause() {
        return true;
    }
    
    @Override
    public MySQLDialect getDialect() {
        return (MySQLDialect)DialectDelegateWrapper.extractRealDialect(super.getDialect());
    }
    
    @Override
    public void visitCastTarget(final CastTarget castTarget) {
        final String sqlType = getSqlType(castTarget, this.getSessionFactory());
        if (sqlType != null) {
            this.appendSql(sqlType);
        }
        else {
            super.visitCastTarget(castTarget);
        }
    }
    
    @Override
    protected void renderStringContainsExactlyPredicate(final Expression haystack, final Expression needle) {
        haystack.accept(this);
        this.appendSql(" like concat('%',replace(replace(replace(");
        needle.accept(this);
        this.appendSql(",'~','~~'),'?','~?'),'%','~%'),'%') escape '~'");
    }
}
