// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.ai.movement;

import org.bukkit.entity.LivingEntity;
import net.minecraft.server.v1_8_R3.Navigation;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_8_R3")
public class Float implements AIGoal
{
    private EntityMyPet entityMyPet;
    private EntityPlayer owner;
    private int lavaCounter;
    private boolean inLava;
    
    public Float(final EntityMyPet entityMyPet) {
        this.lavaCounter = 10;
        this.inLava = false;
        this.entityMyPet = entityMyPet;
        this.owner = ((CraftPlayer)entityMyPet.getOwner().getPlayer()).getHandle();
        ((Navigation)entityMyPet.getNavigation()).d(true);
    }
    
    @Override
    public boolean shouldStart() {
        return this.entityMyPet.world.containsLiquid(this.entityMyPet.getBoundingBox());
    }
    
    @Override
    public void finish() {
        this.inLava = false;
    }
    
    @Override
    public void tick() {
        final EntityMyPet entityMyPet = this.entityMyPet;
        entityMyPet.motY += 0.05;
        if (this.inLava && this.lavaCounter-- <= 0 && this.entityMyPet.getPetNavigation().navigateTo((LivingEntity)this.owner.getBukkitEntity())) {
            this.lavaCounter = 10;
        }
        if (!this.inLava && this.entityMyPet.ab()) {
            this.inLava = true;
        }
    }
}
