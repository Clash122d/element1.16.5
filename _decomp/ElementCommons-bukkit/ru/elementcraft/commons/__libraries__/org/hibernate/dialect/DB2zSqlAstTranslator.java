// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.DerivedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class DB2zSqlAstTranslator<T extends JdbcOperation> extends DB2SqlAstTranslator<T>
{
    private final DatabaseVersion version;
    
    public DB2zSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement, final DatabaseVersion version) {
        super(sessionFactory, statement);
        this.version = version;
    }
    
    @Override
    protected boolean shouldEmulateFetchClause(final QueryPart queryPart) {
        return this.getQueryPartForRowNumbering() != queryPart && this.useOffsetFetchClause(queryPart) && !this.isRowsOnlyFetchClauseType(queryPart);
    }
    
    @Override
    protected boolean supportsOffsetClause() {
        return this.version.isSameOrAfter(12);
    }
    
    @Override
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        this.renderComparisonStandard(lhs, operator, rhs);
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
        this.append("table ");
        tableReference.accept(this);
        return false;
    }
    
    @Override
    public void visitFunctionTableReference(final FunctionTableReference tableReference) {
        this.append('(');
        tableReference.getFunctionExpression().accept(this);
        this.append(')');
        this.renderDerivedTableReference(tableReference);
    }
    
    @Override
    protected String getNewTableChangeModifier() {
        return "final";
    }
    
    @Override
    public DatabaseVersion getDB2Version() {
        return DB2zDialect.DB2_LUW_VERSION;
    }
}
