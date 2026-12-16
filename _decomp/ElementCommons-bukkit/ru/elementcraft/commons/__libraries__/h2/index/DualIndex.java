// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.VirtualTable;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.DualTable;

public class DualIndex extends VirtualTableIndex
{
    public DualIndex(final DualTable dualTable) {
        super(dualTable, "DUAL_INDEX", new IndexColumn[0]);
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        return new DualCursor();
    }
    
    @Override
    public double getCost(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        return 1.0;
    }
    
    @Override
    public String getCreateSQL() {
        return null;
    }
    
    @Override
    public boolean canGetFirstOrLast() {
        return true;
    }
    
    @Override
    public Cursor findFirstOrLast(final SessionLocal sessionLocal, final boolean b) {
        return new SingleRowCursor(Row.get(Value.EMPTY_VALUES, 1));
    }
    
    @Override
    public String getPlanSQL() {
        return "dual index";
    }
}
