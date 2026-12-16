// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_20.object;

import net.minecraft.core.EnumDirection;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_20_R1.CraftWorld;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.Location;
import net.minecraft.world.entity.monster.EntityShulker;

public class BoxEntity extends EntityShulker
{
    public BoxEntity(final Location Location) {
        super(EntityTypes.aG, (World)((CraftWorld)Location.getWorld()).getHandle());
        this.e(Location.getX(), Location.getY(), Location.getZ());
        this.persist = false;
        this.j(true);
        this.e(true);
        this.m(true);
        this.t(true);
        this.d(true);
        this.a(EnumDirection.b);
    }
    
    public boolean cq() {
        return false;
    }
    
    public boolean dW() {
        return false;
    }
}
