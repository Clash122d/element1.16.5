// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.table.FunctionTable;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.VirtualTable;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.VirtualConstructedTable;

public class VirtualConstructedTableIndex extends VirtualTableIndex
{
    private final VirtualConstructedTable table;
    
    public VirtualConstructedTableIndex(final VirtualConstructedTable table, final IndexColumn[] array) {
        super(table, null, array);
        this.table = table;
    }
    
    @Override
    public boolean isFindUsingFullTableScan() {
        return true;
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        return new VirtualTableCursor(this, searchRow, searchRow2, this.table.getResult(sessionLocal));
    }
    
    @Override
    public double getCost(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        if (array != null) {
            throw DbException.getUnsupportedException("Virtual table");
        }
        long rowCountApproximation;
        if (this.table.canGetRowCount(sessionLocal)) {
            rowCountApproximation = this.table.getRowCountApproximation(sessionLocal);
        }
        else {
            rowCountApproximation = this.database.getSettings().estimatedFunctionTableRows;
        }
        return (double)(rowCountApproximation * 10L);
    }
    
    @Override
    public String getPlanSQL() {
        return (this.table instanceof FunctionTable) ? "function" : "table scan";
    }
    
    @Override
    public boolean canScan() {
        return false;
    }
}
