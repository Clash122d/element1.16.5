// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.Objects;
import java.util.function.Function;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

public final class SuccessfulConversion<T> extends ConversionResult<T>
{
    private final Collection<T> result;
    
    public static <T> SuccessfulConversion<T> fromSingle(final T result) {
        return from((Collection<T>)ImmutableList.of((Object)result));
    }
    
    public static <T> SuccessfulConversion<T> from(final Collection<T> result) {
        return new SuccessfulConversion<T>(result);
    }
    
    private SuccessfulConversion(final Collection<T> result) {
        this.result = result;
    }
    
    @Override
    public boolean isSuccessful() {
        return true;
    }
    
    @Override
    public <U> ConversionResult<U> failureAsAny() {
        throw new IllegalStateException("This is not a failed conversion result.");
    }
    
    @Override
    public ConversionResult<T> orElse(final ConversionResult<T> result) {
        return this;
    }
    
    @Override
    public <U> ConversionResult<U> map(final Function<? super Collection<T>, ? extends Collection<U>> mapper) {
        Collection<U> mapped;
        try {
            mapped = (Collection)mapper.apply(this.get());
        }
        catch (final Throwable t) {
            return (ConversionResult<U>)FailedConversion.from(t);
        }
        if (mapped == null) {
            return (ConversionResult<U>)FailedConversion.from(new NullPointerException());
        }
        return from(mapped);
    }
    
    @Override
    public Collection<T> get() {
        return this.result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SuccessfulConversion<?> that = (SuccessfulConversion<?>)o;
        return this.result.equals(that.result);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.result);
    }
}
