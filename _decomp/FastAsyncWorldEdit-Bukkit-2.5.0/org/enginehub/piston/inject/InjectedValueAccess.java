// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import java.util.Optional;

public interface InjectedValueAccess
{
    public static final InjectedValueAccess EMPTY = EmptyInjectedValueAccess.INSTANCE;
    
    default <T> Optional<T> injectedValue(final Key<T> key) {
        return this.injectedValue(key, this);
    }
    
     <T> Optional<T> injectedValue(final Key<T> p0, final InjectedValueAccess p1);
}
