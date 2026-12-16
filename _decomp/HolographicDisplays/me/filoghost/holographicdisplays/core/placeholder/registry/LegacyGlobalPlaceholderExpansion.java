// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.registry;

import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import me.filoghost.holographicdisplays.core.placeholder.StandardPlaceholder;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderFactory;
import org.bukkit.plugin.Plugin;

public class LegacyGlobalPlaceholderExpansion extends GlobalPlaceholderExpansion
{
    private final String textPlaceholder;
    
    LegacyGlobalPlaceholderExpansion(final Plugin plugin, final String identifier, final GlobalPlaceholderFactory placeholderFactory, final String textPlaceholder) {
        super(plugin, identifier, placeholderFactory);
        this.textPlaceholder = textPlaceholder;
    }
    
    public String getTextPlaceholder() {
        return this.textPlaceholder;
    }
}
