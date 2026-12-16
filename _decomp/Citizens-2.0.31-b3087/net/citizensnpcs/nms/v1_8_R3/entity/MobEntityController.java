// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.entity;

import net.citizensnpcs.util.NMS;
import java.util.WeakHashMap;
import net.minecraft.server.v1_8_R3.World;
import org.bukkit.Material;
import net.citizensnpcs.trait.ScoreboardTrait;
import net.citizensnpcs.Settings;
import org.bukkit.block.BlockFace;
import net.citizensnpcs.nms.v1_8_R3.util.NMSImpl;
import net.minecraft.server.v1_8_R3.PathfinderGoalSelector;
import net.minecraft.server.v1_8_R3.EntityInsentient;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import java.lang.reflect.Field;
import java.util.Map;
import java.lang.reflect.Constructor;
import net.citizensnpcs.npc.AbstractEntityController;

public abstract class MobEntityController extends AbstractEntityController
{
    private final Constructor<?> constructor;
    private static final Map<Class<?>, Constructor<?>> CONSTRUCTOR_CACHE;
    private static final Field UUID_FIELD;
    
    protected MobEntityController(final Class<?> clazz) {
        super(clazz);
        this.constructor = getConstructor(clazz);
    }
    
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final net.minecraft.server.v1_8_R3.Entity entity = this.createEntityFromClass(((CraftWorld)at.getWorld()).getHandle(), npc);
        if (entity instanceof EntityInsentient) {
            NMSImpl.clearGoals(((EntityInsentient)entity).goalSelector, ((EntityInsentient)entity).targetSelector);
        }
        entity.setPositionRotation(at.getX(), at.getY(), at.getZ(), at.getYaw(), at.getPitch());
        if (npc != null) {
            final Material beneath = at.getBlock().getRelative(BlockFace.DOWN).getType();
            if (beneath.isSolid()) {
                entity.onGround = true;
            }
            try {
                MobEntityController.UUID_FIELD.set(entity, npc.getUniqueId());
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            if (Settings.Setting.USE_SCOREBOARD_TEAMS.asBoolean()) {
                npc.getOrAddTrait(ScoreboardTrait.class).createTeam(npc.getUniqueId().toString());
            }
        }
        return (Entity)entity.getBukkitEntity();
    }
    
    private net.minecraft.server.v1_8_R3.Entity createEntityFromClass(final Object... args) {
        try {
            return (net.minecraft.server.v1_8_R3.Entity)this.constructor.newInstance(args);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    private static Constructor<?> getConstructor(final Class<?> clazz) {
        Constructor<?> constructor = MobEntityController.CONSTRUCTOR_CACHE.get(clazz);
        if (constructor != null) {
            return constructor;
        }
        try {
            MobEntityController.CONSTRUCTOR_CACHE.put(clazz, constructor = clazz.getConstructor(World.class, NPC.class));
            return constructor;
        }
        catch (final Exception ex) {
            throw new IllegalStateException("unable to find an entity constructor");
        }
    }
    
    static {
        CONSTRUCTOR_CACHE = new WeakHashMap<Class<?>, Constructor<?>>();
        UUID_FIELD = NMS.getField(net.minecraft.server.v1_8_R3.Entity.class, "uniqueID");
    }
}
