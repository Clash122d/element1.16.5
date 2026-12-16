// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataextractor;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.BiFunction;

public class StatefulDataExtractor<D, S, T> extends DataExtractor<D, S, T>
{
    public StatefulDataExtractor(final BiFunction<D, S, T> rowDataExtractor, final Supplier<S> stateInitializer, final Function<S, T> aggregateDataExtractor) {
        super(rowDataExtractor, stateInitializer, aggregateDataExtractor);
    }
}
