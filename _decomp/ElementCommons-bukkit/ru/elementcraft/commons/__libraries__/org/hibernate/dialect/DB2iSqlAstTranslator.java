// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public class DB2iSqlAstTranslator<T extends JdbcOperation> extends DB2SqlAstTranslator<T>
{
    private final DatabaseVersion version;
    
    public DB2iSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement, final DatabaseVersion version) {
        super(sessionFactory, statement);
        this.version = version;
    }
    
    @Override
    protected boolean shouldEmulateFetchClause(final QueryPart queryPart) {
        return this.getQueryPartForRowNumbering() != queryPart && ((this.useOffsetFetchClause(queryPart) && !this.isRowsOnlyFetchClauseType(queryPart)) || (this.version.isBefore(7, 10) && queryPart.getFetchClauseExpression() != null && !(queryPart.getFetchClauseExpression() instanceof Literal)));
    }
    
    @Override
    protected boolean supportsOffsetClause() {
        return this.version.isSameOrAfter(7, 10);
    }
    
    @Override
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        this.renderComparisonStandard(lhs, operator, rhs);
    }
    
    @Override
    public DatabaseVersion getDB2Version() {
        return DB2iDialect.DB2_LUW_VERSION;
    }
    
    @Override
    protected String getForUpdate() {
        return " for update with rs";
    }
}
