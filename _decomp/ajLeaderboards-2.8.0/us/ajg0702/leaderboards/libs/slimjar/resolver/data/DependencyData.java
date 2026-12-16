// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.data;

import java.util.Objects;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.slimjar.relocation.RelocationRule;
import java.util.Collection;

public final class DependencyData
{
    private final Collection<Mirror> mirrors;
    private final Collection<Repository> repositories;
    private final Collection<Dependency> dependencies;
    private final Collection<RelocationRule> relocations;
    
    public DependencyData(final Collection<Mirror> mirrors, final Collection<Repository> repositories, final Collection<Dependency> dependencies, final Collection<RelocationRule> relocations) {
        this.mirrors = Collections.unmodifiableCollection((Collection<? extends Mirror>)mirrors);
        this.repositories = Collections.unmodifiableCollection((Collection<? extends Repository>)repositories);
        this.dependencies = Collections.unmodifiableCollection((Collection<? extends Dependency>)dependencies);
        this.relocations = Collections.unmodifiableCollection((Collection<? extends RelocationRule>)relocations);
    }
    
    public Collection<Repository> getRepositories() {
        return this.repositories;
    }
    
    public Collection<Dependency> getDependencies() {
        return this.dependencies;
    }
    
    public Collection<RelocationRule> getRelocations() {
        return this.relocations;
    }
    
    public Collection<Mirror> getMirrors() {
        return this.mirrors;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DependencyData that = (DependencyData)o;
        return this.isCollectionEqual(this.repositories, that.repositories) && this.isCollectionEqual(this.dependencies, that.dependencies) && this.isCollectionEqual(this.relocations, that.relocations);
    }
    
    private <T> boolean isCollectionEqual(final Collection<T> a, final Collection<T> b) {
        return a.containsAll(b) && b.containsAll(a);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.repositories, this.dependencies, this.relocations);
    }
    
    @Override
    public String toString() {
        return "DependencyData{mirrors=" + this.mirrors + ", repositories=" + this.repositories + ", dependencies=" + this.dependencies + ", relocations=" + this.relocations + '}';
    }
}
