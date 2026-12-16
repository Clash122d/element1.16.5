// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.v2;

import org.bukkit.entity.Entity;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CollectionUtils;
import me.filoghost.holographicdisplays.core.placeholder.registry.LegacyGlobalPlaceholderExpansion;
import com.gmail.filoghost.holographicdisplays.api.placeholder.PlaceholderReplacer;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import me.filoghost.holographicdisplays.core.base.ImmutablePosition;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import com.gmail.filoghost.holographicdisplays.api.Hologram;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderRegistry;
import com.gmail.filoghost.holographicdisplays.api.internal.HologramsAPIProvider;

public class V2HologramsAPIProvider extends HologramsAPIProvider
{
    private final V2HologramManager hologramManager;
    private final PlaceholderRegistry placeholderRegistry;
    
    public V2HologramsAPIProvider(final V2HologramManager hologramManager, final PlaceholderRegistry placeholderRegistry) {
        this.hologramManager = hologramManager;
        this.placeholderRegistry = placeholderRegistry;
    }
    
    @Override
    public Hologram createHologram(final Plugin plugin, final Location source) {
        Preconditions.notNull(plugin, "plugin");
        Preconditions.notNull(source, "source");
        Preconditions.notNull(source.getWorld(), "source.getWorld()");
        return this.hologramManager.createHologram(ImmutablePosition.of(source), plugin);
    }
    
    @Override
    public Collection<Hologram> getHolograms(final Plugin plugin) {
        Preconditions.notNull(plugin, "plugin");
        final List<Hologram> ownedHolograms = new ArrayList<Hologram>();
        for (final V2Hologram hologram : this.hologramManager.getHolograms()) {
            if (hologram.getCreatorPlugin().equals(plugin)) {
                ownedHolograms.add(hologram);
            }
        }
        return (Collection<Hologram>)Collections.unmodifiableList((List<?>)ownedHolograms);
    }
    
    @Override
    public boolean registerPlaceholder(final Plugin plugin, final String textPlaceholder, final double refreshRate, final PlaceholderReplacer replacer) {
        Preconditions.notNull(plugin, "plugin");
        Preconditions.notNull(textPlaceholder, "textPlaceholder");
        Preconditions.checkArgument(refreshRate >= 0.0, "refreshRate should be positive");
        Preconditions.notNull(replacer, "replacer");
        final int refreshIntervalTicks = Math.min((int)(refreshRate * 20.0), 1);
        final boolean alreadyRegistered = this.placeholderRegistry.isRegisteredLegacyPlaceholder(plugin, textPlaceholder);
        if (!alreadyRegistered) {
            this.placeholderRegistry.registerLegacyPlaceholder(plugin, textPlaceholder, refreshIntervalTicks, argument -> replacer.update());
            return true;
        }
        return false;
    }
    
    @Override
    public Collection<String> getRegisteredPlaceholders(final Plugin plugin) {
        Preconditions.notNull(plugin, "plugin");
        return CollectionUtils.toArrayList(this.placeholderRegistry.getRegisteredLegacyPlaceholders(plugin), LegacyGlobalPlaceholderExpansion::getTextPlaceholder);
    }
    
    @Override
    public boolean unregisterPlaceholder(final Plugin plugin, final String textPlaceholder) {
        Preconditions.notNull(plugin, "plugin");
        Preconditions.notNull(textPlaceholder, "textPlaceholder");
        final boolean registered = this.placeholderRegistry.isRegisteredLegacyPlaceholder(plugin, textPlaceholder);
        if (registered) {
            this.placeholderRegistry.unregisterLegacyPlaceholder(plugin, textPlaceholder);
            return true;
        }
        return false;
    }
    
    @Override
    public void unregisterPlaceholders(final Plugin plugin) {
        Preconditions.notNull(plugin, "plugin");
        this.placeholderRegistry.unregisterAllLegacyPlaceholders(plugin);
    }
    
    @Override
    public boolean isHologramEntity(final Entity bukkitEntity) {
        Preconditions.notNull(bukkitEntity, "bukkitEntity");
        return false;
    }
}
