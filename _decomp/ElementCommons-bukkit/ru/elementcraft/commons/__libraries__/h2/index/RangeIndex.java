// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.VirtualTable;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.RangeTable;

public class RangeIndex extends VirtualTableIndex
{
    private final RangeTable rangeTable;
    
    public RangeIndex(final RangeTable rangeTable, final IndexColumn[] array) {
        super(rangeTable, "RANGE_INDEX", array);
        this.rangeTable = rangeTable;
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        long min = this.rangeTable.getMin(sessionLocal);
        long max = this.rangeTable.getMax(sessionLocal);
        final long step = this.rangeTable.getStep(sessionLocal);
        if (step == 0L) {
            throw DbException.get(90142);
        }
        if (searchRow != null) {
            try {
                final long long1 = searchRow.getValue(0).getLong();
                if (step > 0L) {
                    if (long1 > min) {
                        min += (long1 - min + step - 1L) / step * step;
                    }
                }
                else if (long1 > max) {
                    max = long1;
                }
            }
            catch (final DbException ex) {}
        }
        if (searchRow2 != null) {
            try {
                final long long2 = searchRow2.getValue(0).getLong();
                if (step > 0L) {
                    if (long2 < max) {
                        max = long2;
                    }
                }
                else if (long2 < min) {
                    min -= (min - long2 - step - 1L) / step * step;
                }
            }
            catch (final DbException ex2) {}
        }
        return new RangeCursor(min, max, step);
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
        final long min = this.rangeTable.getMin(sessionLocal);
        final long max = this.rangeTable.getMax(sessionLocal);
        final long step = this.rangeTable.getStep(sessionLocal);
        if (step == 0L) {
            throw DbException.get(90142);
        }
        return new SingleRowCursor(((step > 0L) ? (min <= max) : (min >= max)) ? Row.get(new Value[] { ValueBigint.get((b ^ min >= max) ? min : max) }, 1) : null);
    }
    
    @Override
    public String getPlanSQL() {
        return "range index";
    }
}
