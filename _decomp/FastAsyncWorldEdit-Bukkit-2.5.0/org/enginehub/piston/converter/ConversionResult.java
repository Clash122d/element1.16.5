// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import com.google.common.collect.ImmutableList;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.function.Function;

public abstract class ConversionResult<T>
{
    ConversionResult() {
    }
    
    public abstract boolean isSuccessful();
    
    public abstract <U> ConversionResult<U> failureAsAny();
    
    public abstract ConversionResult<T> orElse(final ConversionResult<T> p0);
    
    public abstract <U> ConversionResult<U> map(final Function<? super Collection<T>, ? extends Collection<U>> p0);
    
    public final <U> ConversionResult<U> mapSingle(final Function<? super T, ? extends U> mapper) {
        return (ConversionResult<U>)this.map(many -> {
            Preconditions.checkArgument(many.size() == 1, (Object)"Need exactly one result");
            final Object result = mapper.apply(many.iterator().next());
            return (result == null) ? null : ImmutableList.of(result);
        });
    }
    
    public final Collection<T> orElse(final Collection<T> other) {
        if (this.isSuccessful()) {
            return this.get();
        }
        return other;
    }
    
    public abstract Collection<T> get();
}
