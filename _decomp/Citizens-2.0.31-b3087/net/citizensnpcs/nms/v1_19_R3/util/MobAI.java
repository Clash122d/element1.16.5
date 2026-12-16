// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

import com.google.common.collect.Maps;
import net.citizensnpcs.Settings;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.level.pathfinder.PathType;
import java.util.Map;
import net.minecraft.world.entity.ai.control.ControllerJump;
import org.bukkit.entity.Entity;

public interface MobAI
{
    Entity getBukkitEntity();
    
    ControllerJump getJumpControl();
    
    Map<PathType, Float> getMalus();
    
    ControllerMove getMoveControl();
    
    NavigationAbstract getNavigation();
    
    default float getPathfindingMalus(final PathType var1) {
        final Map<PathType, Float> malus = this.getMalus();
        return malus.containsKey(var1) ? malus.get(var1) : var1.a();
    }
    
    default void setPathfindingMalus(final PathType water, final float oldWaterCost) {
        this.getMalus().put(water, oldWaterCost);
    }
    
    default void tickAI() {
        this.getJumpControl().b();
        this.getMoveControl().a();
        final NavigationAbstract nav = this.getNavigation();
        if (!nav.l()) {
            nav.c();
        }
    }
    
    default void updatePathfindingRange(final float range) {
        ((EntityLiving)NMSImpl.getHandle(this.getBukkitEntity())).a(GenericAttributes.b).a((double)range);
    }
    
    default MobAI from(final net.minecraft.world.entity.Entity handle) {
        if (handle instanceof EntityInsentient) {
            final EntityInsentient mob = (EntityInsentient)handle;
            return new MobAI() {
                @Override
                public Entity getBukkitEntity() {
                    return (Entity)mob.getBukkitEntity();
                }
                
                @Override
                public ControllerJump getJumpControl() {
                    return mob.E();
                }
                
                @Override
                public Map<PathType, Float> getMalus() {
                    return null;
                }
                
                @Override
                public ControllerMove getMoveControl() {
                    return mob.D();
                }
                
                @Override
                public NavigationAbstract getNavigation() {
                    return mob.G();
                }
                
                @Override
                public float getPathfindingMalus(final PathType var1) {
                    return mob.a(var1);
                }
                
                @Override
                public void setPathfindingMalus(final PathType water, final float oldWaterCost) {
                    mob.a(water, oldWaterCost);
                }
                
                @Override
                public void tickAI() {
                    mob.I().a();
                    mob.G().c();
                    mob.D().a();
                    mob.C().a();
                    mob.E().b();
                }
            };
        }
        if (handle instanceof MobAI) {
            return (MobAI)handle;
        }
        return null;
    }
    
    public static class BasicMobAI implements MobAI
    {
        private final EntityJumpControl controllerJump;
        private final EntityMoveControl controllerMove;
        private final EntityLiving entity;
        private final Map<PathType, Float> malus;
        private final EntityNavigation navigation;
        
        public BasicMobAI(final EntityLiving entity) {
            NMSImpl.setAttribute(this.entity = entity, GenericAttributes.b, Settings.Setting.DEFAULT_PATHFINDING_RANGE.asDouble());
            entity.a(GenericAttributes.d).a(0.3);
            this.controllerJump = new EntityJumpControl(entity);
            this.controllerMove = new EntityMoveControl(entity);
            this.navigation = new EntityNavigation(entity, entity.H);
            this.malus = Maps.newEnumMap((Class)PathType.class);
        }
        
        @Override
        public Entity getBukkitEntity() {
            return (Entity)this.entity.getBukkitEntity();
        }
        
        @Override
        public ControllerJump getJumpControl() {
            return this.controllerJump;
        }
        
        @Override
        public Map<PathType, Float> getMalus() {
            return this.malus;
        }
        
        @Override
        public ControllerMove getMoveControl() {
            return this.controllerMove;
        }
        
        @Override
        public NavigationAbstract getNavigation() {
            return this.navigation;
        }
    }
    
    public interface ForwardingMobAI extends MobAI
    {
        MobAI getAI();
        
        default Entity getBukkitEntity() {
            return this.getAI().getBukkitEntity();
        }
        
        default ControllerJump getJumpControl() {
            return this.getAI().getJumpControl();
        }
        
        default Map<PathType, Float> getMalus() {
            return this.getAI().getMalus();
        }
        
        default ControllerMove getMoveControl() {
            return this.getAI().getMoveControl();
        }
        
        default NavigationAbstract getNavigation() {
            return this.getAI().getNavigation();
        }
    }
}
