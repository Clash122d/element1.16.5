// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.result.Row;

public class SingleRowCursor implements Cursor
{
    private Row row;
    private boolean end;
    
    public SingleRowCursor(final Row row) {
        this.row = row;
    }
    
    @Override
    public Row get() {
        return this.row;
    }
    
    @Override
    public SearchRow getSearchRow() {
        return this.row;
    }
    
    @Override
    public boolean next() {
        if (this.row == null || this.end) {
            this.row = null;
            return false;
        }
        return this.end = true;
    }
    
    @Override
    public boolean previous() {
        throw DbException.getInternalError(this.toString());
    }
}
