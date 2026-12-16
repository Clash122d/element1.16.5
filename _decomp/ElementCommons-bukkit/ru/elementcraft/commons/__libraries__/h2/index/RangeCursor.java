// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.result.Row;

class RangeCursor implements Cursor
{
    private boolean beforeFirst;
    private long current;
    private Row currentRow;
    private final long start;
    private final long end;
    private final long step;
    
    RangeCursor(final long start, final long end, final long step) {
        this.start = start;
        this.end = end;
        this.step = step;
        this.beforeFirst = true;
    }
    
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
        if (this.beforeFirst) {
            this.beforeFirst = false;
            this.current = this.start;
        }
        else {
            this.current += this.step;
        }
        this.currentRow = Row.get(new Value[] { ValueBigint.get(this.current) }, 1);
        return (this.step > 0L) ? (this.current <= this.end) : (this.current >= this.end);
    }
    
    @Override
    public boolean previous() {
        throw DbException.getInternalError(this.toString());
    }
}
