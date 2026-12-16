// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api;

import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholderFactory;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholder;
import me.filoghost.holographicdisplays.api.placeholder.IndividualPlaceholderReplaceFunction;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderFactory;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderReplaceFunction;
import java.util.Collection;
import me.filoghost.holographicdisplays.api.hologram.Hologram;
import org.bukkit.Location;
import me.filoghost.holographicdisplays.api.internal.HolographicDisplaysAPIProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;

public interface HolographicDisplaysAPI
{
    default int getVersion() {
        return 1;
    }
    
    @NotNull
    default HolographicDisplaysAPI get(@NotNull final Plugin plugin) {
        return HolographicDisplaysAPIProvider.getImplementation().getHolographicDisplaysAPI(plugin);
    }
    
    @NotNull
    Hologram createHologram(@NotNull final Location p0);
    
    @NotNull
    Hologram createHologram(@NotNull final Position p0);
    
    @NotNull
    Collection<Hologram> getHolograms();
    
    void deleteHolograms();
    
    void registerGlobalPlaceholder(@NotNull final String p0, final int p1, @NotNull final GlobalPlaceholderReplaceFunction p2);
    
    void registerGlobalPlaceholder(@NotNull final String p0, @NotNull final GlobalPlaceholder p1);
    
    void registerGlobalPlaceholderFactory(@NotNull final String p0, @NotNull final GlobalPlaceholderFactory p1);
    
    void registerIndividualPlaceholder(@NotNull final String p0, final int p1, @NotNull final IndividualPlaceholderReplaceFunction p2);
    
    void registerIndividualPlaceholder(@NotNull final String p0, @NotNull final IndividualPlaceholder p1);
    
    void registerIndividualPlaceholderFactory(@NotNull final String p0, @NotNull final IndividualPlaceholderFactory p1);
    
    boolean isRegisteredPlaceholder(@NotNull final String p0);
    
    @NotNull
    Collection<String> getRegisteredPlaceholders();
    
    void unregisterPlaceholder(@NotNull final String p0);
    
    void unregisterPlaceholders();
}
