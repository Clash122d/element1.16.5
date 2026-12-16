// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.api;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class ArmorStandManager
{
    private Map<String, ArmorStand> armorStands;
    
    public ArmorStandManager() {
        this.armorStands = new LinkedHashMap<String, ArmorStand>();
    }
    
    public void addArmorStand(final String name, final ArmorStand as) {
        this.armorStands.put(name, as);
    }
    
    public void removeArmorStand(final String name) {
        this.armorStands.remove(name);
    }
    
    public void spawn(final TabPlayer viewer) {
        if (viewer.getVersion().getMinorVersion() < 8) {
            return;
        }
        this.getArmorStands().forEach(a -> a.spawn(viewer));
    }
    
    public void sneak(final boolean sneaking) {
        this.getArmorStands().forEach(a -> a.sneak(sneaking));
    }
    
    public void teleport() {
        this.getArmorStands().forEach(a -> a.teleport());
    }
    
    public void teleport(final TabPlayer viewer) {
        this.getArmorStands().forEach(a -> a.teleport(viewer));
    }
    
    public void refresh() {
        this.getArmorStands().forEach(a -> a.refresh());
    }
    
    public void updateVisibility() {
        this.getArmorStands().forEach(a -> a.updateVisibility());
    }
    
    public void unregisterPlayer(final TabPlayer viewer) {
        this.getArmorStands().forEach(a -> a.removeFromRegistered(viewer));
    }
    
    public void destroy() {
        this.getArmorStands().forEach(a -> a.destroy());
    }
    
    public void destroy(final TabPlayer viewer) {
        this.getArmorStands().forEach(a -> a.destroy(viewer));
    }
    
    public boolean hasArmorStandWithID(final int entityId) {
        for (final ArmorStand as : this.getArmorStands()) {
            if (as.getEntityId() == entityId) {
                return true;
            }
        }
        return false;
    }
    
    public Collection<ArmorStand> getArmorStands() {
        return new ArrayList<ArmorStand>(this.armorStands.values());
    }
}
