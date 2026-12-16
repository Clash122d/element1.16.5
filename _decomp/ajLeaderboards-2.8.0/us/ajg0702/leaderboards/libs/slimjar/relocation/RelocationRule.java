// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation;

import java.util.Objects;
import java.util.Collections;
import java.util.Collection;

public final class RelocationRule
{
    private final String originalPackagePattern;
    private final String relocatedPackagePattern;
    private final Collection<String> exclusions;
    private final Collection<String> inclusions;
    
    public RelocationRule(final String original, final String relocated, final Collection<String> exclusions, final Collection<String> inclusions) {
        this.originalPackagePattern = original;
        this.relocatedPackagePattern = relocated;
        this.exclusions = exclusions;
        this.inclusions = inclusions;
    }
    
    public RelocationRule(final String original, final String relocated) {
        this(original, relocated, (Collection<String>)Collections.emptyList(), (Collection<String>)Collections.emptyList());
    }
    
    public String getOriginalPackagePattern() {
        return this.originalPackagePattern;
    }
    
    public String getRelocatedPackagePattern() {
        return this.relocatedPackagePattern;
    }
    
    public Collection<String> getExclusions() {
        return this.exclusions;
    }
    
    public Collection<String> getInclusions() {
        return this.inclusions;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RelocationRule that = (RelocationRule)o;
        return this.originalPackagePattern.equals(that.originalPackagePattern) && this.relocatedPackagePattern.equals(that.relocatedPackagePattern);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.originalPackagePattern, this.relocatedPackagePattern);
    }
    
    @Override
    public String toString() {
        return "RelocationRule{originalPackagePattern='" + this.originalPackagePattern + '\'' + ", relocatedPackagePattern='" + this.relocatedPackagePattern + '\'' + '}';
    }
}
