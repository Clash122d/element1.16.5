// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_19_3.object;

import net.minecraft.core.EnumDirection;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_19_R2.CraftWorld;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.Location;
import net.minecraft.world.entity.monster.EntityShulker;

public class BoxEntity extends EntityShulker
{
    public BoxEntity(final Location Location) {
        super(EntityTypes.aC, (World)((CraftWorld)Location.getWorld()).getHandle());
        this.f(Location.getX(), Location.getY(), Location.getZ());
        this.persist = false;
        this.j(true);
        this.e(true);
        this.m(true);
        this.s(true);
        this.d(true);
        this.a(EnumDirection.b);
    }
    
    public boolean co() {
        return false;
    }
    
    public boolean dP() {
        return false;
    }
}
