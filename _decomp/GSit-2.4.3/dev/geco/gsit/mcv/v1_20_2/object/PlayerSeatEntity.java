// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_20_2.object;

import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_20_R2.CraftWorld;
import org.bukkit.Location;
import net.minecraft.world.entity.EntityAreaEffectCloud;

public class PlayerSeatEntity extends EntityAreaEffectCloud
{
    public PlayerSeatEntity(final Location location) {
        super((World)((CraftWorld)location.getWorld()).getHandle(), location.getX(), location.getY(), location.getZ());
        this.persist = false;
        this.a(0.0f);
        this.b(Integer.MAX_VALUE);
        this.e(true);
        this.m(true);
        this.a("GSit_PlayerSeatEntity");
    }
    
    public void l() {
    }
    
    public boolean cs() {
        return false;
    }
    
    public boolean bP() {
        return false;
    }
}
