// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.platform;

import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.util.profile.resolver.ProfileService;
import com.sk89q.worldguard.util.profile.cache.ProfileCache;
import com.sk89q.worldedit.util.report.ReportList;
import com.sk89q.worldguard.LocalPlayer;
import java.nio.file.Path;
import com.sk89q.worldedit.world.gamemode.GameMode;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldguard.session.SessionManager;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldguard.protection.flags.FlagContext;

public interface WorldGuardPlatform
{
    String getPlatformName();
    
    String getPlatformVersion();
    
    void notifyFlagContextCreate(final FlagContext.FlagContextBuilder p0);
    
    ConfigurationManager getGlobalStateManager();
    
    StringMatcher getMatcher();
    
    SessionManager getSessionManager();
    
    void broadcastNotification(final String p0);
    
    void broadcastNotification(final TextComponent p0);
    
    void load();
    
    void unload();
    
    RegionContainer getRegionContainer();
    
    DebugHandler getDebugHandler();
    
    GameMode getDefaultGameMode();
    
    Path getConfigDir();
    
    void stackPlayerInventory(final LocalPlayer p0);
    
    void addPlatformReports(final ReportList p0);
    
    ProfileService createProfileService(final ProfileCache p0);
    
    @Nullable
    default ProtectedRegion getSpawnProtection(final World world) {
        return null;
    }
}
