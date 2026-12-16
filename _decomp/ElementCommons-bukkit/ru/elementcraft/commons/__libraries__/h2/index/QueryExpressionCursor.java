// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.table.Table;

public class QueryExpressionCursor implements Cursor
{
    private final Table table;
    private final QueryExpressionIndex index;
    private final ResultInterface result;
    private final SearchRow first;
    private final SearchRow last;
    private Row current;
    
    public QueryExpressionCursor(final QueryExpressionIndex index, final ResultInterface result, final SearchRow first, final SearchRow last) {
        this.table = index.getTable();
        this.index = index;
        this.result = result;
        this.first = first;
        this.last = last;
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
        while (this.result.next()) {
            this.current = this.table.getTemplateRow();
            final Value[] currentRow = this.result.currentRow();
            for (int i = 0; i < this.current.getColumnCount(); ++i) {
                this.current.setValue(i, (i < currentRow.length) ? currentRow[i] : ValueNull.INSTANCE);
            }
            if (this.first != null && this.index.compareRows(this.current, this.first) < 0) {
                continue;
            }
            if (this.last != null && this.index.compareRows(this.current, this.last) > 0) {
                continue;
            }
            return true;
        }
        if (this.index.isRecursive()) {
            this.result.reset();
        }
        else {
            this.result.close();
        }
        this.current = null;
        return false;
    }
    
    @Override
    public boolean previous() {
        throw DbException.getInternalError(this.toString());
    }
}
