// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector;

import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;

public final class InjectionFailedException extends RuntimeException
{
    private final Dependency dependency;
    
    public InjectionFailedException(final Dependency dependency, final Exception exception) {
        super("SlimJar failed to inject dependency: name -> " + dependency, exception);
        this.dependency = dependency;
    }
    
    public Dependency getDependency() {
        return this.dependency;
    }
}
