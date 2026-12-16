// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Skins;

import java.util.UUID;

public class CMISkin
{
    private String name;
    private UUID uuid;
    private String skin;
    private String signature;
    private Long lastUpdate;
    
    public CMISkin(final String name, final UUID uuid, final String skin, final String signature) {
        this.lastUpdate = 0L;
        this.name = name;
        this.uuid = uuid;
        this.skin = skin;
        this.signature = signature;
    }
    
    public String getSkin() {
        return this.skin;
    }
    
    public void setSkin(final String skin) {
        this.skin = skin;
    }
    
    public String getSignature() {
        return this.signature;
    }
    
    public void setSignature(final String signature) {
        this.signature = signature;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public UUID getUuid() {
        return this.uuid;
    }
    
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    public Long getLastUpdate() {
        return this.lastUpdate;
    }
    
    public void setLastUpdate(final Long lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
