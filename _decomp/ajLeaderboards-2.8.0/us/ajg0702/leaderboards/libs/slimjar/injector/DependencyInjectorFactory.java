// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector;

import us.ajg0702.leaderboards.libs.slimjar.injector.helper.InjectionHelperFactory;

@FunctionalInterface
public interface DependencyInjectorFactory
{
    DependencyInjector create(final InjectionHelperFactory p0);
}
