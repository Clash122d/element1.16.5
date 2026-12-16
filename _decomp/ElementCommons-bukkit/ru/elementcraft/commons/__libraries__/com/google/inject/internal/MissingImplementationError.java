// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Suppliers;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

final class MissingImplementationError<T> extends InternalErrorDetail<MissingImplementationError<T>>
{
    private final Key<T> key;
    private final Supplier<ImmutableList<String>> suggestionsSupplier;
    
    public MissingImplementationError(final Key<T> key, final Injector injector, final List<Object> sources) {
        this(key, Suppliers.memoize(() -> MissingImplementationErrorHints.getSuggestions((Key<Object>)key, injector)), sources);
    }
    
    private MissingImplementationError(final Key<T> key, final Supplier<ImmutableList<String>> suggestionsSupplier, final List<Object> sources) {
        super(ErrorId.MISSING_IMPLEMENTATION, String.format("No implementation for %s was bound.", Messages.convert(key)), sources, null);
        this.key = key;
        this.suggestionsSupplier = suggestionsSupplier;
    }
    
    @Override
    public boolean isMergeable(final ErrorDetail<?> otherError) {
        return otherError instanceof MissingImplementationError && ((MissingImplementationError)otherError).key.equals(this.key);
    }
    
    public void formatDetail(final List<ErrorDetail<?>> mergeableErrors, final Formatter formatter) {
        final ImmutableList<String> suggestions = this.suggestionsSupplier.get();
        if (!suggestions.isEmpty()) {
            final ImmutableList<String> list = suggestions;
            Objects.requireNonNull(formatter);
            list.forEach(x$0 -> rec$.format(x$0, new Object[0]));
        }
        final List<List<Object>> sourcesList = new ArrayList<List<Object>>();
        sourcesList.add(this.getSources());
        sourcesList.addAll(mergeableErrors.stream().map((Function<? super Object, ?>)ErrorDetail::getSources).collect((Collector<? super Object, ?, Collection<? extends List<Object>>>)Collectors.toList()));
        List<Object> sources = null;
        final List<List<Object>> filteredSourcesList = sourcesList.stream().map((Function<? super Object, ?>)this::trimSource).filter(sources -> !sources.isEmpty()).collect((Collector<? super Object, ?, List<List<Object>>>)Collectors.toList());
        if (!filteredSourcesList.isEmpty()) {
            formatter.format("\n%s\n", Messages.bold("Requested by:"));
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
        return new MissingImplementationError<T>(this.key, this.suggestionsSupplier, newSources);
    }
    
    private List<Object> trimSource(final List<Object> sources) {
        return sources.stream().filter(source -> !source.equals(this.key)).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
    }
}
