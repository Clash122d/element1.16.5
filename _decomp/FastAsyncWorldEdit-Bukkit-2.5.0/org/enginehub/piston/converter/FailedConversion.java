// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.Objects;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;

public final class FailedConversion<T> extends ConversionResult<T>
{
    private final Throwable error;
    private final ImmutableSet<FailedConversion<T>> otherFailures;
    
    public static <T> FailedConversion<T> from(final Throwable error) {
        return from(error, (Collection<FailedConversion<T>>)ImmutableSet.of());
    }
    
    public static <T> FailedConversion<T> from(final Throwable error, final Collection<FailedConversion<T>> otherFailures) {
        return new FailedConversion<T>(error, otherFailures);
    }
    
    public FailedConversion(final Throwable error, final Collection<FailedConversion<T>> otherFailures) {
        this.error = error;
        this.otherFailures = (ImmutableSet<FailedConversion<T>>)ImmutableSet.copyOf((Collection)otherFailures);
    }
    
    @Override
    public boolean isSuccessful() {
        return false;
    }
    
    @Override
    public <U> ConversionResult<U> failureAsAny() {
        return (ConversionResult<U>)this;
    }
    
    @Override
    public ConversionResult<T> orElse(final ConversionResult<T> result) {
        return (ConversionResult<T>)(result.isSuccessful() ? result : from(this.error, (Collection<FailedConversion<Object>>)ImmutableSet.builder().addAll((Iterable)this.otherFailures).add((Object)result).build()));
    }
    
    @Override
    public <U> ConversionResult<U> map(final Function<? super Collection<T>, ? extends Collection<U>> mapper) {
        return this.failureAsAny();
    }
    
    public Throwable getError() {
        return this.error;
    }
    
    public ImmutableSet<FailedConversion<T>> getOtherFailures() {
        return this.otherFailures;
    }
    
    @Override
    public Collection<T> get() {
        throw FailedConversionMapper.mapOnto(NoSuchElementException::new, this);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FailedConversion<?> that = (FailedConversion<?>)o;
        return this.error.equals(that.error) && this.otherFailures.equals((Object)that.otherFailures);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.error, this.otherFailures);
    }
}
