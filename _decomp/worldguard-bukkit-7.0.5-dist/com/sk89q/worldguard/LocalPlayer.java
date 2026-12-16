// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard;

import com.google.common.annotations.Beta;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.weather.WeatherType;
import java.util.Iterator;
import com.sk89q.worldguard.domains.Association;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.List;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldedit.entity.Player;

public interface LocalPlayer extends Player, RegionAssociable
{
    boolean hasGroup(final String p0);
    
    void kick(final String p0);
    
    void ban(final String p0);
    
    default Association getAssociation(final List<ProtectedRegion> regions) {
        boolean member = false;
        for (final ProtectedRegion region : regions) {
            if (region.isOwner(this)) {
                return Association.OWNER;
            }
            if (member || !region.isMember(this)) {
                continue;
            }
            member = true;
        }
        return member ? Association.MEMBER : Association.NON_MEMBER;
    }
    
    double getHealth();
    
    void setHealth(final double p0);
    
    double getMaxHealth();
    
    double getFoodLevel();
    
    void setFoodLevel(final double p0);
    
    double getSaturation();
    
    void setSaturation(final double p0);
    
    float getExhaustion();
    
    void setExhaustion(final float p0);
    
    WeatherType getPlayerWeather();
    
    void setPlayerWeather(final WeatherType p0);
    
    void resetPlayerWeather();
    
    boolean isPlayerTimeRelative();
    
    long getPlayerTimeOffset();
    
    void setPlayerTime(final long p0, final boolean p1);
    
    void resetPlayerTime();
    
    int getFireTicks();
    
    void setFireTicks(final int p0);
    
    void setCompassTarget(final Location p0);
    
    @Beta
    void sendTitle(final String p0, final String p1);
    
    void resetFallDistance();
    
    void teleport(final Location p0, final String p1, final String p2);
}
