// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import java.util.function.Function;
import java.util.Optional;
import java.util.Collection;
import com.google.common.collect.ImmutableList;

public final class MergedValueAccess implements InjectedValueAccess
{
    private final ImmutableList<InjectedValueAccess> delegates;
    
    public static MergedValueAccess of(final InjectedValueAccess... delegates) {
        return of((Collection<? extends InjectedValueAccess>)ImmutableList.copyOf((Object[])delegates));
    }
    
    public static MergedValueAccess of(final Collection<? extends InjectedValueAccess> delegates) {
        return new MergedValueAccess(delegates);
    }
    
    private MergedValueAccess(final Collection<? extends InjectedValueAccess> delegates) {
        this.delegates = (ImmutableList<InjectedValueAccess>)ImmutableList.copyOf((Collection)delegates);
    }
    
    @Override
    public <T> Optional<T> injectedValue(final Key<T> key, final InjectedValueAccess context) {
        return this.delegates.stream().map(access -> access.injectedValue((Key<Object>)key, context)).filter(Optional::isPresent).map((Function<? super Object, ? extends T>)Optional::get).findFirst();
    }
}
