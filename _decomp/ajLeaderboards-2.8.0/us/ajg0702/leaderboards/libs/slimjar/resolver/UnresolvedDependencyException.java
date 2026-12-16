// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver;

import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;

public final class UnresolvedDependencyException extends RuntimeException
{
    private final Dependency dependency;
    
    public UnresolvedDependencyException(final Dependency dependency) {
        super("Could not resolve dependency : " + dependency);
        this.dependency = dependency;
    }
    
    public Dependency getDependency() {
        return this.dependency;
    }
    
    @Override
    public String toString() {
        return "UnresolvedDependencyException{dependency=" + this.dependency + '}';
    }
}
