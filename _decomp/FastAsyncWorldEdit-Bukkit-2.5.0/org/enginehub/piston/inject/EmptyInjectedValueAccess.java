// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import java.util.Optional;

enum EmptyInjectedValueAccess implements InjectedValueAccess
{
    INSTANCE;
    
    @Override
    public <T> Optional<T> injectedValue(final Key<T> key, final InjectedValueAccess context) {
        return Optional.empty();
    }
}
