// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

final class BindingAlreadySetError extends InternalErrorDetail<BindingAlreadySetError>
{
    private final Binding<?> binding;
    private final Binding<?> original;
    
    BindingAlreadySetError(final Binding<?> binding, final Binding<?> original, final List<Object> sources) {
        super(ErrorId.BINDING_ALREADY_SET, String.format("%s was bound multiple times.", Messages.convert(binding.getKey())), sources, null);
        this.binding = binding;
        this.original = original;
    }
    
    @Override
    public boolean isMergeable(final ErrorDetail<?> otherError) {
        return otherError instanceof BindingAlreadySetError && ((BindingAlreadySetError)otherError).binding.getKey().equals(this.binding.getKey());
    }
    
    public void formatDetail(final List<ErrorDetail<?>> mergeableErrors, final Formatter formatter) {
        final List<List<Object>> sourcesList = new ArrayList<List<Object>>();
        sourcesList.add(ImmutableList.of(this.original.getSource()));
        sourcesList.add(ImmutableList.of(this.binding.getSource()));
        sourcesList.addAll(mergeableErrors.stream().map(e -> ((BindingAlreadySetError)e).binding.getSource()).map((Function<? super Object, ?>)ImmutableList::of).collect((Collector<? super Object, ?, Collection<? extends List<Object>>>)Collectors.toList()));
        formatter.format("\n%s\n", Messages.bold("Bound at:"));
        for (int i = 0; i < sourcesList.size(); ++i) {
            ErrorFormatter.formatSources(i + 1, sourcesList.get(i), formatter);
        }
    }
    
    @Override
    public BindingAlreadySetError withSources(final List<Object> newSources) {
        return new BindingAlreadySetError(this.binding, this.original, newSources);
    }
}
