// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CaseInsensitiveString;

public class PlaceholderOccurrence
{
    private final CaseInsensitiveString unparsedContent;
    private final PluginName pluginName;
    private final PlaceholderIdentifier identifier;
    private final String argument;
    private final int hashCode;
    
    private PlaceholderOccurrence(final String unparsedContent, final PluginName pluginName, final PlaceholderIdentifier identifier, final String argument) {
        this.unparsedContent = new CaseInsensitiveString(unparsedContent);
        this.pluginName = pluginName;
        this.identifier = identifier;
        this.argument = argument;
        this.hashCode = Objects.hash(pluginName, identifier, argument);
    }
    
    public CaseInsensitiveString getUnparsedContent() {
        return this.unparsedContent;
    }
    
    @Nullable
    public PluginName getPluginName() {
        return this.pluginName;
    }
    
    @NotNull
    public PlaceholderIdentifier getIdentifier() {
        return this.identifier;
    }
    
    @Nullable
    public String getArgument() {
        return this.argument;
    }
    
    public static PlaceholderOccurrence parse(final String placeholderContent) {
        PluginName pluginName = null;
        String argument = null;
        String identifierString;
        if (placeholderContent.contains(":")) {
            final String[] parts = Strings.splitAndTrim(placeholderContent, ":", 2);
            identifierString = parts[0];
            argument = parts[1];
        }
        else {
            identifierString = placeholderContent;
        }
        if (identifierString.contains("/")) {
            final String[] parts = Strings.splitAndTrim(identifierString, "/", 2);
            pluginName = new PluginName(parts[0]);
            identifierString = parts[1];
        }
        final PlaceholderIdentifier identifier = new PlaceholderIdentifier(identifierString);
        return new PlaceholderOccurrence(placeholderContent, pluginName, identifier, argument);
    }
    
    @Override
    public final boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaceholderOccurrence)) {
            return false;
        }
        final PlaceholderOccurrence other = (PlaceholderOccurrence)obj;
        return this.hashCode == other.hashCode && Objects.equals(this.pluginName, other.pluginName) && Objects.equals(this.identifier, other.identifier) && Objects.equals(this.argument, other.argument);
    }
    
    @Override
    public final int hashCode() {
        return this.hashCode;
    }
}
