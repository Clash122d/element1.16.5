// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.repository.impl;

import com.sekwah.advancedportals.core.serializeddata.config.CommandPortalConfig;
import com.sekwah.advancedportals.core.serializeddata.DataStorage;
import com.sekwah.advancedportals.core.serializeddata.config.Config;
import java.util.HashMap;
import com.sekwah.advancedportals.shadowed.inject.Singleton;
import com.sekwah.advancedportals.core.repository.ConfigRepository;

@Singleton
public class ConfigRepositoryImpl implements ConfigRepository
{
    private HashMap<String, Config> configs;
    private Config config;
    private DataStorage dataStorage;
    
    public ConfigRepositoryImpl() {
        this.configs = new HashMap<String, Config>();
    }
    
    public <T> T getValue(final String output) {
        try {
            return (T)this.configs.get(output);
        }
        catch (final ClassCastException ex) {
            return null;
        }
    }
    
    @Override
    public boolean getUseOnlySpecialAxe() {
        return this.config.useOnlySpecialAxe;
    }
    
    @Override
    public String getTranslation() {
        return this.config.translationFile;
    }
    
    @Override
    public String getSelectorMaterial() {
        return this.config.selectorMaterial;
    }
    
    @Override
    public int getShowVisibleRange() {
        return this.config.showVisibleRange;
    }
    
    @Override
    public int maxPortalVisualisationSize() {
        return this.config.maxPortalVisualisationSize;
    }
    
    @Override
    public int maxSelectionVisualisationSize() {
        return this.config.maxSelectionVisualisationSize;
    }
    
    @Override
    public String getDefaultTriggerBlock() {
        return this.config.defaultTriggerBlock;
    }
    
    @Override
    public boolean isProtectionActive() {
        return this.config.portalProtection;
    }
    
    @Override
    public int getProtectionRadius() {
        return this.config.portalProtectionRadius;
    }
    
    @Override
    public boolean getStopWaterFlow() {
        return this.config.stopWaterFlow;
    }
    
    @Override
    public boolean getPortalProtection() {
        return this.config.portalProtection;
    }
    
    @Override
    public long getPortalCooldown() {
        return this.config.joinCooldown;
    }
    
    @Override
    public double getThrowbackStrength() {
        return this.config.throwbackStrength;
    }
    
    @Override
    public String getWarpSound() {
        return this.config.warpEffect.soundEffect;
    }
    
    @Override
    public String getWarpVisual() {
        return this.config.warpEffect.visualEffect;
    }
    
    @Override
    public boolean getWarpEffectEnabled() {
        return this.config.warpEffect.enabled;
    }
    
    @Override
    public boolean getEnableProxySupport() {
        return this.config.enableProxySupport;
    }
    
    @Override
    public boolean getDisableGatewayBeam() {
        return this.config.disableGatewayBeam;
    }
    
    @Override
    public void loadConfig(final DataStorage dataStorage) {
        this.dataStorage = dataStorage;
        this.config = dataStorage.loadFile(Config.class, "config.yaml");
        if (this.config == null) {
            this.config = new Config();
        }
    }
    
    @Override
    public boolean playFailSound() {
        return this.config.playFailSound;
    }
    
    @Override
    public boolean getDisablePhysicsEvents() {
        return this.config.disablePhysicsEvents;
    }
    
    @Override
    public boolean blockSpectatorMode() {
        return this.config.blockSpectatorMode;
    }
    
    @Override
    public CommandPortalConfig getCommandPortals() {
        return this.config.commandPortals;
    }
    
    @Override
    public boolean warpMessageOnActionBar() {
        return this.config.warpMessageOnActionBar;
    }
    
    @Override
    public boolean warpMessageInChat() {
        return this.config.warpMessageInChat;
    }
    
    @Override
    public void storeConfig() {
        this.dataStorage.storeFile(this.config, "config.yaml");
    }
    
    @Override
    public void importConfig(final Config config) {
        this.config = config;
        this.storeConfig();
    }
}
