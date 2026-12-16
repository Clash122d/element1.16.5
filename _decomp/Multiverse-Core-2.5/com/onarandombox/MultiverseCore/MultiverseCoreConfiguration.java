// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore;

import com.dumptruckman.minecraft.util.Logging;
import me.main__.util.SerializationConfig.NoSuchPropertyException;
import java.util.Map;
import me.main__.util.SerializationConfig.Property;
import com.onarandombox.MultiverseCore.api.MultiverseCoreConfig;
import me.main__.util.SerializationConfig.SerializationConfig;

public class MultiverseCoreConfiguration extends SerializationConfig implements MultiverseCoreConfig
{
    private static MultiverseCoreConfiguration instance;
    @Property
    private volatile boolean enforceaccess;
    @Property
    private volatile boolean prefixchat;
    @Property
    private volatile String prefixchatformat;
    @Property
    private volatile boolean useasyncchat;
    @Property
    private volatile boolean teleportintercept;
    @Property
    private volatile boolean firstspawnoverride;
    @Property
    private volatile boolean displaypermerrors;
    @Property
    private volatile int globaldebug;
    @Property
    private volatile boolean silentstart;
    @Property
    private volatile int messagecooldown;
    @Property
    private volatile double version;
    @Property
    private volatile String firstspawnworld;
    @Property
    private volatile int teleportcooldown;
    @Property
    private volatile boolean defaultportalsearch;
    @Property
    private volatile int portalsearchradius;
    
    public static void setInstance(final MultiverseCoreConfiguration instance) {
        MultiverseCoreConfiguration.instance = instance;
    }
    
    public static boolean isSet() {
        return MultiverseCoreConfiguration.instance != null;
    }
    
    public static MultiverseCoreConfiguration getInstance() {
        if (MultiverseCoreConfiguration.instance == null) {
            throw new IllegalStateException("The instance wasn't set!");
        }
        return MultiverseCoreConfiguration.instance;
    }
    
    public MultiverseCoreConfiguration() {
        setInstance(this);
    }
    
    public MultiverseCoreConfiguration(final Map<String, Object> values) {
        super(values);
        setInstance(this);
    }
    
    @Override
    protected void setDefaults() {
        this.enforceaccess = false;
        this.useasyncchat = true;
        this.prefixchat = true;
        this.prefixchatformat = "[%world%]%chat%";
        this.teleportintercept = true;
        this.firstspawnoverride = true;
        this.displaypermerrors = true;
        this.globaldebug = 0;
        this.messagecooldown = 5000;
        this.teleportcooldown = 1000;
        this.version = 2.9;
        this.silentstart = false;
        this.defaultportalsearch = false;
        this.portalsearchradius = 128;
    }
    
    @Override
    public boolean setConfigProperty(final String property, final String value) {
        try {
            return this.setProperty(property, value, true);
        }
        catch (final NoSuchPropertyException e) {
            return false;
        }
    }
    
    @Override
    public boolean getEnforceAccess() {
        return this.enforceaccess;
    }
    
    @Override
    public void setEnforceAccess(final boolean enforceAccess) {
        this.enforceaccess = enforceAccess;
    }
    
    @Override
    public boolean getPrefixChat() {
        return this.prefixchat;
    }
    
    @Override
    public void setPrefixChat(final boolean prefixChat) {
        this.prefixchat = prefixChat;
    }
    
    @Override
    public String getPrefixChatFormat() {
        return this.prefixchatformat;
    }
    
    @Override
    public void setPrefixChatFormat(final String prefixChatFormat) {
        this.prefixchatformat = prefixChatFormat;
    }
    
    @Override
    public boolean getTeleportIntercept() {
        return this.teleportintercept;
    }
    
    @Override
    public void setTeleportIntercept(final boolean teleportIntercept) {
        this.teleportintercept = teleportIntercept;
    }
    
    @Override
    public boolean getFirstSpawnOverride() {
        return this.firstspawnoverride;
    }
    
    @Override
    public void setFirstSpawnOverride(final boolean firstSpawnOverride) {
        this.firstspawnoverride = firstSpawnOverride;
    }
    
    @Override
    public boolean getDisplayPermErrors() {
        return this.displaypermerrors;
    }
    
    @Override
    public void setDisplayPermErrors(final boolean displayPermErrors) {
        this.displaypermerrors = displayPermErrors;
    }
    
    @Override
    public int getGlobalDebug() {
        return this.globaldebug;
    }
    
    @Override
    public void setGlobalDebug(final int globalDebug) {
        Logging.setDebugLevel(this.globaldebug = globalDebug);
    }
    
    @Override
    public int getMessageCooldown() {
        return this.messagecooldown;
    }
    
    @Override
    public void setMessageCooldown(final int messageCooldown) {
        this.messagecooldown = messageCooldown;
    }
    
    @Override
    public double getVersion() {
        return this.version;
    }
    
    @Override
    public void setVersion(final int version) {
        this.version = version;
    }
    
    @Override
    public String getFirstSpawnWorld() {
        return this.firstspawnworld;
    }
    
    @Override
    public void setFirstSpawnWorld(final String firstSpawnWorld) {
        this.firstspawnworld = firstSpawnWorld;
    }
    
    @Override
    public int getTeleportCooldown() {
        return this.teleportcooldown;
    }
    
    @Override
    public void setTeleportCooldown(final int teleportCooldown) {
        this.teleportcooldown = teleportCooldown;
    }
    
    @Override
    public void setUseAsyncChat(final boolean useAsyncChat) {
        this.useasyncchat = useAsyncChat;
    }
    
    @Override
    public boolean getUseAsyncChat() {
        return this.useasyncchat;
    }
    
    @Override
    public void setSilentStart(final boolean silentStart) {
        Logging.setShowingConfig(!silentStart);
        this.silentstart = silentStart;
    }
    
    @Override
    public boolean getSilentStart() {
        return this.silentstart;
    }
    
    @Override
    public void setUseDefaultPortalSearch(final boolean useDefaultPortalSearch) {
        this.defaultportalsearch = useDefaultPortalSearch;
    }
    
    @Override
    public boolean isUsingDefaultPortalSearch() {
        return this.defaultportalsearch;
    }
    
    @Override
    public void setPortalSearchRadius(final int searchRadius) {
        this.portalsearchradius = searchRadius;
    }
    
    @Override
    public int getPortalSearchRadius() {
        return this.portalsearchradius;
    }
}
