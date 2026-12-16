// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_21_4.object;

import net.minecraft.core.EnumDirection;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_21_R3.CraftWorld;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.Location;
import net.minecraft.world.entity.monster.EntityShulker;

public class BoxEntity extends EntityShulker
{
    public BoxEntity(final Location Location) {
        super(EntityTypes.bb, (World)((CraftWorld)Location.getWorld()).getHandle());
        this.a_(Location.getX(), Location.getY(), Location.getZ());
        this.persist = false;
        this.k(true);
        this.f(true);
        this.n(true);
        this.u(true);
        this.e(true);
        this.a(EnumDirection.b);
    }
    
    protected void bW() {
    }
    
    public boolean ek() {
        return false;
    }
}
