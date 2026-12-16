// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.mcv.v1_21_6.object;

import net.minecraft.core.Holder;
import net.minecraft.world.level.gameevent.GameEvent;
import java.util.Collection;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.world.entity.Entity;
import java.util.ArrayList;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_21_R5.CraftWorld;
import org.bukkit.Location;
import java.lang.reflect.Field;
import net.minecraft.world.entity.EntityAreaEffectCloud;

public class PlayerSeatEntity extends EntityAreaEffectCloud
{
    private final Field vehicle;
    
    public PlayerSeatEntity(final Location location) {
        super((World)((CraftWorld)location.getWorld()).getHandle(), location.getX(), location.getY(), location.getZ());
        this.persist = false;
        this.a(0.0f);
        this.a(Integer.MAX_VALUE);
        this.g(true);
        this.n(true);
        this.a("GSit_PlayerSeatEntity");
        final List<Field> vehicleList = new ArrayList<Field>();
        for (final Field field : Entity.class.getDeclaredFields()) {
            if (field.getType().equals(Entity.class)) {
                vehicleList.add(field);
            }
        }
        (this.vehicle = vehicleList.getFirst()).setAccessible(true);
    }
    
    public void g() {
    }
    
    protected void bZ() {
    }
    
    public boolean ce() {
        return false;
    }
    
    public void setVehicle(final Entity vehicle) {
        try {
            this.vehicle.set(this, vehicle);
        }
        catch (final Throwable t) {}
        if (vehicle.aR.isEmpty()) {
            vehicle.aR = ImmutableList.of((Object)this);
        }
        else {
            final List<Entity> list = Lists.newArrayList((Iterable)vehicle.aR);
            list.add((Entity)this);
            vehicle.aR = ImmutableList.copyOf((Collection)list);
        }
        vehicle.a((Holder)GameEvent.s, (Entity)this);
    }
}
