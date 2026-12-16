// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

abstract class FilteredDataChangeStatement extends DataChangeStatement
{
    Expression condition;
    TableFilter targetTableFilter;
    Expression fetchExpr;
    
    FilteredDataChangeStatement(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    @Override
    public final Table getTable() {
        return this.targetTableFilter.getTable();
    }
    
    public final void setTableFilter(final TableFilter targetTableFilter) {
        this.targetTableFilter = targetTableFilter;
    }
    
    public final TableFilter getTableFilter() {
        return this.targetTableFilter;
    }
    
    public final void setCondition(final Expression condition) {
        this.condition = condition;
    }
    
    public final Expression getCondition() {
        return this.condition;
    }
    
    public void setFetch(final Expression fetchExpr) {
        this.fetchExpr = fetchExpr;
    }
    
    final boolean nextRow(final long n, final long n2) {
        if (n < 0L || n2 < n) {
            while (this.targetTableFilter.next()) {
                this.setCurrentRowNumber(n2 + 1L);
                if (this.condition == null || this.condition.getBooleanValue(this.session)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    final void appendFilterCondition(final StringBuilder sb, final int n) {
        if (this.condition != null) {
            sb.append("\nWHERE ");
            this.condition.getUnenclosedSQL(sb, n);
        }
        if (this.fetchExpr != null) {
            sb.append("\nFETCH FIRST ");
            final String sql = this.fetchExpr.getSQL(n, 2);
            if ("1".equals(sql)) {
                sb.append("ROW ONLY");
            }
            else {
                sb.append(sql).append(" ROWS ONLY");
            }
        }
    }
}
