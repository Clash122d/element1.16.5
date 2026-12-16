// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public abstract class FetchedResult implements ResultInterface
{
    long rowId;
    Value[] currentRow;
    Value[] nextRow;
    boolean afterLast;
    
    FetchedResult() {
        this.rowId = -1L;
    }
    
    @Override
    public final Value[] currentRow() {
        return this.currentRow;
    }
    
    @Override
    public final boolean next() {
        if (this.hasNext()) {
            ++this.rowId;
            this.currentRow = this.nextRow;
            this.nextRow = null;
            return true;
        }
        if (!this.afterLast) {
            ++this.rowId;
            this.currentRow = null;
            this.afterLast = true;
        }
        return false;
    }
    
    @Override
    public final boolean isAfterLast() {
        return this.afterLast;
    }
    
    @Override
    public final long getRowId() {
        return this.rowId;
    }
    
    @Override
    public final boolean needToClose() {
        return true;
    }
    
    @Override
    public final ResultInterface createShallowCopy(final Session session) {
        return null;
    }
}
