// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.types;

import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEffect;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.world.entity.Entity;
import java.util.concurrent.ThreadLocalRandom;
import de.Keyle.MyPet.api.entity.types.MyWarden;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 2.7f)
public class EntityMyWarden extends EntityMyPet
{
    boolean heartAttack;
    boolean emerged;
    
    public EntityMyWarden(final World world, final MyPet myPet) {
        super(world, myPet);
        this.heartAttack = false;
        this.emerged = myPet.wantsToRespawn();
        if (((MyWarden)myPet).hasHeartAttack() || ThreadLocalRandom.current().nextInt(101) == 42) {
            this.heartAttack = true;
        }
    }
    
    @Override
    public boolean attack(final Entity entity) {
        boolean flag = false;
        try {
            this.dV().a((Entity)this, (byte)4);
            flag = super.attack(entity);
            this.makeSound("entity.warden.attack_impact", 1.0f, 1.0f);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    
    @Override
    public void h() {
        super.h();
        if (!this.emerged) {
            this.b(EntityPose.n);
            this.makeSound("entity.warden.emerge");
            Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> this.b(EntityPose.a), 135L);
            this.emerged = true;
        }
        if (this.heartAttack) {
            this.a((SoundEffect)BuiltInRegistries.b.c(MinecraftKey.c("entity.warden.heartbeat")).get().a());
        }
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.warden.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.warden.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.warden.ambient";
    }
    
    @Override
    public MyWarden getMyPet() {
        return (MyWarden)this.myPet;
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.warden.step", 1.0f, 1.0f);
    }
    
    public void a(final Entity.RemovalReason entity_removalreason) {
        if (this.aw() != EntityPose.o && entity_removalreason != Entity.RemovalReason.a && !this.getMyPet().wantsToRespawn()) {
            this.makeSound("entity.warden.dig");
            this.b(EntityPose.o);
            if (!MyPetApi.getPlugin().isDisabling()) {
                Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> super.a(entity_removalreason), 100L);
            }
            else {
                super.a(entity_removalreason);
            }
        }
        else if (this.aw() != EntityPose.o) {
            super.a(entity_removalreason);
        }
    }
    
    private void makeSound(final String leSound) {
        final SoundEffect se = (SoundEffect)BuiltInRegistries.b.c(MinecraftKey.c(leSound)).get().a();
        this.a(se, 5.0f, 1.0f);
    }
}
