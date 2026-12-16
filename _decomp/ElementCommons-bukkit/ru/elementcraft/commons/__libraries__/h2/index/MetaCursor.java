// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.result.Row;

public class MetaCursor implements Cursor
{
    private Row current;
    private final ArrayList<Row> rows;
    private int index;
    
    MetaCursor(final ArrayList<Row> rows) {
        this.rows = rows;
    }
    
    @Override
    public Row get() {
        return this.current;
    }
    
    @Override
    public SearchRow getSearchRow() {
        return this.current;
    }
    
    @Override
    public boolean next() {
        this.current = ((this.index >= this.rows.size()) ? null : this.rows.get(this.index++));
        return this.current != null;
    }
    
    @Override
    public boolean previous() {
        throw DbException.getInternalError(this.toString());
    }
}
