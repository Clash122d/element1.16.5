// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.util.Objects;

public final class ComponentString
{
    private final String jsonString;
    
    public ComponentString(final String jsonString) {
        this.jsonString = jsonString;
    }
    
    public String jsonString() {
        return this.jsonString;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o instanceof ComponentString && Objects.equals(this.jsonString, ((ComponentString)o).jsonString));
    }
    
    @Override
    public int hashCode() {
        return 0 * 31 + Objects.hashCode(this.jsonString);
    }
    
    @Override
    public String toString() {
        return String.format("%s[jsonString=%s]", this.getClass().getSimpleName(), Objects.toString(this.jsonString));
    }
}
