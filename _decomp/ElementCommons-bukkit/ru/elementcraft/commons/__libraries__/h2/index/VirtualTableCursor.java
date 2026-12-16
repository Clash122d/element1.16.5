// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;

class VirtualTableCursor implements Cursor
{
    private final VirtualTableIndex index;
    private final SearchRow first;
    private final SearchRow last;
    private final ResultInterface result;
    Value[] values;
    Row row;
    
    VirtualTableCursor(final VirtualTableIndex index, final SearchRow first, final SearchRow last, final ResultInterface result) {
        this.index = index;
        this.first = first;
        this.last = last;
        this.result = result;
    }
    
    @Override
    public Row get() {
        if (this.values == null) {
            return null;
        }
        if (this.row == null) {
            this.row = Row.get(this.values, 1);
        }
        return this.row;
    }
    
    @Override
    public SearchRow getSearchRow() {
        return this.get();
    }
    
    @Override
    public boolean next() {
        final SearchRow first = this.first;
        final SearchRow last = this.last;
        if (first == null && last == null) {
            return this.nextImpl();
        }
        while (this.nextImpl()) {
            final Row value = this.get();
            if (first != null && this.index.compareRows(value, first) < 0) {
                continue;
            }
            if (last != null && this.index.compareRows(value, last) > 0) {
                continue;
            }
            return true;
        }
        return false;
    }
    
    private boolean nextImpl() {
        this.row = null;
        if (this.result != null && this.result.next()) {
            this.values = this.result.currentRow();
        }
        else {
            this.values = null;
        }
        return this.values != null;
    }
    
    @Override
    public boolean previous() {
        throw DbException.getInternalError(this.toString());
    }
}
