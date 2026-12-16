// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import java.util.Arrays;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import de.Keyle.MyPet.compat.v1_19_R1_2.PlatformHelper;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.server.level.WorldServer;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPetPart;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;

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
        this.indirectRiding = true;
        this.children = new EntityMyPetPart[] { new EntityMyPetPart(this, "head", 1.0f, 1.0f), new EntityMyPetPart(this, "head", 1.0f, 1.0f), new EntityMyPetPart(this, "neck", 3.0f, 3.0f), new EntityMyPetPart(this, "body", 5.0f, 3.0f), new EntityMyPetPart(this, "tail", 2.0f, 2.0f), new EntityMyPetPart(this, "tail", 2.0f, 2.0f), new EntityMyPetPart(this, "tail", 2.0f, 2.0f), new EntityMyPetPart(this, "wing", 4.0f, 2.0f), new EntityMyPetPart(this, "wing", 4.0f, 2.0f) };
    }
    
    @Override
    protected String getMyPetDeathSound() {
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
        if (Configuration.MyPet.EnderDragon.CAN_GLIDE && !this.y && this.dd().b() < 0.0) {
            this.f(this.dd().d(1.0, 0.6, 1.0));
        }
        if (!this.registered && this.valid) {
            if (this.cC() instanceof final WorldServer world) {
                final Int2ObjectMap dragonParts = (Int2ObjectMap)ReflectionUtil.getFieldValue(PlatformHelper.dragonPartsField, world);
                Arrays.stream(this.children).forEach(entityMyPetPart -> dragonParts.put(entityMyPetPart.ae(), (Object)entityMyPetPart));
                ReflectionUtil.setFieldValue(PlatformHelper.dragonPartsField, world, dragonParts);
            }
            this.registered = true;
        }
    }
    
    @Override
    public int d(final float f, final float f1) {
        if (!Configuration.MyPet.EnderDragon.CAN_GLIDE) {
            super.d(f, f1);
        }
        return 0;
    }
    
    @Override
    public void a(final DamageSource damagesource) {
        super.a(damagesource);
        Arrays.stream(this.children).forEach(Entity::ah);
    }
    
    @Override
    public void w_() {
        super.w_();
    }
}
