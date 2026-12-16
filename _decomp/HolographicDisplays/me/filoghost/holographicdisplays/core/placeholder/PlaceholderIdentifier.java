// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CaseInsensitiveString;

public class PlaceholderIdentifier
{
    private final CaseInsensitiveString identifier;
    
    public PlaceholderIdentifier(final String identifier) {
        this.identifier = new CaseInsensitiveString(identifier);
    }
    
    @Override
    public final boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaceholderIdentifier)) {
            return false;
        }
        final PlaceholderIdentifier other = (PlaceholderIdentifier)obj;
        return this.identifier.equals(other.identifier);
    }
    
    @Override
    public final int hashCode() {
        return this.identifier.hashCode();
    }
    
    @Override
    public String toString() {
        return this.identifier.toString();
    }
}
