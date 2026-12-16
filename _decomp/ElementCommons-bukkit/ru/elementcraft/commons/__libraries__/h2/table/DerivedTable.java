// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.index.QueryExpressionIndex;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;

public final class DerivedTable extends QueryExpressionTable
{
    private String querySQL;
    private Query topQuery;
    
    public DerivedTable(final SessionLocal sessionLocal, final String s, final Column[] array, final Query viewQuery, final Query topQuery) {
        super(sessionLocal.getDatabase().getMainSchema(), 0, s);
        this.setTemporary(true);
        this.topQuery = topQuery;
        viewQuery.prepareExpressions();
        try {
            this.querySQL = viewQuery.getPlanSQL(0);
            this.index = new QueryExpressionIndex(this, this.querySQL, viewQuery.getParameters(), false);
            this.tables = new ArrayList<Table>(viewQuery.getTables());
            this.setColumns(this.initColumns(sessionLocal, array, viewQuery, true));
            this.viewQuery = viewQuery;
        }
        catch (final DbException ex) {
            if (ex.getErrorCode() == 90156) {
                throw ex;
            }
            ex.addSQL(this.getCreateSQL());
            throw ex;
        }
    }
    
    @Override
    public boolean isQueryComparable() {
        return super.isQueryComparable() && (this.topQuery == null || this.topQuery.isEverything(ExpressionVisitor.QUERY_COMPARABLE_VISITOR));
    }
    
    @Override
    public boolean canDrop() {
        return false;
    }
    
    @Override
    public TableType getTableType() {
        return null;
    }
    
    @Override
    public Query getTopQuery() {
        return this.topQuery;
    }
    
    @Override
    public String getCreateSQL() {
        return null;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return StringUtils.indent(sb.append("(\n"), this.querySQL, 4, true).append(')');
    }
}
