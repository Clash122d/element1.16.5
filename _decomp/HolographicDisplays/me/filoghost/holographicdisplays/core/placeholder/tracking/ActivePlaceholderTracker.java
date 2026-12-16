// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.tracking;

import me.filoghost.holographicdisplays.core.placeholder.parsing.StringWithPlaceholders;
import me.filoghost.holographicdisplays.core.placeholder.StandardPlaceholder;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderExpansion;
import java.util.Objects;
import java.util.Map;
import java.util.HashMap;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;
import me.filoghost.holographicdisplays.core.tick.TickExpiringMap;
import me.filoghost.holographicdisplays.core.tick.TickClock;
import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderRegistry;
import me.filoghost.holographicdisplays.core.placeholder.parsing.PlaceholderReplaceFunction;

public class ActivePlaceholderTracker implements PlaceholderReplaceFunction
{
    private final PlaceholderRegistry registry;
    private final TickClock tickClock;
    private final PlaceholderExceptionHandler exceptionHandler;
    private final TickExpiringMap<PlaceholderOccurrence, ActivePlaceholder> activePlaceholders;
    private long lastRegistryVersion;
    
    public ActivePlaceholderTracker(final PlaceholderRegistry registry, final TickClock tickClock) {
        this.registry = registry;
        this.tickClock = tickClock;
        this.exceptionHandler = new PlaceholderExceptionHandler(tickClock);
        this.activePlaceholders = new TickExpiringMap<PlaceholderOccurrence, ActivePlaceholder>(new HashMap<PlaceholderOccurrence, ActivePlaceholder>(), 10L);
    }
    
    public void clearOutdatedEntries() {
        final long currentRegistryVersion = this.registry.getVersion();
        if (this.lastRegistryVersion == currentRegistryVersion) {
            return;
        }
        this.lastRegistryVersion = currentRegistryVersion;
        this.activePlaceholders.removeEntries((placeholderOccurrence, activePlaceholder) -> {
            final PlaceholderExpansion currentSource = activePlaceholder.getSource();
            final PlaceholderExpansion newSource = this.registry.find(placeholderOccurrence);
            return !Objects.equals(currentSource, newSource);
        });
    }
    
    public void clearInactivePlaceholders() {
        this.activePlaceholders.clearUnusedEntries(this.tickClock.getCurrentTick());
    }
    
    @Nullable
    @Override
    public String getReplacement(@Nullable final Player player, @NotNull final PlaceholderOccurrence placeholderOccurrence) {
        try {
            final ActivePlaceholder activePlaceholder = this.trackAndGetPlaceholder(placeholderOccurrence);
            if (player == null && activePlaceholder.isIndividual()) {
                return null;
            }
            return activePlaceholder.computeReplacement(player, this.tickClock.getCurrentTick());
        }
        catch (final PlaceholderException e) {
            this.exceptionHandler.handle(e, placeholderOccurrence);
            return "[Error]";
        }
    }
    
    @NotNull
    private ActivePlaceholder trackAndGetPlaceholder(final PlaceholderOccurrence placeholderOccurrence) throws PlaceholderException {
        ActivePlaceholder activePlaceholder = this.activePlaceholders.get(placeholderOccurrence);
        if (activePlaceholder == null) {
            activePlaceholder = this.createActivePlaceholder(placeholderOccurrence);
            this.activePlaceholders.put(placeholderOccurrence, activePlaceholder);
        }
        return activePlaceholder;
    }
    
    private ActivePlaceholder createActivePlaceholder(final PlaceholderOccurrence placeholderOccurrence) throws PlaceholderException {
        final PlaceholderExpansion placeholderExpansion = this.registry.find(placeholderOccurrence);
        StandardPlaceholder placeholder;
        if (placeholderExpansion != null) {
            placeholder = placeholderExpansion.createPlaceholder(placeholderOccurrence.getArgument());
        }
        else {
            placeholder = null;
        }
        if (placeholder == null) {
            return new NullActivePlaceholder(placeholderExpansion);
        }
        if (placeholder.isIndividual()) {
            return new IndividualActivePlaceholder(placeholder, placeholderOccurrence);
        }
        return new GlobalActivePlaceholder(placeholder, placeholderOccurrence);
    }
    
    public boolean containsIndividualPlaceholders(@NotNull final StringWithPlaceholders stringWithPlaceholders) {
        return stringWithPlaceholders.anyPlaceholderMatch(occurrence -> {
            final PlaceholderExpansion placeholderExpansion = this.registry.find(occurrence);
            return placeholderExpansion != null && placeholderExpansion.isIndividual();
        });
    }
    
    public long getRegistryVersion() {
        return this.registry.getVersion();
    }
}
