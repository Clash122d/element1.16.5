// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Iterator;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import java.util.List;
import java.lang.annotation.Annotation;

final class ScopeNotFoundError extends InternalErrorDetail<ScopeNotFoundError>
{
    private final Class<? extends Annotation> scopeAnnotation;
    
    ScopeNotFoundError(final Class<? extends Annotation> scopeAnnotation, final List<Object> sources) {
        super(ErrorId.SCOPE_NOT_FOUND, String.format("No scope is bound to %s.", Messages.convert(scopeAnnotation)), sources, null);
        this.scopeAnnotation = scopeAnnotation;
    }
    
    @Override
    public boolean isMergeable(final ErrorDetail<?> other) {
        return other instanceof ScopeNotFoundError && ((ScopeNotFoundError)other).scopeAnnotation.equals(this.scopeAnnotation);
    }
    
    @Override
    protected void formatDetail(final List<ErrorDetail<?>> mergeableErrors, final Formatter formatter) {
        final List<List<Object>> sourcesSet = new ArrayList<List<Object>>();
        sourcesSet.add(this.getSources());
        final Stream<Object> map = mergeableErrors.stream().map((Function<? super Object, ?>)ErrorDetail::getSources);
        final List<List<Object>> obj = sourcesSet;
        Objects.requireNonNull((ArrayList)obj);
        map.forEach(obj::add);
        formatter.format("\n%s\n", "Used at:");
        int sourceListIndex = 1;
        for (final List<Object> sources : sourcesSet) {
            ErrorFormatter.formatSources(sourceListIndex++, Lists.reverse(sources), formatter);
        }
    }
    
    @Override
    public ScopeNotFoundError withSources(final List<Object> newSources) {
        return new ScopeNotFoundError(this.scopeAnnotation, newSources);
    }
}
