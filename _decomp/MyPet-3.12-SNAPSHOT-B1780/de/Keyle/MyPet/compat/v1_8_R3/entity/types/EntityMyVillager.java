// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyVillager;
import net.minecraft.server.v1_8_R3.ItemStack;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.9f)
public class EntityMyVillager extends EntityMyPet
{
    public EntityMyVillager(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.villager.defaultdeath";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.villager.defaulthurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.villager.default";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Villager.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (!entityhuman.abilities.canInstantlyBuild) {
                final ItemStack itemStack2 = itemStack;
                if (--itemStack2.count <= 0) {
                    entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                }
            }
            this.getMyPet().setBaby(false);
            return true;
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(12, (Object)0);
        this.datawatcher.a(16, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        if (this.getMyPet().isBaby()) {
            this.datawatcher.watch(12, (Object)(-128));
        }
        else {
            this.datawatcher.watch(12, (Object)0);
        }
        this.datawatcher.watch(16, (Object)this.getMyPet().getProfession());
    }
    
    @Override
    public MyVillager getMyPet() {
        return (MyVillager)this.myPet;
    }
}
