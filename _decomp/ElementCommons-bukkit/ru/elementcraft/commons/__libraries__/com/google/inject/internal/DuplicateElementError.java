// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.Map;
import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMultimap;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

final class DuplicateElementError<T> extends InternalErrorDetail<DuplicateElementError<T>>
{
    private final Key<Set<T>> setKey;
    private final ImmutableMultimap<T, Element<T>> elements;
    
    DuplicateElementError(final Key<Set<T>> setKey, final List<Binding<T>> bindings, final T[] values, final List<Object> sources) {
        this(setKey, indexElements(bindings, values), sources);
    }
    
    private DuplicateElementError(final Key<Set<T>> setKey, final ImmutableMultimap<T, Element<T>> elements, final List<Object> sources) {
        super(ErrorId.DUPLICATE_ELEMENT, String.format("Duplicate elements found in Multibinder %s.", Messages.convert(setKey)), sources, null);
        this.setKey = setKey;
        this.elements = elements;
    }
    
    @Override
    protected void formatDetail(final List<ErrorDetail<?>> others, final Formatter formatter) {
        formatter.format("\n%s\n", Messages.bold("Duplicates:"));
        int duplicateIndex = 1;
        for (final Map.Entry<T, Collection<Element<T>>> entry : this.elements.asMap().entrySet()) {
            formatter.format("%-2s: ", duplicateIndex++);
            if (entry.getValue().size() > 1) {
                Element<T> element = null;
                final Set<String> valuesAsString = (Set<String>)entry.getValue().stream().map(element -> element.value.toString()).collect(Collectors.toSet());
                if (valuesAsString.size() == 1) {
                    formatter.format("Element: %s\n", Messages.redBold(valuesAsString.iterator().next()));
                    formatter.format("    Bound at:\n", new Object[0]);
                    int index = 1;
                    final Iterator iterator2 = entry.getValue().iterator();
                    while (iterator2.hasNext()) {
                        element = (Element<T>)iterator2.next();
                        formatter.format("    %-2s: ", index++);
                        this.formatElement(element, formatter);
                    }
                }
                else {
                    boolean indent = false;
                    final Iterator iterator3 = entry.getValue().iterator();
                    while (iterator3.hasNext()) {
                        element = (Element<T>)iterator3.next();
                        if (indent) {
                            formatter.format("    ", new Object[0]);
                        }
                        else {
                            indent = true;
                        }
                        formatter.format("Element: %s\n", Messages.redBold(element.value.toString()));
                        formatter.format("    Bound at: ", new Object[0]);
                        this.formatElement(element, formatter);
                    }
                }
            }
        }
        formatter.format("\n%s\n", Messages.bold("Multibinder declared at:"));
        final List<Object> filteredSource = this.getSources().stream().filter(source -> {
            if (source instanceof Dependency) {
                return !((Dependency)source).getKey().equals(this.setKey);
            }
            else {
                return true;
            }
        }).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
        ErrorFormatter.formatSources(filteredSource, formatter);
    }
    
    private void formatElement(final Element<T> element, final Formatter formatter) {
        final Object source = element.binding.getSource();
        new SourceFormatter(source, formatter, true).format();
    }
    
    @Override
    public DuplicateElementError<T> withSources(final List<Object> newSources) {
        return new DuplicateElementError<T>(this.setKey, this.elements, newSources);
    }
    
    static <T> ImmutableMultimap<T, Element<T>> indexElements(final List<Binding<T>> bindings, final T[] values) {
        final ImmutableMultimap.Builder<T, Element<T>> map = ImmutableMultimap.builder();
        for (int i = 0; i < values.length; ++i) {
            map.put(values[i], new Element<T>(values[i], bindings.get(i)));
        }
        return map.build();
    }
    
    static class Element<T>
    {
        T value;
        Binding<T> binding;
        
        Element(final T value, final Binding<T> binding) {
            this.value = value;
            this.binding = binding;
        }
    }
}
