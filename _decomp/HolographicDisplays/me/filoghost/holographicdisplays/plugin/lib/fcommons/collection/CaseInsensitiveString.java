// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import java.util.Locale;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import org.jetbrains.annotations.NotNull;

public final class CaseInsensitiveString
{
    private final String originalString;
    private final String uppercaseString;
    
    public CaseInsensitiveString(@NotNull final String string) {
        Preconditions.notNull(string, "string");
        this.originalString = string;
        this.uppercaseString = string.toUpperCase(Locale.ROOT);
    }
    
    public String getOriginalString() {
        return this.originalString;
    }
    
    public boolean equalsIgnoreCase(final String other) {
        return other != null && other.toUpperCase(Locale.ROOT).equals(this.uppercaseString);
    }
    
    @Override
    public String toString() {
        return this.originalString;
    }
    
    @Override
    public int hashCode() {
        return this.uppercaseString.hashCode();
    }
    
    @Override
    public boolean equals(final Object other) {
        return this == other || (other != null && this.getClass() == other.getClass() && ((CaseInsensitiveString)other).uppercaseString.equals(this.uppercaseString));
    }
}
