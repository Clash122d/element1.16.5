// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.setting;

import lombok.Generated;
import org.bukkit.Location;

public class CachedInfo
{
    private Location location;
    private String duelzone;
    
    public CachedInfo(final Location location, final String duelzone) {
        this.location = location;
        this.duelzone = duelzone;
    }
    
    CachedInfo() {
        this(null, null);
    }
    
    @Generated
    public Location getLocation() {
        return this.location;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Generated
    public String getDuelzone() {
        return this.duelzone;
    }
    
    @Generated
    public void setDuelzone(final String duelzone) {
        this.duelzone = duelzone;
    }
}
