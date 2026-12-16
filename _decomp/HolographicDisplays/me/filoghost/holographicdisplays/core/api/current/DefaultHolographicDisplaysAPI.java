// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import java.util.Collection;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholderFactory;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholder;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholderReplaceFunction;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderFactory;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderReplaceFunction;
import me.filoghost.holographicdisplays.api.Position;
import me.filoghost.holographicdisplays.core.base.ImmutablePosition;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import me.filoghost.holographicdisplays.api.hologram.Hologram;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderRegistry;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.api.HolographicDisplaysAPI;

class DefaultHolographicDisplaysAPI implements HolographicDisplaysAPI
{
    private final Plugin plugin;
    private final APIHologramManager apiHologramManager;
    private final PlaceholderRegistry placeholderRegistry;
    
    DefaultHolographicDisplaysAPI(final Plugin plugin, final APIHologramManager apiHologramManager, final PlaceholderRegistry placeholderRegistry) {
        this.plugin = plugin;
        this.apiHologramManager = apiHologramManager;
        this.placeholderRegistry = placeholderRegistry;
    }
    
    @NotNull
    @Override
    public Hologram createHologram(@NotNull final Location location) {
        Preconditions.notNull(location, "location");
        Preconditions.notNull(location.getWorld(), "location.getWorld()");
        return this.apiHologramManager.createHologram(ImmutablePosition.of(location), this.plugin);
    }
    
    @NotNull
    @Override
    public Hologram createHologram(@NotNull final Position position) {
        Preconditions.notNull(position, "position");
        Preconditions.notNull(position.getWorldName(), "position.getWorldName()");
        return this.apiHologramManager.createHologram(ImmutablePosition.of(position), this.plugin);
    }
    
    @Override
    public void registerGlobalPlaceholder(@NotNull final String identifier, final int refreshIntervalTicks, @NotNull final GlobalPlaceholderReplaceFunction replaceFunction) {
        this.checkIdentifier(identifier);
        Preconditions.checkArgument(refreshIntervalTicks >= 0, "refreshIntervalTicks should be positive");
        Preconditions.notNull(replaceFunction, "replaceFunction");
        this.placeholderRegistry.registerGlobalPlaceholder(this.plugin, identifier, refreshIntervalTicks, replaceFunction);
    }
    
    @Override
    public void registerGlobalPlaceholder(@NotNull final String identifier, @NotNull final GlobalPlaceholder placeholder) {
        this.checkIdentifier(identifier);
        Preconditions.notNull(placeholder, "placeholder");
        this.placeholderRegistry.registerGlobalPlaceholder(this.plugin, identifier, placeholder);
    }
    
    @Override
    public void registerGlobalPlaceholderFactory(@NotNull final String identifier, @NotNull final GlobalPlaceholderFactory placeholderFactory) {
        this.checkIdentifier(identifier);
        Preconditions.notNull(placeholderFactory, "placeholderFactory");
        this.placeholderRegistry.registerGlobalPlaceholderFactory(this.plugin, identifier, placeholderFactory);
    }
    
    @Override
    public void registerIndividualPlaceholder(@NotNull final String identifier, final int refreshIntervalTicks, @NotNull final IndividualPlaceholderReplaceFunction replaceFunction) {
        this.checkIdentifier(identifier);
        Preconditions.checkArgument(refreshIntervalTicks >= 0, "refreshIntervalTicks should be positive");
        Preconditions.notNull(replaceFunction, "replaceFunction");
        this.placeholderRegistry.registerIndividualPlaceholder(this.plugin, identifier, refreshIntervalTicks, replaceFunction);
    }
    
    @Override
    public void registerIndividualPlaceholder(@NotNull final String identifier, @NotNull final IndividualPlaceholder placeholder) {
        this.checkIdentifier(identifier);
        Preconditions.notNull(placeholder, "placeholder");
        this.placeholderRegistry.registerIndividualPlaceholder(this.plugin, identifier, placeholder);
    }
    
    @Override
    public void registerIndividualPlaceholderFactory(@NotNull final String identifier, @NotNull final IndividualPlaceholderFactory placeholderFactory) {
        this.checkIdentifier(identifier);
        Preconditions.notNull(placeholderFactory, "placeholderFactory");
        this.placeholderRegistry.registerIndividualPlaceholderFactory(this.plugin, identifier, placeholderFactory);
    }
    
    private void checkIdentifier(final String identifier) {
        Preconditions.notEmpty(identifier, "identifier");
        for (final char c : identifier.toCharArray()) {
            Preconditions.checkArgument(this.isValidIdentifierCharacter(c), "identifier contains invalid character '" + c + "'");
        }
    }
    
    private boolean isValidIdentifierCharacter(final char c) {
        return ('a' <= c && c <= 'z') || ('A' <= c && c <= 'Z') || ('0' <= c && c <= '9') || c == '-' || c == '_';
    }
    
    @Override
    public boolean isRegisteredPlaceholder(@NotNull final String identifier) {
        Preconditions.notNull(identifier, "identifier");
        return this.placeholderRegistry.isRegisteredIdentifier(this.plugin, identifier);
    }
    
    @NotNull
    @Override
    public Collection<Hologram> getHolograms() {
        return this.apiHologramManager.getHologramsByPlugin(this.plugin);
    }
    
    @Override
    public void deleteHolograms() {
        this.apiHologramManager.deleteHologramsIf(apiHologram -> apiHologram.getCreatorPlugin().equals(this.plugin));
    }
    
    @NotNull
    @Override
    public Collection<String> getRegisteredPlaceholders() {
        return this.placeholderRegistry.getRegisteredPlaceholders(this.plugin);
    }
    
    @Override
    public void unregisterPlaceholder(@NotNull final String identifier) {
        Preconditions.notNull(identifier, "identifier");
        this.placeholderRegistry.unregister(this.plugin, identifier);
    }
    
    @Override
    public void unregisterPlaceholders() {
        this.placeholderRegistry.unregisterAll(this.plugin);
    }
}
