// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.serializeddata.config;

public class Config
{
    public boolean useOnlySpecialAxe;
    public String selectorMaterial;
    public boolean portalProtection;
    public int portalProtectionRadius;
    public String defaultTriggerBlock;
    public boolean stopWaterFlow;
    public int joinCooldown;
    public String translationFile;
    public int showVisibleRange;
    public boolean disablePhysicsEvents;
    public boolean blockSpectatorMode;
    public int maxPortalVisualisationSize;
    public int maxSelectionVisualisationSize;
    public double throwbackStrength;
    public boolean playFailSound;
    public boolean warpMessageOnActionBar;
    public boolean warpMessageInChat;
    public CommandPortalConfig commandPortals;
    public boolean enableProxySupport;
    public WarpEffectConfig warpEffect;
    public boolean disableGatewayBeam;
    
    public Config() {
        this.useOnlySpecialAxe = true;
        this.selectorMaterial = "IRON_AXE";
        this.portalProtection = true;
        this.portalProtectionRadius = 5;
        this.defaultTriggerBlock = "NETHER_PORTAL";
        this.stopWaterFlow = true;
        this.joinCooldown = 5;
        this.translationFile = "en_GB";
        this.showVisibleRange = 50;
        this.disablePhysicsEvents = true;
        this.blockSpectatorMode = true;
        this.maxPortalVisualisationSize = 1000;
        this.maxSelectionVisualisationSize = 9000;
        this.throwbackStrength = 0.7;
        this.playFailSound = true;
        this.warpMessageOnActionBar = true;
        this.warpMessageInChat = false;
        this.commandPortals = new CommandPortalConfig();
        this.enableProxySupport = false;
        this.warpEffect = new WarpEffectConfig();
        this.disableGatewayBeam = true;
    }
}
