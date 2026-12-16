// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchMode;
import java.util.LinkedHashSet;

public class FetchProfile
{
    private final String name;
    private final MetadataSource source;
    private final LinkedHashSet<Fetch> fetches;
    
    public FetchProfile(final String name, final MetadataSource source) {
        this.fetches = new LinkedHashSet<Fetch>();
        this.name = name;
        this.source = source;
    }
    
    public String getName() {
        return this.name;
    }
    
    public MetadataSource getSource() {
        return this.source;
    }
    
    public LinkedHashSet<Fetch> getFetches() {
        return this.fetches;
    }
    
    @Deprecated(forRemoval = true)
    public void addFetch(final String entity, final String association, final String style) {
        this.addFetch(new Fetch(entity, association, style));
    }
    
    public void addFetch(final Fetch fetch) {
        this.fetches.add(fetch);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FetchProfile that = (FetchProfile)o;
        return this.name.equals(that.name);
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    public static class Fetch
    {
        private final String entity;
        private final String association;
        private final FetchMode method;
        private final FetchType type;
        
        public Fetch(final String entity, final String association, final FetchMode method, final FetchType type) {
            this.entity = entity;
            this.association = association;
            this.method = method;
            this.type = type;
        }
        
        @Deprecated(forRemoval = true)
        public Fetch(final String entity, final String association, final String style) {
            this.entity = entity;
            this.association = association;
            this.method = this.fetchMode(style);
            this.type = FetchType.EAGER;
        }
        
        private FetchMode fetchMode(final String style) {
            for (final FetchMode mode : FetchMode.values()) {
                if (mode.name().equalsIgnoreCase(style)) {
                    return mode;
                }
            }
            throw new IllegalArgumentException("Unknown FetchMode: " + style);
        }
        
        public String getEntity() {
            return this.entity;
        }
        
        public String getAssociation() {
            return this.association;
        }
        
        @Deprecated(forRemoval = true)
        public String getStyle() {
            return this.method.toString().toLowerCase(Locale.ROOT);
        }
        
        public FetchMode getMethod() {
            return this.method;
        }
        
        public FetchType getType() {
            return this.type;
        }
    }
}
