// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.serializeddata;

import java.util.HashMap;

public class PlayerData
{
    private BlockLocation pos1;
    private BlockLocation pos2;
    private boolean portalVisible;
    private boolean destiVisible;
    private transient String inPortal;
    private transient long joinCooldown;
    private transient long portalBlockCooldown;
    private HashMap<String, Long> perPortalCooldowns;
    private String selectedPortal;
    
    public PlayerData() {
        this.portalVisible = false;
        this.inPortal = null;
        this.perPortalCooldowns = new HashMap<String, Long>();
    }
    
    public BlockLocation getPos1() {
        return this.pos1;
    }
    
    public void setPos1(final BlockLocation pos1) {
        this.pos1 = pos1;
    }
    
    public BlockLocation getPos2() {
        return this.pos2;
    }
    
    public void setPos2(final BlockLocation pos2) {
        this.pos2 = pos2;
    }
    
    public long getJoinCooldownLeft() {
        return this.joinCooldown - System.currentTimeMillis();
    }
    
    public void setJoinCooldown(final long joinCooldown) {
        this.joinCooldown = System.currentTimeMillis() + joinCooldown;
    }
    
    public String getSelectedPortal() {
        return this.selectedPortal;
    }
    
    public void setSelectedPortal(final String selectedPortal) {
        this.selectedPortal = selectedPortal;
    }
    
    public boolean isPortalVisible() {
        return this.portalVisible;
    }
    
    public void setPortalVisible(final boolean showPortals) {
        this.portalVisible = showPortals;
    }
    
    public boolean isDestiVisible() {
        return this.destiVisible;
    }
    
    public void setDestiVisible(final boolean destiVisible) {
        this.destiVisible = destiVisible;
    }
    
    public String inPortal() {
        return this.inPortal;
    }
    
    public void setInPortal(final String inPortal) {
        this.inPortal = inPortal;
    }
    
    public void setPortalBlockCooldown(final long portalBlockCooldown) {
        this.portalBlockCooldown = System.currentTimeMillis() + portalBlockCooldown;
    }
    
    public boolean hasJoinCooldown() {
        return System.currentTimeMillis() < this.joinCooldown;
    }
    
    public boolean getPortalBlockCooldown() {
        return System.currentTimeMillis() < this.portalBlockCooldown;
    }
    
    public void setPortalCooldown(final String portalName, final long cooldown) {
        this.perPortalCooldowns.put(portalName, System.currentTimeMillis() + cooldown);
    }
    
    public boolean hasPortalCooldown(final String portalName) {
        return this.perPortalCooldowns.containsKey(portalName) && System.currentTimeMillis() < this.perPortalCooldowns.get(portalName);
    }
    
    public double getPortalCooldownLeft(final String portalName) {
        return (double)(this.perPortalCooldowns.get(portalName) - System.currentTimeMillis());
    }
    
    public void setNotInPortal() {
        this.inPortal = null;
    }
}
