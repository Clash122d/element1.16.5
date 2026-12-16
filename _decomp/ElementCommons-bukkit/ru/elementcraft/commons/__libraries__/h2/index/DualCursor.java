// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.result.Row;

class DualCursor implements Cursor
{
    private Row currentRow;
    
    @Override
    public Row get() {
        return this.currentRow;
    }
    
    @Override
    public SearchRow getSearchRow() {
        return this.currentRow;
    }
    
    @Override
    public boolean next() {
        if (this.currentRow == null) {
            this.currentRow = Row.get(Value.EMPTY_VALUES, 1);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean previous() {
        throw DbException.getInternalError(this.toString());
    }
}
