// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.DerivedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class SpannerSqlAstTranslator<T extends JdbcOperation> extends AbstractSqlAstTranslator<T>
{
    private boolean correlated;
    
    public SpannerSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        super(sessionFactory, statement);
    }
    
    @Override
    protected LockStrategy determineLockingStrategy(final QuerySpec querySpec, final ForUpdateClause forUpdateClause, final Boolean followOnLocking) {
        return LockStrategy.NONE;
    }
    
    @Override
    protected void renderForUpdateClause(final QuerySpec querySpec, final ForUpdateClause forUpdateClause) {
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        this.renderLimitOffsetClause(queryPart);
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
    public void visitSelectClause(final SelectClause selectClause) {
        this.getClauseStack().push(Clause.SELECT);
        try {
            this.appendSql("select ");
            if (this.correlated) {
                this.appendSql("as struct ");
            }
            if (selectClause.isDistinct()) {
                this.appendSql("distinct ");
            }
            this.visitSqlSelections(selectClause);
        }
        finally {
            this.getClauseStack().pop();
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
        final DerivedTableReference derivedTableReference = (DerivedTableReference)tableReference;
        final boolean correlated = derivedTableReference.isLateral();
        final boolean oldCorrelated = this.correlated;
        if (correlated) {
            this.correlated = true;
            this.appendSql("unnest(array");
        }
        tableReference.accept(this);
        if (correlated) {
            this.correlated = oldCorrelated;
            this.appendSql(')');
        }
        return false;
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
}
