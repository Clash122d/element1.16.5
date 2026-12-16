// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector;

import us.ajg0702.leaderboards.libs.slimjar.injector.helper.InjectionHelperFactory;

public final class SimpleDependencyInjectorFactory implements DependencyInjectorFactory
{
    @Override
    public DependencyInjector create(final InjectionHelperFactory injectionHelperFactory) {
        return new SimpleDependencyInjector(injectionHelperFactory);
    }
}
