// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.registry;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CollectionUtils;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import com.google.common.collect.Iterables;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderFactory;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderReplaceFunction;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholderFactory;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholder;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholderReplaceFunction;
import org.bukkit.plugin.Plugin;
import com.google.common.collect.HashBasedTable;
import java.util.concurrent.atomic.AtomicLong;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CaseInsensitiveString;
import me.filoghost.holographicdisplays.core.placeholder.PluginName;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderIdentifier;
import com.google.common.collect.Table;

public class PlaceholderRegistry
{
    private final Table<PlaceholderIdentifier, PluginName, PlaceholderExpansion> placeholderExpansions;
    private final Table<CaseInsensitiveString, PluginName, LegacyGlobalPlaceholderExpansion> legacyPlaceholderExpansions;
    private final AtomicLong version;
    
    public PlaceholderRegistry() {
        this.placeholderExpansions = (Table<PlaceholderIdentifier, PluginName, PlaceholderExpansion>)HashBasedTable.create();
        this.legacyPlaceholderExpansions = (Table<CaseInsensitiveString, PluginName, LegacyGlobalPlaceholderExpansion>)HashBasedTable.create();
        this.version = new AtomicLong();
    }
    
    public long getVersion() {
        return this.version.get();
    }
    
    public void registerIndividualPlaceholder(final Plugin plugin, final String identifier, final int refreshIntervalTicks, final IndividualPlaceholderReplaceFunction replaceFunction) {
        this.registerIndividualPlaceholder(plugin, identifier, new SimpleIndividualPlaceholder(refreshIntervalTicks, replaceFunction));
    }
    
    public void registerIndividualPlaceholder(final Plugin plugin, final String identifier, final IndividualPlaceholder placeholder) {
        this.registerIndividualPlaceholderFactory(plugin, identifier, argument -> placeholder);
    }
    
    public void registerIndividualPlaceholderFactory(final Plugin plugin, final String identifier, final IndividualPlaceholderFactory factory) {
        final PlaceholderExpansion expansion = new IndividualPlaceholderExpansion(plugin, identifier, factory);
        this.registerExpansion(expansion);
    }
    
    public void registerGlobalPlaceholder(final Plugin plugin, final String identifier, final int refreshIntervalTicks, final GlobalPlaceholderReplaceFunction replaceFunction) {
        this.registerGlobalPlaceholder(plugin, identifier, new SimpleGlobalPlaceholder(refreshIntervalTicks, replaceFunction));
    }
    
    public void registerGlobalPlaceholder(final Plugin plugin, final String identifier, final GlobalPlaceholder placeholder) {
        this.registerGlobalPlaceholderFactory(plugin, identifier, argument -> placeholder);
    }
    
    public void registerGlobalPlaceholderFactory(final Plugin plugin, final String identifier, final GlobalPlaceholderFactory factory) {
        final PlaceholderExpansion expansion = new GlobalPlaceholderExpansion(plugin, identifier, factory);
        this.registerExpansion(expansion);
    }
    
    private void registerExpansion(final PlaceholderExpansion expansion) {
        this.placeholderExpansions.put((Object)expansion.getIdentifier(), (Object)expansion.getPluginName(), (Object)expansion);
        this.version.incrementAndGet();
    }
    
    public void unregisterAll(final Plugin plugin) {
        this.placeholderExpansions.column((Object)new PluginName(plugin)).clear();
        this.version.incrementAndGet();
    }
    
    public void unregister(final Plugin plugin, final String identifier) {
        this.placeholderExpansions.remove((Object)new PlaceholderIdentifier(identifier), (Object)new PluginName(plugin));
        this.version.incrementAndGet();
    }
    
    @Nullable
    public PlaceholderExpansion find(final PlaceholderOccurrence textOccurrence) {
        final PluginName pluginName = textOccurrence.getPluginName();
        final PlaceholderIdentifier identifier = textOccurrence.getIdentifier();
        PlaceholderExpansion result;
        if (pluginName != null) {
            result = (PlaceholderExpansion)this.placeholderExpansions.get((Object)identifier, (Object)pluginName);
        }
        else {
            result = (PlaceholderExpansion)Iterables.getFirst((Iterable)this.placeholderExpansions.row((Object)identifier).values(), (Object)null);
        }
        if (result == null && !this.legacyPlaceholderExpansions.isEmpty()) {
            result = (PlaceholderExpansion)Iterables.getFirst((Iterable)this.legacyPlaceholderExpansions.row((Object)textOccurrence.getUnparsedContent()).values(), (Object)null);
        }
        return result;
    }
    
    public Collection<String> getRegisteredPlaceholders(final Plugin plugin) {
        final PluginName pluginName = new PluginName(plugin);
        final Collection<PlaceholderExpansion> pluginExpansions = this.placeholderExpansions.column((Object)pluginName).values();
        return (Collection<String>)CollectionUtils.toImmutableSet(pluginExpansions, expansion -> expansion.getIdentifier().toString());
    }
    
    public boolean isRegisteredIdentifier(final Plugin plugin, final String identifier) {
        return this.placeholderExpansions.contains((Object)new PlaceholderIdentifier(identifier), (Object)new PluginName(plugin));
    }
    
    public void registerLegacyPlaceholder(final Plugin plugin, final String legacyTextPlaceholder, final int refreshIntervalTicks, final GlobalPlaceholderReplaceFunction replaceFunction) {
        final String newIdentifier = this.convertLegacyPlaceholderToNewIdentifier(legacyTextPlaceholder);
        if (newIdentifier.equals(legacyTextPlaceholder)) {
            Log.warning("The plugin " + plugin.getName() + " registered the placeholder " + legacyTextPlaceholder + " with the old v2 API, but is not compliant with the new format. In order to display it, you must use {" + newIdentifier + "} instead.");
        }
        final GlobalPlaceholder placeholder = new SimpleGlobalPlaceholder(refreshIntervalTicks, replaceFunction);
        final GlobalPlaceholderFactory placeholderFactory = argument -> placeholder;
        final LegacyGlobalPlaceholderExpansion expansion = new LegacyGlobalPlaceholderExpansion(plugin, newIdentifier, placeholderFactory, legacyTextPlaceholder);
        this.legacyPlaceholderExpansions.put((Object)new CaseInsensitiveString(newIdentifier), (Object)new PluginName(plugin), (Object)expansion);
        this.version.incrementAndGet();
    }
    
    public void unregisterLegacyPlaceholder(final Plugin plugin, final String legacyTextPlaceholder) {
        final String newIdentifier = this.convertLegacyPlaceholderToNewIdentifier(legacyTextPlaceholder);
        this.legacyPlaceholderExpansions.remove((Object)new CaseInsensitiveString(newIdentifier), (Object)new PluginName(plugin));
        this.version.incrementAndGet();
    }
    
    public void unregisterAllLegacyPlaceholders(final Plugin plugin) {
        this.legacyPlaceholderExpansions.column((Object)new PluginName(plugin)).clear();
        this.version.incrementAndGet();
    }
    
    public boolean isRegisteredLegacyPlaceholder(final Plugin plugin, final String legacyTextPlaceholder) {
        final String newIdentifier = this.convertLegacyPlaceholderToNewIdentifier(legacyTextPlaceholder);
        return this.legacyPlaceholderExpansions.contains((Object)new CaseInsensitiveString(newIdentifier), (Object)new PluginName(plugin));
    }
    
    public Collection<LegacyGlobalPlaceholderExpansion> getRegisteredLegacyPlaceholders(final Plugin plugin) {
        return this.legacyPlaceholderExpansions.column((Object)new PluginName(plugin)).values();
    }
    
    private String convertLegacyPlaceholderToNewIdentifier(final String legacyTextPlaceholder) {
        if (legacyTextPlaceholder.startsWith("{") && legacyTextPlaceholder.endsWith("}")) {
            return legacyTextPlaceholder.substring(1, legacyTextPlaceholder.length() - 1);
        }
        return legacyTextPlaceholder;
    }
}
