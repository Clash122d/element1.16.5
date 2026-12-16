// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.ai.movement;

import net.minecraft.server.v1_16_R3.Tag;
import net.minecraft.server.v1_16_R3.TagsFluid;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.v1_16_R3.Navigation;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_16_R3")
public class Float implements AIGoal
{
    private final EntityMyPet entityMyPet;
    private final EntityPlayer owner;
    private int lavaCounter;
    private boolean inLava;
    
    public Float(final EntityMyPet entityMyPet) {
        this.lavaCounter = 10;
        this.inLava = false;
        this.entityMyPet = entityMyPet;
        this.owner = ((CraftPlayer)entityMyPet.getOwner().getPlayer()).getHandle();
        ((Navigation)entityMyPet.getNavigation()).c(true);
    }
    
    @Override
    public boolean shouldStart() {
        return this.entityMyPet.isInWater();
    }
    
    @Override
    public void finish() {
        this.inLava = false;
    }
    
    @Override
    public void tick() {
        this.entityMyPet.setMot(this.entityMyPet.getMot().add(0.0, 0.05, 0.0));
        if (this.inLava && this.lavaCounter-- <= 0 && this.entityMyPet.getPetNavigation().navigateTo((LivingEntity)this.owner.getBukkitEntity())) {
            this.lavaCounter = 10;
        }
        if (!this.inLava && this.entityMyPet.a((Tag)TagsFluid.LAVA)) {
            this.inLava = true;
        }
    }
}
