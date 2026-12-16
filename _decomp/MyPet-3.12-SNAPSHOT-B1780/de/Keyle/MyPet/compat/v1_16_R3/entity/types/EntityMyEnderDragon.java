// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.DamageSource;
import java.util.Arrays;
import net.minecraft.server.v1_16_R3.WorldServer;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_16_R3.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPetPart;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 1.0f, height = 1.0f)
public class EntityMyEnderDragon extends EntityMyPet
{
    protected boolean registered;
    protected int d;
    public final double[][] c;
    public EntityMyPetPart[] children;
    
    public EntityMyEnderDragon(final World world, final MyPet myPet) {
        super(world, myPet);
        this.registered = false;
        this.d = -1;
        this.c = new double[64][3];
        this.children = new EntityMyPetPart[] { new EntityMyPetPart(this, "head", 1.0f, 1.0f), new EntityMyPetPart(this, "neck", 3.0f, 3.0f), new EntityMyPetPart(this, "body", 5.0f, 3.0f), new EntityMyPetPart(this, "tail", 2.0f, 2.0f), new EntityMyPetPart(this, "tail", 2.0f, 2.0f), new EntityMyPetPart(this, "tail", 2.0f, 2.0f), new EntityMyPetPart(this, "wing", 4.0f, 2.0f), new EntityMyPetPart(this, "wing", 4.0f, 2.0f) };
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.ender_dragon.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.ender_dragon.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.ender_dragon.ambient";
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 8.5, 20));
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.EnderDragon.CAN_GLIDE && !this.onGround && this.getMot().y < 0.0) {
            this.setMot(this.getMot().d(1.0, 0.6, 1.0));
        }
        if (!this.registered && this.valid) {
            if (this.getWorld() instanceof WorldServer) {
                final WorldServer world = (WorldServer)this.getWorld();
                Arrays.stream(this.children).forEach(entityMyPetPart -> world.entitiesById.put(entityMyPetPart.getId(), (Object)entityMyPetPart));
            }
            this.registered = true;
        }
    }
    
    @Override
    public int e(final float f, final float f1) {
        if (!Configuration.MyPet.EnderDragon.CAN_GLIDE) {
            super.e(f, f1);
        }
        return 0;
    }
    
    public void die() {
        super.die();
        Arrays.stream(this.children).forEach(en -> en.getBukkitEntity().getHandle().die());
    }
    
    @Override
    public void die(final DamageSource damagesource) {
        super.die(damagesource);
        Arrays.stream(this.children).forEach(Entity::die);
    }
    
    @Override
    public void movementTick() {
        super.movementTick();
    }
}
