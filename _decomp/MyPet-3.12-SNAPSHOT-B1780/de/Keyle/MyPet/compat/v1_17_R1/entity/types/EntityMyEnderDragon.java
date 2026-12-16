// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.util.Arrays;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.server.level.WorldServer;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPetPart;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

@EntitySize(width = 1.0f, height = 1.0f)
public class EntityMyEnderDragon extends EntityMyPet
{
    private static Class leClass;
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
        this.children = new EntityMyPetPart[] { new EntityMyPetPart(this, "head", 1.0f, 1.0f), new EntityMyPetPart(this, "neck", 3.0f, 3.0f), new EntityMyPetPart(this, "body", 5.0f, 3.0f), new EntityMyPetPart(this, "tail", 2.0f, 2.0f), new EntityMyPetPart(this, "tail", 2.0f, 2.0f), new EntityMyPetPart(this, "tail", 2.0f, 2.0f), new EntityMyPetPart(this, "wing", 4.0f, 2.0f), new EntityMyPetPart(this, "wing", 4.0f, 2.0f) };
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
        if (Configuration.MyPet.EnderDragon.CAN_GLIDE && !this.z && this.getMot().getY() < 0.0) {
            this.setMot(this.getMot().d(1.0, 0.6, 1.0));
        }
        if (!this.registered && this.valid) {
            if (this.getWorld() instanceof final WorldServer world) {
                final Field dragonPartsField = ReflectionUtil.getField(WorldServer.class, "R");
                final Object dragonParts = ReflectionUtil.getFieldValue(dragonPartsField, world);
                try {
                    final Method putMethod = EntityMyEnderDragon.leClass.getDeclaredMethod("put", Integer.class, Object.class);
                    Arrays.stream(this.children).forEach(entityMyPetPart -> {
                        try {
                            putMethod.invoke(EntityMyEnderDragon.leClass.cast(dragonParts), entityMyPetPart.getId(), entityMyPetPart);
                        }
                        catch (final Exception e2) {
                            e2.printStackTrace();
                        }
                        return;
                    });
                    ReflectionUtil.setFieldValue(dragonPartsField, world, EntityMyEnderDragon.leClass.cast(dragonParts));
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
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
    public void die(final DamageSource damagesource) {
        super.die(damagesource);
        Arrays.stream(this.children).forEach(Entity::die);
    }
    
    @Override
    public void movementTick() {
        super.movementTick();
    }
    
    static {
        EntityMyEnderDragon.leClass = null;
        try {
            Class.forName("it.unimi.dsi.fastutil.ints.Int2ObjectMap");
            EntityMyEnderDragon.leClass = ReflectionUtil.getClass("it.unimi.dsi.fastutil.ints.Int2ObjectMap");
        }
        catch (final ClassNotFoundException e) {
            EntityMyEnderDragon.leClass = ReflectionUtil.getClass("org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.ints.Int2ObjectMap");
        }
    }
}
