// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoGeometry;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class IndexCursor implements Cursor
{
    private SessionLocal session;
    private Index index;
    private Table table;
    private IndexColumn[] indexColumns;
    private boolean alwaysFalse;
    private SearchRow start;
    private SearchRow end;
    private SearchRow intersects;
    private Cursor cursor;
    private Column inColumn;
    private int inListIndex;
    private Value[] inList;
    private ResultInterface inResult;
    
    public void setIndex(final Index index) {
        this.index = index;
        this.table = index.getTable();
        final Column[] columns = this.table.getColumns();
        this.indexColumns = new IndexColumn[columns.length];
        final IndexColumn[] indexColumns = index.getIndexColumns();
        if (indexColumns != null) {
            for (int i = 0; i < columns.length; ++i) {
                final int columnIndex = index.getColumnIndex(columns[i]);
                if (columnIndex >= 0) {
                    this.indexColumns[i] = indexColumns[columnIndex];
                }
            }
        }
    }
    
    public void prepare(final SessionLocal session, final ArrayList<IndexCondition> list) {
        this.session = session;
        this.alwaysFalse = false;
        final SearchRow searchRow = null;
        this.end = searchRow;
        this.start = searchRow;
        this.inList = null;
        this.inColumn = null;
        this.inResult = null;
        this.intersects = null;
        for (final IndexCondition indexCondition : list) {
            if (indexCondition.isAlwaysFalse()) {
                this.alwaysFalse = true;
                break;
            }
            if (this.index.isFindUsingFullTableScan()) {
                continue;
            }
            final Column column = indexCondition.getColumn();
            if (indexCondition.getCompareType() == 10) {
                if (this.start != null || this.end != null || !this.canUseIndexForIn(column)) {
                    continue;
                }
                this.inColumn = column;
                this.inList = indexCondition.getCurrentValueList(session);
                this.inListIndex = 0;
            }
            else if (indexCondition.getCompareType() == 11) {
                if (this.start != null || this.end != null || !this.canUseIndexForIn(column)) {
                    continue;
                }
                this.inColumn = column;
                this.inResult = indexCondition.getCurrentResult();
            }
            else {
                final Value currentValue = indexCondition.getCurrentValue(session);
                int start = indexCondition.isStart() ? 1 : 0;
                int end = indexCondition.isEnd() ? 1 : 0;
                final boolean spatialIntersects = indexCondition.isSpatialIntersects();
                final int columnId = column.getColumnId();
                if (columnId != -1) {
                    final IndexColumn indexColumn = this.indexColumns[columnId];
                    if (indexColumn != null && (indexColumn.sortType & 0x1) != 0x0) {
                        final int n = start;
                        start = end;
                        end = n;
                    }
                }
                if (start != 0) {
                    this.start = this.getSearchRow(this.start, columnId, currentValue, true);
                }
                if (end != 0) {
                    this.end = this.getSearchRow(this.end, columnId, currentValue, false);
                }
                if (spatialIntersects) {
                    this.intersects = this.getSpatialSearchRow(this.intersects, columnId, currentValue);
                }
                if ((start == 0 && end == 0) || this.canUseIndexFor(this.inColumn)) {
                    continue;
                }
                this.inColumn = null;
                this.inList = null;
                this.inResult = null;
            }
        }
        if (this.inColumn != null) {
            this.start = this.table.getTemplateRow();
        }
    }
    
    public void find(final SessionLocal sessionLocal, final ArrayList<IndexCondition> list) {
        this.prepare(sessionLocal, list);
        if (this.inColumn != null) {
            return;
        }
        if (!this.alwaysFalse) {
            if (this.intersects != null && this.index instanceof SpatialIndex) {
                this.cursor = ((SpatialIndex)this.index).findByGeometry(this.session, this.start, this.end, this.intersects);
            }
            else if (this.index != null) {
                this.cursor = this.index.find(this.session, this.start, this.end);
            }
        }
    }
    
    private boolean canUseIndexForIn(final Column column) {
        return this.inColumn == null && this.canUseIndexFor(column);
    }
    
    private boolean canUseIndexFor(final Column column) {
        final IndexColumn[] indexColumns = this.index.getIndexColumns();
        if (indexColumns == null) {
            return true;
        }
        final IndexColumn indexColumn = indexColumns[0];
        return indexColumn == null || indexColumn.column == column;
    }
    
    private SearchRow getSpatialSearchRow(SearchRow templateRow, final int n, Value envelopeUnion) {
        if (templateRow == null) {
            templateRow = this.table.getTemplateRow();
        }
        else if (templateRow.getValue(n) != null) {
            envelopeUnion = envelopeUnion.convertToGeometry(null).getEnvelopeUnion(templateRow.getValue(n).convertToGeometry(null));
        }
        if (n == -1) {
            templateRow.setKey((envelopeUnion == ValueNull.INSTANCE) ? Long.MIN_VALUE : envelopeUnion.getLong());
        }
        else {
            templateRow.setValue(n, envelopeUnion);
        }
        return templateRow;
    }
    
    private SearchRow getSearchRow(SearchRow templateRow, final int n, Value max, final boolean b) {
        if (templateRow == null) {
            templateRow = this.table.getTemplateRow();
        }
        else {
            max = this.getMax(templateRow.getValue(n), max, b);
        }
        if (n == -1) {
            templateRow.setKey((max == ValueNull.INSTANCE) ? Long.MIN_VALUE : max.getLong());
        }
        else {
            templateRow.setValue(n, max);
        }
        return templateRow;
    }
    
    private Value getMax(final Value value, final Value value2, final boolean b) {
        if (value == null) {
            return value2;
        }
        if (value2 == null) {
            return value;
        }
        if (value == ValueNull.INSTANCE) {
            return value2;
        }
        if (value2 == ValueNull.INSTANCE) {
            return value;
        }
        final int compare = this.session.compare(value, value2);
        if (compare == 0) {
            return value;
        }
        return (compare > 0 == b) ? value : value2;
    }
    
    public boolean isAlwaysFalse() {
        return this.alwaysFalse;
    }
    
    public SearchRow getStart() {
        return this.start;
    }
    
    public SearchRow getEnd() {
        return this.end;
    }
    
    @Override
    public Row get() {
        if (this.cursor == null) {
            return null;
        }
        return this.cursor.get();
    }
    
    @Override
    public SearchRow getSearchRow() {
        return this.cursor.getSearchRow();
    }
    
    @Override
    public boolean next() {
        while (true) {
            if (this.cursor == null) {
                this.nextCursor();
                if (this.cursor == null) {
                    return false;
                }
            }
            if (this.cursor.next()) {
                return true;
            }
            this.cursor = null;
        }
    }
    
    private void nextCursor() {
        if (this.inList != null) {
            while (this.inListIndex < this.inList.length) {
                final Value value = this.inList[this.inListIndex++];
                if (value != ValueNull.INSTANCE) {
                    this.find(value);
                    break;
                }
            }
        }
        else if (this.inResult != null) {
            while (this.inResult.next()) {
                final Value value2 = this.inResult.currentRow()[0];
                if (value2 != ValueNull.INSTANCE) {
                    this.find(value2);
                    break;
                }
            }
        }
    }
    
    private void find(Value convert) {
        convert = this.inColumn.convert(this.session, convert);
        this.start.setValue(this.inColumn.getColumnId(), convert);
        this.cursor = this.index.find(this.session, this.start, this.start);
    }
    
    @Override
    public boolean previous() {
        throw DbException.getInternalError(this.toString());
    }
}
