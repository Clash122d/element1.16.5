// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable;

import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter.EllipsisDecorator;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.column.ColumnDefinition;
import java.util.ArrayList;
import java.util.List;

public class TableFormatter<D>
{
    private List<IndexedColumnDefinition<?, ?>> columns;
    private BorderFormatter borderFormatter;
    private String heading;
    private boolean showAggregation;
    private boolean separateDataWithLines;
    
    private TableFormatter(final Builder<D> builder) {
        this.showAggregation = ((Builder<Object>)builder).showAggregation;
        this.columns = new ArrayList<IndexedColumnDefinition<?, ?>>();
        ((Builder<Object>)builder).columns.stream().forEach(cd -> this.columns.add(new IndexedColumnDefinition<Object, Object>(this.columns.size(), cd)));
        this.borderFormatter = ((Builder<Object>)builder).borderFormatter;
        this.heading = ((Builder<Object>)builder).heading;
        this.separateDataWithLines = ((Builder<Object>)builder).separateDataWithLines;
    }
    
    public String apply(final List<D> data) {
        final TableData<D> td = this.processData(data);
        final List<Integer> widths = td.getColumnWidths();
        final StringBuilder sb = new StringBuilder();
        if (this.heading != null) {
            sb.append(this.borderFormatter.drawLine(widths, BorderFormatter.LineType.TOP_EDGE, true));
            final int maxHeadingWidth = this.borderFormatter.calculateOneColumnWidth(widths);
            if (this.heading.length() > maxHeadingWidth) {
                this.heading = new EllipsisDecorator.Builder().build().decorate(this.heading, maxHeadingWidth);
            }
            sb.append(this.borderFormatter.drawData(Collections.singletonList(String.format("%1$-" + maxHeadingWidth + "s", this.heading)), BorderFormatter.RowType.HEADING));
            sb.append(this.borderFormatter.drawLine(widths, BorderFormatter.LineType.HEADING_LINE, false));
        }
        else {
            sb.append(this.borderFormatter.drawLine(widths, BorderFormatter.LineType.TOP_EDGE, false));
        }
        sb.append(this.borderFormatter.drawData((List<String>)this.columns.stream().map(cd -> cd.getDefinition().getCellContentFormatter().formatCell(cd.getTitle(), widths.get(cd.getIndex()))).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), BorderFormatter.RowType.HEADER));
        sb.append(this.borderFormatter.drawLine(widths, BorderFormatter.LineType.HEADER_LINE, false));
        boolean prevSep = true;
        for (final TableRow tr : td.getRows()) {
            if (td.isSeparator(tr)) {
                sb.append(this.borderFormatter.drawLine(widths, BorderFormatter.LineType.SEPARATOR_LINE, false));
                prevSep = true;
            }
            else {
                if (this.separateDataWithLines && !prevSep) {
                    sb.append(this.borderFormatter.drawLine(widths, BorderFormatter.LineType.INTERNAL_LINE, false));
                }
                sb.append(this.borderFormatter.drawData((List<String>)this.columns.stream().map(cd -> cd.getDefinition().getCellContentFormatter().formatCell(tr.getValue(cd.getIndex()), widths.get(cd.getIndex()))).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), BorderFormatter.RowType.DATA));
                prevSep = false;
            }
        }
        if (this.showAggregation) {
            sb.append(this.borderFormatter.drawLine(widths, BorderFormatter.LineType.AGGREGATE_LINE, false));
            sb.append(this.borderFormatter.drawData((List<String>)this.columns.stream().map(cd -> cd.getDefinition().getCellContentFormatter().formatCell(td.getAggregateRow().getValue(cd.getIndex()), widths.get(cd.getIndex()))).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), BorderFormatter.RowType.AGGREGATE));
        }
        sb.append(this.borderFormatter.drawLine(widths, BorderFormatter.LineType.BOTTOM_EDGE, false));
        return sb.toString();
    }
    
    public TableData<D> processData(final List<D> data) {
        final TableData<D> td = new TableData<D>((List<ColumnDefinition<D, ?, ?>>)this.columns.stream().map(c -> c.getDefinition()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), data, this.showAggregation);
        return td;
    }
    
    public static class Builder<D>
    {
        private List<ColumnDefinition<D, ?, ?>> columns;
        private BorderFormatter borderFormatter;
        private String heading;
        private boolean showAggregation;
        private boolean separateDataWithLines;
        
        public Builder() {
            this.borderFormatter = new BorderFormatter.Builder(BorderFormatter.DEFAULT_TYPE).build();
            this.heading = null;
            this.showAggregation = false;
            this.separateDataWithLines = false;
            this.columns = new ArrayList<ColumnDefinition<D, ?, ?>>();
        }
        
        public Builder<D> withColumn(final ColumnDefinition<D, ?, ?> column) {
            this.columns.add(column);
            return this;
        }
        
        public Builder<D> withBorderFormatter(final BorderFormatter borderFormatter) {
            this.borderFormatter = borderFormatter;
            return this;
        }
        
        public Builder<D> withHeading(final String heading) {
            this.heading = heading;
            return this;
        }
        
        public Builder<D> withShowAggregation(final boolean showAggregation) {
            this.showAggregation = showAggregation;
            return this;
        }
        
        public Builder<D> withSeparateDataWithLines(final boolean separateDataWithLines) {
            this.separateDataWithLines = separateDataWithLines;
            return this;
        }
        
        public TableFormatter<D> build() {
            return new TableFormatter<D>(this, null);
        }
    }
    
    private class IndexedColumnDefinition<S, T>
    {
        private ColumnDefinition<D, S, T> definition;
        private int index;
        
        public IndexedColumnDefinition(final int index, final ColumnDefinition<D, S, T> definition) {
            this.definition = definition;
            this.index = index;
        }
        
        public ColumnDefinition<D, S, T> getDefinition() {
            return this.definition;
        }
        
        public String getTitle() {
            return this.definition.getTitle();
        }
        
        public int getIndex() {
            return this.index;
        }
    }
}
