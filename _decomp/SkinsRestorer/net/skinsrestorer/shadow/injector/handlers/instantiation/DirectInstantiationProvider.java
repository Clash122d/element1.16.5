// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.instantiation;

import net.skinsrestorer.shadow.javax.annotation.Nullable;
import net.skinsrestorer.shadow.injector.utils.InjectorUtils;
import net.skinsrestorer.shadow.injector.context.ResolutionContext;
import net.skinsrestorer.shadow.injector.handlers.Handler;

public abstract class DirectInstantiationProvider implements Handler
{
    @Override
    public final Resolution<?> resolve(final ResolutionContext context) {
        final Class<?> clazz = context.getIdentifier().getTypeAsClass();
        if (InjectorUtils.canInstantiate(clazz)) {
            return this.safeGet(clazz);
        }
        return null;
    }
    
    @Nullable
    protected abstract <T> Resolution<T> safeGet(final Class<T> p0);
}
