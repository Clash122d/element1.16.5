// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.instantiation;

import java.util.Collections;
import net.skinsrestorer.shadow.injector.context.ObjectIdentifier;
import java.util.List;

public class SimpleResolution<T> implements Resolution<T>
{
    private final T object;
    
    public SimpleResolution(final T object) {
        this.object = object;
    }
    
    @Override
    public List<ObjectIdentifier> getDependencies() {
        return Collections.emptyList();
    }
    
    @Override
    public T instantiateWith(final Object... values) {
        return this.object;
    }
}
