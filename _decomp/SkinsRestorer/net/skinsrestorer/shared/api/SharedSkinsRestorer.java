// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.api;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.builddata.BuildData;
import net.skinsrestorer.api.event.EventBus;
import net.skinsrestorer.api.property.SkinApplier;
import net.skinsrestorer.shared.api.event.EventBusImpl;
import net.skinsrestorer.api.connections.MineSkinAPI;
import net.skinsrestorer.api.connections.MojangAPI;
import net.skinsrestorer.api.storage.CacheStorage;
import net.skinsrestorer.api.storage.PlayerStorage;
import net.skinsrestorer.api.storage.SkinStorage;
import net.skinsrestorer.api.SkinsRestorer;

public class SharedSkinsRestorer implements SkinsRestorer
{
    private final SkinStorage skinStorage;
    private final PlayerStorage playerStorage;
    private final CacheStorage cacheStorage;
    private final MojangAPI mojangAPI;
    private final MineSkinAPI mineSkinAPI;
    private final SharedSkinApplier<?> skinApplier;
    private final EventBusImpl eventBus;
    
    @Override
    public <P> SkinApplier<P> getSkinApplier(final Class<P> playerClass) {
        if (!this.skinApplier.accepts(playerClass)) {
            throw new IllegalArgumentException("Unsupported player class: " + (Object)playerClass.getName());
        }
        return (SkinApplier<P>)this.skinApplier;
    }
    
    @Override
    public EventBus getEventBus() {
        return this.eventBus;
    }
    
    @Override
    public String getVersion() {
        return "15.0.13";
    }
    
    @Override
    public String getCommit() {
        return "8e4c6e289e04613fea6eae08d1e18d75a27b9427";
    }
    
    @Override
    public String getCommitShort() {
        return BuildData.COMMIT_SHORT;
    }
    
    @Inject
    public SharedSkinsRestorer(final SkinStorage skinStorage, final PlayerStorage playerStorage, final CacheStorage cacheStorage, final MojangAPI mojangAPI, final MineSkinAPI mineSkinAPI, final SharedSkinApplier<?> skinApplier, final EventBusImpl eventBus) {
        this.skinStorage = skinStorage;
        this.playerStorage = playerStorage;
        this.cacheStorage = cacheStorage;
        this.mojangAPI = mojangAPI;
        this.mineSkinAPI = mineSkinAPI;
        this.skinApplier = skinApplier;
        this.eventBus = eventBus;
    }
    
    @Override
    public SkinStorage getSkinStorage() {
        return this.skinStorage;
    }
    
    @Override
    public PlayerStorage getPlayerStorage() {
        return this.playerStorage;
    }
    
    @Override
    public CacheStorage getCacheStorage() {
        return this.cacheStorage;
    }
    
    @Override
    public MojangAPI getMojangAPI() {
        return this.mojangAPI;
    }
    
    @Override
    public MineSkinAPI getMineSkinAPI() {
        return this.mineSkinAPI;
    }
}
