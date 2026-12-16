// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataextractor;

import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public abstract class DataExtractor<D, S, T>
{
    private Supplier<S> stateInitializer;
    private BiFunction<D, S, T> rowDataExtractor;
    private Function<S, T> aggregateDataExtractor;
    
    public DataExtractor(final BiFunction<D, S, T> rowDataExtractor, final Supplier<S> stateInitializer, final Function<S, T> aggregateDataExtractor) {
        this.stateInitializer = (Supplier<S>)(() -> null);
        this.aggregateDataExtractor = (Function<S, T>)(s -> null);
        this.stateInitializer = stateInitializer;
        this.rowDataExtractor = rowDataExtractor;
        this.aggregateDataExtractor = aggregateDataExtractor;
    }
    
    public Supplier<S> getStateInitializer() {
        return this.stateInitializer;
    }
    
    public BiFunction<D, S, T> getRowDataExtractor() {
        return this.rowDataExtractor;
    }
    
    public Function<S, T> getAggregateDataExtractor() {
        return this.aggregateDataExtractor;
    }
    
    public T extractRowData(final D d, final S state) {
        return this.rowDataExtractor.apply(d, state);
    }
    
    public T extractAggregateData(final S state) {
        return this.aggregateDataExtractor.apply(state);
    }
}
