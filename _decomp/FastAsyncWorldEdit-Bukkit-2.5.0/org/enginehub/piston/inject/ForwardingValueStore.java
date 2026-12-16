// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import java.util.Optional;
import org.enginehub.piston.util.ValueProvider;

public class ForwardingValueStore implements InjectedValueStore
{
    protected final InjectedValueStore delegate;
    
    public ForwardingValueStore(final InjectedValueStore delegate) {
        this.delegate = delegate;
    }
    
    @Override
    public <T> void injectValue(final Key<T> key, final ValueProvider<InjectedValueAccess, T> provider) {
        this.delegate.injectValue(key, provider);
    }
    
    @Override
    public <T> Optional<T> injectedValue(final Key<T> key, final InjectedValueAccess context) {
        return this.delegate.injectedValue(key, context);
    }
}
