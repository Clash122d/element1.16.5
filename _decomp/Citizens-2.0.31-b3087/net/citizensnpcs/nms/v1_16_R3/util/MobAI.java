// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import com.google.common.collect.Maps;
import net.citizensnpcs.Settings;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import net.minecraft.server.v1_16_R3.GenericAttributes;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.NavigationAbstract;
import net.minecraft.server.v1_16_R3.ControllerMove;
import net.minecraft.server.v1_16_R3.PathType;
import java.util.Map;
import net.minecraft.server.v1_16_R3.ControllerJump;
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
        final NavigationAbstract navigation = this.getNavigation();
        if (!NMSImpl.isNavigationFinished(navigation)) {
            NMSImpl.updateNavigation(navigation);
        }
    }
    
    default void updatePathfindingRange(final float range) {
        ((EntityLiving)NMSImpl.getHandle(this.getBukkitEntity())).getAttributeInstance(GenericAttributes.FOLLOW_RANGE).setValue((double)range);
    }
    
    default MobAI from(final net.minecraft.server.v1_16_R3.Entity handle) {
        if (handle instanceof EntityInsentient) {
            final EntityInsentient mob = (EntityInsentient)handle;
            return new MobAI() {
                @Override
                public Entity getBukkitEntity() {
                    return (Entity)mob.getBukkitEntity();
                }
                
                @Override
                public ControllerJump getJumpControl() {
                    return mob.getControllerJump();
                }
                
                @Override
                public Map<PathType, Float> getMalus() {
                    return null;
                }
                
                @Override
                public ControllerMove getMoveControl() {
                    return mob.getControllerMove();
                }
                
                @Override
                public NavigationAbstract getNavigation() {
                    return mob.getNavigation();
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
                    mob.getEntitySenses().a();
                    NMSImpl.updateNavigation(mob.getNavigation());
                    mob.getControllerMove().a();
                    mob.getControllerLook().a();
                    mob.getControllerJump().b();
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
            NMSImpl.setAttribute(this.entity = entity, GenericAttributes.FOLLOW_RANGE, Settings.Setting.DEFAULT_PATHFINDING_RANGE.asDouble());
            entity.getAttributeInstance(GenericAttributes.MOVEMENT_SPEED).setValue(0.3);
            this.controllerJump = new EntityJumpControl(entity);
            this.controllerMove = new EntityMoveControl(entity);
            this.navigation = new EntityNavigation(entity, entity.world);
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
