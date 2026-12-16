// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Streams;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

final class ChildBindingAlreadySetError extends InternalErrorDetail<ChildBindingAlreadySetError>
{
    private final Key<?> key;
    private final ImmutableList<Object> existingSources;
    
    ChildBindingAlreadySetError(final Key<?> key, final Iterable<Object> existingSoruces, final List<Object> sources) {
        super(ErrorId.CHILD_BINDING_ALREADY_SET, String.format("Unable to create binding for %s because it was already configured on one or more child injectors or private modules.", Messages.convert(key)), sources, null);
        this.key = key;
        this.existingSources = ImmutableList.copyOf((Collection<?>)Streams.stream(existingSoruces).map(source -> (source == null) ? "" : source).collect((Collector<? super Object, ?, Collection<? extends E>>)Collectors.toList()));
    }
    
    @Override
    public boolean isMergeable(final ErrorDetail<?> otherError) {
        return otherError instanceof ChildBindingAlreadySetError && ((ChildBindingAlreadySetError)otherError).key.equals(this.key);
    }
    
    public void formatDetail(final List<ErrorDetail<?>> mergeableErrors, final Formatter formatter) {
        formatter.format("\n%s\n", Messages.bold("Bound at:"));
        int index = 1;
        for (final Object source : this.existingSources) {
            formatter.format("%-2s: ", index++);
            if (source.equals("")) {
                formatter.format("as a just-in-time binding\n", new Object[0]);
            }
            else {
                new SourceFormatter(source, formatter, true).format();
            }
        }
        final List<List<Object>> sourcesList = new ArrayList<List<Object>>();
        sourcesList.add(this.getSources());
        mergeableErrors.forEach(error -> sourcesList.add(error.getSources()));
        final List<List<Object>> filteredSources = sourcesList.stream().map((Function<? super Object, ?>)this::trimSource).filter(list -> !list.isEmpty()).collect((Collector<? super Object, ?, List<List<Object>>>)Collectors.toList());
        if (!filteredSources.isEmpty()) {
            formatter.format("\n%s\n", Messages.bold("Requested by:"));
            for (int i = 0; i < sourcesList.size(); ++i) {
                ErrorFormatter.formatSources(i + 1, sourcesList.get(i), formatter);
            }
        }
    }
    
    @Override
    public ChildBindingAlreadySetError withSources(final List<Object> newSources) {
        return new ChildBindingAlreadySetError(this.key, this.existingSources, newSources);
    }
    
    private List<Object> trimSource(final List<Object> sources) {
        return sources.stream().filter(source -> !source.equals(this.key)).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
    }
}
