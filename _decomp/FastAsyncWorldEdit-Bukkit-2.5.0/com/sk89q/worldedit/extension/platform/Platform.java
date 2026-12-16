// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import com.fastasyncworldedit.core.queue.IBatchProcessor;
import javax.annotation.Nonnull;
import com.fastasyncworldedit.core.extent.processor.lighting.RelighterFactory;
import com.sk89q.worldedit.internal.util.NonAbstractForCompatibility;
import java.util.Locale;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import java.util.Map;
import com.sk89q.worldedit.LocalConfiguration;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.world.World;
import java.util.List;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.DataFixer;
import com.sk89q.worldedit.world.registry.Registries;
import com.sk89q.worldedit.util.io.ResourceLoader;
import com.sk89q.worldedit.registry.Keyed;

public interface Platform extends Keyed
{
    ResourceLoader getResourceLoader();
    
    Registries getRegistries();
    
    int getDataVersion();
    
    DataFixer getDataFixer();
    
    boolean isValidMobType(final String type);
    
    void reload();
    
    int schedule(final long delay, final long period, final Runnable task);
    
    @Nullable
    default Watchdog getWatchdog() {
        return null;
    }
    
    List<? extends World> getWorlds();
    
    @Nullable
    Player matchPlayer(final Player player);
    
    @Nullable
    World matchWorld(final World world);
    
    void registerCommands(final CommandManager commandManager);
    
    @Deprecated
    default void registerGameHooks() {
        this.setGameHooksEnabled(true);
    }
    
    void setGameHooksEnabled(final boolean enabled);
    
    LocalConfiguration getConfiguration();
    
    String getVersion();
    
    String getPlatformName();
    
    String getPlatformVersion();
    
    Map<Capability, Preference> getCapabilities();
    
    Set<SideEffect> getSupportedSideEffects();
    
    @NonAbstractForCompatibility(delegateName = "getPlatformName", delegateParams = {})
    default String getId() {
        return "legacy:" + this.getPlatformName().toLowerCase(Locale.ROOT).replaceAll("[^a-z_.-]", "_");
    }
    
    @Nonnull
    RelighterFactory getRelighterFactory();
    
    int versionMinY();
    
    int versionMaxY();
    
    @Nullable
    default IBatchProcessor getPlatformProcessor(final boolean fastMode) {
        return null;
    }
    
    @Nullable
    default IBatchProcessor getPlatformPostProcessor(final boolean fastMode) {
        return null;
    }
}
