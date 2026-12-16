// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.object;

import org.bukkit.entity.Pose;
import org.bukkit.entity.Player;

public interface IGPose
{
    void spawn();
    
    void remove();
    
    GSeat getSeat();
    
    Player getPlayer();
    
    Pose getPose();
}
