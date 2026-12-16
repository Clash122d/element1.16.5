// 
// Decompiled by Procyon v0.6.0
// 

package clib.net.byteflux.libby.relocation;

import java.util.List;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Collection;

public class Relocation
{
    private final String pattern;
    private final String relocatedPattern;
    private final Collection<String> includes;
    private final Collection<String> excludes;
    
    public Relocation(final String pattern, final String relocatedPattern, final Collection<String> includes, final Collection<String> excludes) {
        this.pattern = Objects.requireNonNull(pattern, "pattern").replace("{}", ".");
        this.relocatedPattern = Objects.requireNonNull(relocatedPattern, "relocatedPattern").replace("{}", ".");
        this.includes = (Collection<String>)((includes != null) ? Collections.unmodifiableList((List<?>)new LinkedList<Object>(includes)) : Collections.emptyList());
        this.excludes = (Collection<String>)((excludes != null) ? Collections.unmodifiableList((List<?>)new LinkedList<Object>(excludes)) : Collections.emptyList());
    }
    
    public Relocation(final String pattern, final String relocatedPattern) {
        this(pattern, relocatedPattern, null, null);
    }
    
    public String getPattern() {
        return this.pattern;
    }
    
    public String getRelocatedPattern() {
        return this.relocatedPattern;
    }
    
    public Collection<String> getIncludes() {
        return this.includes;
    }
    
    public Collection<String> getExcludes() {
        return this.excludes;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder
    {
        private String pattern;
        private String relocatedPattern;
        private final Collection<String> includes;
        private final Collection<String> excludes;
        
        public Builder() {
            this.includes = new LinkedList<String>();
            this.excludes = new LinkedList<String>();
        }
        
        public Builder pattern(final String pattern) {
            this.pattern = Objects.requireNonNull(pattern, "pattern");
            return this;
        }
        
        public Builder relocatedPattern(final String relocatedPattern) {
            this.relocatedPattern = Objects.requireNonNull(relocatedPattern, "relocatedPattern");
            return this;
        }
        
        public Builder include(final String include) {
            this.includes.add(Objects.requireNonNull(include, "include"));
            return this;
        }
        
        public Builder exclude(final String exclude) {
            this.excludes.add(Objects.requireNonNull(exclude, "exclude"));
            return this;
        }
        
        public Relocation build() {
            return new Relocation(this.pattern, this.relocatedPattern, this.includes, this.excludes);
        }
    }
}
