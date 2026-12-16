// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Formatter;
import com.sekwah.advancedportals.shadowed.inject.spi.ErrorDetail;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.Injector;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.shadowed.inject.Key;

final class MissingImplementationError<T> extends InternalErrorDetail<MissingImplementationError<T>>
{
    private final Key<T> key;
    private final ImmutableList<String> suggestions;
    
    public MissingImplementationError(final Key<T> key, final Injector injector, final List<Object> sources) {
        this(key, MissingImplementationErrorHints.getSuggestions(key, injector), sources);
    }
    
    private MissingImplementationError(final Key<T> key, final ImmutableList<String> suggestions, final List<Object> sources) {
        super(ErrorId.MISSING_IMPLEMENTATION, String.format("No implementation for %s was bound.", Messages.convert(key)), sources, null);
        this.key = key;
        this.suggestions = suggestions;
    }
    
    @Override
    public boolean isMergeable(final ErrorDetail<?> otherError) {
        return otherError instanceof MissingImplementationError && ((MissingImplementationError)otherError).key.equals(this.key);
    }
    
    public void formatDetail(final List<ErrorDetail<?>> mergeableErrors, final Formatter formatter) {
        if (!this.suggestions.isEmpty()) {
            final ImmutableList<String> suggestions = this.suggestions;
            Objects.requireNonNull(formatter);
            suggestions.forEach(x$0 -> rec$.format(x$0, new Object[0]));
        }
        final List<List<Object>> sourcesList = new ArrayList<List<Object>>();
        sourcesList.add(this.getSources());
        sourcesList.addAll(mergeableErrors.stream().map((Function<? super Object, ?>)ErrorDetail::getSources).collect((Collector<? super Object, ?, Collection<? extends List<Object>>>)Collectors.toList()));
        List<Object> sources = null;
        final List<List<Object>> filteredSourcesList = sourcesList.stream().map((Function<? super Object, ?>)this::trimSource).filter(sources -> !sources.isEmpty()).collect((Collector<? super Object, ?, List<List<Object>>>)Collectors.toList());
        if (!filteredSourcesList.isEmpty()) {
            formatter.format("%n%s%n", Messages.bold("Requested by:"));
            int sourceListIndex = 1;
            final Iterator<List<Object>> iterator = filteredSourcesList.iterator();
            while (iterator.hasNext()) {
                sources = iterator.next();
                ErrorFormatter.formatSources(sourceListIndex++, Lists.reverse(sources), formatter);
            }
        }
    }
    
    @Override
    public MissingImplementationError<T> withSources(final List<Object> newSources) {
        return new MissingImplementationError<T>(this.key, this.suggestions, newSources);
    }
    
    private List<Object> trimSource(final List<Object> sources) {
        return sources.stream().filter(source -> !source.equals(this.key)).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
    }
}
