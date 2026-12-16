// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_18_R1.entity.ai.movement;

import net.minecraft.tags.Tag;
import net.minecraft.tags.TagsFluid;
import org.bukkit.entity.LivingEntity;
import org.bukkit.craftbukkit.v1_18_R1.entity.CraftPlayer;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.compat.v1_18_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_18_R1")
public class Float implements AIGoal
{
    private final EntityMyPet entityMyPet;
    private final EntityHuman owner;
    private int lavaCounter;
    private boolean inLava;
    
    public Float(final EntityMyPet entityMyPet) {
        this.lavaCounter = 10;
        this.inLava = false;
        this.entityMyPet = entityMyPet;
        this.owner = (EntityHuman)((CraftPlayer)entityMyPet.getOwner().getPlayer()).getHandle();
        entityMyPet.D().d(true);
    }
    
    @Override
    public boolean shouldStart() {
        if (this.entityMyPet.floatsInLava()) {
            return this.entityMyPet.aQ() || this.entityMyPet.bc();
        }
        return this.entityMyPet.aQ();
    }
    
    @Override
    public void finish() {
        this.inLava = false;
    }
    
    @Override
    public void tick() {
        if (this.entityMyPet.specialFloat()) {
            return;
        }
        this.entityMyPet.g(this.entityMyPet.da().b(0.0, 0.05, 0.0));
        if (this.inLava && this.lavaCounter-- <= 0 && this.entityMyPet.getPetNavigation().navigateTo((LivingEntity)this.owner.getBukkitEntity())) {
            this.lavaCounter = 10;
        }
        if (!this.inLava && this.entityMyPet.a((Tag)TagsFluid.c)) {
            this.inLava = true;
        }
    }
}
