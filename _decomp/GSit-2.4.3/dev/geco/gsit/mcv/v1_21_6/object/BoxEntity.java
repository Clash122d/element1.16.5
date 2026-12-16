// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_21_6.object;

import net.minecraft.core.EnumDirection;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_21_R5.CraftWorld;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.Location;
import net.minecraft.world.entity.monster.EntityShulker;

public class BoxEntity extends EntityShulker
{
    public BoxEntity(final Location Location) {
        super(EntityTypes.be, (World)((CraftWorld)Location.getWorld()).getHandle());
        this.a_(Location.getX(), Location.getY(), Location.getZ());
        this.persist = false;
        this.l(true);
        this.g(true);
        this.n(true);
        this.u(true);
        this.f(true);
        this.a(EnumDirection.b);
    }
    
    protected void bZ() {
    }
    
    public boolean er() {
        return false;
    }
}
