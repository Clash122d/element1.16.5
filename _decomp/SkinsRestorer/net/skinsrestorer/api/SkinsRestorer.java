// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.api.event.EventBus;
import net.skinsrestorer.api.property.SkinApplier;
import net.skinsrestorer.api.connections.MineSkinAPI;
import net.skinsrestorer.api.connections.MojangAPI;
import net.skinsrestorer.api.storage.CacheStorage;
import net.skinsrestorer.api.storage.PlayerStorage;
import net.skinsrestorer.api.storage.SkinStorage;

public interface SkinsRestorer
{
    SkinStorage getSkinStorage();
    
    PlayerStorage getPlayerStorage();
    
    CacheStorage getCacheStorage();
    
    MojangAPI getMojangAPI();
    
    MineSkinAPI getMineSkinAPI();
    
     <P> SkinApplier<P> getSkinApplier(final Class<P> playerClass);
    
    EventBus getEventBus();
    
    @ApiStatus.Internal
    String getVersion();
    
    @ApiStatus.Internal
    String getCommit();
    
    @ApiStatus.Internal
    String getCommitShort();
}
