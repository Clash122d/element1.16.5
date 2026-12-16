// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.column;

import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataextractor.StatelessDataExtractor;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataextractor.StatefulDataExtractor;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataconverter.TrivialDataConverter;
import java.util.function.Function;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter.CellContentFormatter;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataconverter.DataConverter;
import ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataextractor.DataExtractor;

public class ColumnDefinition<D, S, T>
{
    private String title;
    private DataExtractor<D, S, T> dataExtractor;
    private DataConverter<T> dataConverter;
    private CellContentFormatter cellContentFormatter;
    private Optional<String> aggregateRowConstant;
    
    public static <D, T> ColumnDefinition<D, Void, T> createSimpleStateless(final String title, final Function<D, T> dataExtractorCallback) {
        return new StatelessBuilder().withTitle(title).withDataExtractor(dataExtractorCallback).build();
    }
    
    private ColumnDefinition(final BuilderBase<D, S, T, ?> builder) {
        this.title = builder.title;
        this.cellContentFormatter = builder.cellContentFormatter;
        this.dataConverter = builder.dataConverter;
        this.dataExtractor = builder.dataExtractor;
        this.aggregateRowConstant = Optional.ofNullable(builder.aggregateRowConstant);
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public DataExtractor<D, S, T> getDataExtractor() {
        return this.dataExtractor;
    }
    
    public DataConverter<T> getDataConverter() {
        return this.dataConverter;
    }
    
    public CellContentFormatter getCellContentFormatter() {
        return this.cellContentFormatter;
    }
    
    public String getRowData(final D d, final Object state) {
        return this.getDataConverter().convert(this.getDataExtractor().extractRowData(d, (S)state));
    }
    
    public String getAggregateData(final Object state) {
        return this.getDataConverter().convert(this.getDataExtractor().extractAggregateData((S)state));
    }
    
    public Optional<String> getAggregateRowConstant() {
        return this.aggregateRowConstant;
    }
    
    private static class BuilderBase<D, S, T, A extends BuilderBase<D, S, T, A>>
    {
        protected CellContentFormatter cellContentFormatter;
        protected String title;
        protected DataConverter<T> dataConverter;
        protected DataExtractor<D, S, T> dataExtractor;
        protected String aggregateRowConstant;
        
        private BuilderBase() {
            this.cellContentFormatter = CellContentFormatter.leftAlignedCell();
            this.title = "";
            this.dataConverter = new TrivialDataConverter<T>();
            this.aggregateRowConstant = null;
        }
        
        public A withCellContentFormatter(final CellContentFormatter cellContentFormatter) {
            this.cellContentFormatter = cellContentFormatter;
            return (A)this;
        }
        
        public A withTitle(final String title) {
            this.title = title;
            return (A)this;
        }
        
        public A withDataConverter(final DataConverter<T> dataConverter) {
            this.dataConverter = dataConverter;
            return (A)this;
        }
        
        public A withAggregateRowConstant(final String aggregateRowConstant) {
            this.aggregateRowConstant = aggregateRowConstant;
            return (A)this;
        }
        
        public ColumnDefinition<D, S, T> build() {
            if (this.dataExtractor == null) {
                throw new IllegalStateException("dataExtractor should be set.");
            }
            return new ColumnDefinition<D, S, T>(this, null);
        }
    }
    
    public static class StatefulBuilder<D, S, T> extends BuilderBase<D, S, T, StatefulBuilder<D, S, T>>
    {
        public StatefulBuilder<D, S, T> withDataExtractor(final StatefulDataExtractor<D, S, T> dataExtractor) {
            this.dataExtractor = (DataExtractor<D, S, T>)dataExtractor;
            return this;
        }
    }
    
    public static class StatelessBuilder<D, T> extends BuilderBase<D, Void, T, StatelessBuilder<D, T>>
    {
        public StatelessBuilder<D, T> withDataExtractor(final StatelessDataExtractor<D, T> dataExtractor) {
            this.dataExtractor = (DataExtractor<D, S, T>)dataExtractor;
            return this;
        }
        
        public StatelessBuilder<D, T> withDataExtractor(final Function<D, T> dataExtractorCallback) {
            this.withDataExtractor(new StatelessDataExtractor<D, T>(dataExtractorCallback));
            return this;
        }
    }
}
