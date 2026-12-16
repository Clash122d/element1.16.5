// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable;

import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.column.ColumnDefinition;
import java.util.List;

public final class TableData<D>
{
    private List<ColumnInfo> columns;
    private List<TableRow> rows;
    private TableRow separator;
    private TableRow aggregateRow;
    private boolean calculateAggregation;
    private List<Integer> widths;
    
    TableData(final List<ColumnDefinition<D, ?, ?>> columns, final List<D> data, final boolean calculateAggregation) {
        this.columns = new ArrayList<ColumnInfo>();
        this.rows = new ArrayList<TableRow>();
        this.separator = new TableRow(0);
        this.calculateAggregation = calculateAggregation;
        columns.stream().forEach(c -> this.columns.add(new ColumnInfo(c)));
        this.populate(data);
    }
    
    public int getColumnCount() {
        return this.columns.size();
    }
    
    private void populate(final List<D> data) {
        ColumnInfo ci = null;
        this.columns.forEach(ci -> ci.initializeState());
        for (final D d : data) {
            if (d == null) {
                this.rows.add(this.separator);
            }
            else {
                final TableRow row = new TableRow(this.getColumnCount());
                for (int columnIndex = 0; columnIndex < this.columns.size(); ++columnIndex) {
                    ci = this.columns.get(columnIndex);
                    final ColumnDefinition<D, ?, ?> cd = ci.getDefinition();
                    final String value = cd.getRowData(d, ci.getState());
                    row.setData(columnIndex, value);
                }
                this.rows.add(row);
            }
        }
        if (this.calculateAggregation) {
            this.aggregateRow = new TableRow(this.getColumnCount());
            for (int columnIndex2 = 0; columnIndex2 < this.columns.size(); ++columnIndex2) {
                final ColumnInfo ci2 = this.columns.get(columnIndex2);
                final ColumnDefinition<D, ?, ?> cd2 = ci2.getDefinition();
                final String value2 = cd2.getAggregateRowConstant().orElse(cd2.getAggregateData(ci2.getState()));
                this.aggregateRow.setData(columnIndex2, value2);
            }
        }
        for (int columnIndex2 = 0; columnIndex2 < this.columns.size(); ++columnIndex2) {
            final ColumnInfo ci2 = this.columns.get(columnIndex2);
            int maxWidth = ci2.getDefinition().getTitle().length();
            for (final TableRow r : this.rows) {
                if (r != this.separator) {
                    final int w = r.getValue(columnIndex2).length();
                    if (w <= maxWidth) {
                        continue;
                    }
                    maxWidth = w;
                }
            }
            if (this.calculateAggregation) {
                maxWidth = Math.max(maxWidth, (this.aggregateRow.getValue(columnIndex2) == null) ? 0 : this.aggregateRow.getValue(columnIndex2).length());
            }
            ci2.setWidth(maxWidth);
        }
        final List<Integer> widths = new ArrayList<Integer>(this.columns.size());
        for (int columnIndex3 = 0; columnIndex3 < this.columns.size(); ++columnIndex3) {
            final ColumnInfo ci3 = this.columns.get(columnIndex3);
            widths.add(ci3.getDefinition().getCellContentFormatter().boundWidth(this.columns.get(columnIndex3).getWidth()));
        }
        this.widths = Collections.unmodifiableList((List<? extends Integer>)widths);
    }
    
    public List<Integer> getColumnWidths() {
        return this.widths;
    }
    
    public List<TableRow> getRowsUnmodifiable() {
        return Collections.unmodifiableList((List<? extends TableRow>)this.rows);
    }
    
    List<TableRow> getRows() {
        return this.rows;
    }
    
    public TableRow getAggregateRow() {
        return this.aggregateRow;
    }
    
    public boolean isSeparator(final TableRow tr) {
        return tr == this.separator;
    }
    
    private class ColumnInfo
    {
        private ColumnDefinition<D, ?, ?> definition;
        private Object state;
        private int width;
        
        public ColumnInfo(final ColumnDefinition<D, ?, ?> definition) {
            this.definition = definition;
        }
        
        public ColumnDefinition<D, ?, ?> getDefinition() {
            return this.definition;
        }
        
        public Object getState() {
            return this.state;
        }
        
        public Object initializeState() {
            return this.state = this.definition.getDataExtractor().getStateInitializer().get();
        }
        
        public int getWidth() {
            return this.width;
        }
        
        public void setWidth(final int width) {
            this.width = width;
        }
    }
}
