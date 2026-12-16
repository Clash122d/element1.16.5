// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.ai.movement;

import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.scheduler.BukkitRunnable;
import net.minecraft.server.v1_16_R3.Entity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftLivingEntity;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.SprintImpl;
import net.minecraft.server.v1_16_R3.EntityLiving;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_16_R3")
public class Sprint implements AIGoal
{
    private final MyPet myPet;
    private final EntityMyPet petEntity;
    private final float walkSpeedModifier;
    private final AbstractNavigation nav;
    private EntityLiving lastTarget;
    
    public Sprint(final EntityMyPet entityMyPet, final float walkSpeedModifier) {
        this.lastTarget = null;
        this.petEntity = entityMyPet;
        this.walkSpeedModifier = walkSpeedModifier;
        this.nav = entityMyPet.getPetNavigation();
        this.myPet = entityMyPet.getMyPet();
    }
    
    @Override
    public boolean shouldStart() {
        if (!this.myPet.getSkills().isActive(SprintImpl.class)) {
            return false;
        }
        if (this.petEntity.getMyPet().getDamage() <= 0.0) {
            return false;
        }
        if (!this.petEntity.hasTarget()) {
            return false;
        }
        final EntityLiving targetEntity = ((CraftLivingEntity)this.petEntity.getMyPetTarget()).getHandle();
        if (!targetEntity.isAlive()) {
            return false;
        }
        if (this.lastTarget == targetEntity) {
            return false;
        }
        if (this.petEntity.getMyPet().getRangedDamage() > 0.0 && this.petEntity.h((Entity)targetEntity) >= 16.0) {
            return false;
        }
        this.lastTarget = targetEntity;
        return true;
    }
    
    @Override
    public boolean shouldFinish() {
        return this.petEntity.getOwner() == null || this.petEntity.h((Entity)this.lastTarget) < 16.0 || !this.petEntity.canMove();
    }
    
    @Override
    public void start() {
        this.nav.getParameters().addSpeedModifier("Sprint", this.walkSpeedModifier);
        this.petEntity.setSprinting(true);
    }
    
    @Override
    public void finish() {
        this.nav.getParameters().removeSpeedModifier("Sprint");
        new BukkitRunnable() {
            public void run() {
                Sprint.this.petEntity.setSprinting(false);
            }
        }.runTaskLater((Plugin)MyPetApi.getPlugin(), 25L);
    }
}
