// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.util;

import dev.geco.gsit.object.IGCrawl;
import dev.geco.gsit.object.IGPose;
import org.bukkit.entity.Pose;
import dev.geco.gsit.object.GSeat;
import java.util.UUID;
import java.util.Set;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public interface IEntityUtil
{
    void setEntityLocation(final Entity p0, final Location p1);
    
    boolean isSitLocationValid(final Location p0);
    
    boolean isPlayerSitLocationValid(final Location p0);
    
    Entity createSeatEntity(final Location p0, final Entity p1, final boolean p2);
    
    Set<UUID> createPlayerSeatEntities(final Player p0, final Player p1);
    
    IGPose createPose(final GSeat p0, final Pose p1);
    
    IGCrawl createCrawl(final Player p0);
}
