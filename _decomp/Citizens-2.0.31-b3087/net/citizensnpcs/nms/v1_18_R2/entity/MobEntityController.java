// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity;

import java.util.WeakHashMap;
import net.minecraft.world.level.World;
import org.bukkit.Material;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.trait.ScoreboardTrait;
import net.citizensnpcs.Settings;
import org.bukkit.block.BlockFace;
import net.citizensnpcs.nms.v1_18_R2.util.PitchableLookControl;
import net.minecraft.world.entity.ai.control.ControllerLook;
import net.minecraft.world.entity.ai.goal.PathfinderGoalSelector;
import net.minecraft.world.entity.EntityInsentient;
import org.bukkit.craftbukkit.v1_18_R2.CraftWorld;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import java.lang.reflect.Constructor;
import java.util.Map;
import net.citizensnpcs.npc.AbstractEntityController;

public abstract class MobEntityController extends AbstractEntityController
{
    private final Class<?> clazz;
    private static final Map<Class<?>, Constructor<?>> CONSTRUCTOR_CACHE;
    
    protected MobEntityController(final Class<?> clazz) {
        super(clazz);
        this.clazz = clazz;
    }
    
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final EntityTypes<?> type = NMSImpl.getEntityType(this.clazz);
        final net.minecraft.world.entity.Entity entity = this.createEntityFromClass(type, ((CraftWorld)at.getWorld()).getHandle(), npc);
        if (entity instanceof EntityInsentient) {
            NMSImpl.clearGoals(npc, ((EntityInsentient)entity).bQ, ((EntityInsentient)entity).bR);
            final EntityInsentient mob = (EntityInsentient)entity;
            if (mob.z().getClass() == ControllerLook.class) {
                NMSImpl.setLookControl(mob, new PitchableLookControl(mob));
            }
        }
        entity.a(at.getX(), at.getY(), at.getZ(), at.getYaw(), at.getPitch());
        if (npc != null) {
            final Material beneath = at.getBlock().getRelative(BlockFace.DOWN).getType();
            if (beneath.isSolid()) {
                entity.c(true);
            }
            entity.a_(npc.getUniqueId());
            if (Settings.Setting.USE_SCOREBOARD_TEAMS.asBoolean()) {
                npc.getOrAddTrait(ScoreboardTrait.class).createTeam(npc.getUniqueId().toString());
            }
        }
        return (Entity)entity.getBukkitEntity();
    }
    
    private net.minecraft.world.entity.Entity createEntityFromClass(final Object... args) {
        try {
            return (net.minecraft.world.entity.Entity)getConstructor(this.clazz).newInstance(args);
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
            MobEntityController.CONSTRUCTOR_CACHE.put(clazz, constructor = clazz.getConstructor(EntityTypes.class, World.class, NPC.class));
            return constructor;
        }
        catch (final Exception ex) {
            throw new IllegalStateException("unable to find an entity constructor");
        }
    }
    
    static {
        CONSTRUCTOR_CACHE = new WeakHashMap<Class<?>, Constructor<?>>();
    }
}
