// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Ambient;
import org.bukkit.entity.WaterMob;
import org.bukkit.entity.Snowman;
import org.bukkit.entity.NPC;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Player;
import org.bukkit.entity.Slime;
import org.bukkit.entity.Flying;
import org.bukkit.entity.ComplexLivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Entity;

public enum dB
{
    HOSTILE, 
    PLAYERS, 
    PASSIVE;
    
    public static dB H(final Entity entity) {
        if (entity instanceof Monster || entity instanceof ComplexLivingEntity || entity instanceof Flying || entity instanceof Slime) {
            return dB.HOSTILE;
        }
        if (entity instanceof Player) {
            return dB.PLAYERS;
        }
        if (entity instanceof Animals || entity instanceof NPC || entity instanceof Snowman || entity instanceof WaterMob || entity instanceof Ambient) {
            return dB.PASSIVE;
        }
        return null;
    }
    
    public static dB aP(final String s) {
        try {
            return valueOf(s);
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
