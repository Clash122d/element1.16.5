// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.instantiation;

import net.skinsrestorer.shadow.injector.context.ObjectIdentifier;
import java.util.List;

public interface Resolution<T>
{
    List<ObjectIdentifier> getDependencies();
    
    T instantiateWith(final Object... p0);
    
    default boolean isInstantiation() {
        return false;
    }
}
