// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_20_5.object;

import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_20_R4.CraftWorld;
import org.bukkit.Location;
import net.minecraft.world.entity.EntityAreaEffectCloud;

public class PlayerSeatEntity extends EntityAreaEffectCloud
{
    public PlayerSeatEntity(final Location location) {
        super((World)((CraftWorld)location.getWorld()).getHandle(), location.getX(), location.getY(), location.getZ());
        this.persist = false;
        this.a(0.0f);
        this.a(Integer.MAX_VALUE);
        this.f(true);
        this.n(true);
        this.a("GSit_PlayerSeatEntity");
    }
    
    public void l() {
    }
    
    public boolean cw() {
        return false;
    }
    
    public boolean bT() {
        return false;
    }
}
