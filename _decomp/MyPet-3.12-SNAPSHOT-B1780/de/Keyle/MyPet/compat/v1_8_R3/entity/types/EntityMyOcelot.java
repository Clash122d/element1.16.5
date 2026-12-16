// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyOcelot;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.ItemStack;
import org.bukkit.entity.Ocelot;
import net.minecraft.server.v1_8_R3.Item;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.8f)
public class EntityMyOcelot extends EntityMyPet
{
    public EntityMyOcelot(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public void applySitting(final boolean flag) {
        final int i = this.datawatcher.getByte(16);
        if (flag) {
            this.datawatcher.watch(16, (Object)(byte)(i | 0x1));
        }
        else {
            this.datawatcher.watch(16, (Object)(byte)(i & 0xFFFFFFFE));
        }
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.cat.hitt";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.cat.hitt";
    }
    
    @Override
    protected String getLivingSound() {
        return (this.random.nextInt(4) == 0) ? "mob.cat.purreow" : "mob.cat.meow";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (Item.getId(itemStack.getItem()) == 351) {
                boolean colorChanged = false;
                if (itemStack.getData() == 11 && this.getMyPet().getCatType() != Ocelot.Type.WILD_OCELOT) {
                    this.getMyPet().setCatType(Ocelot.Type.WILD_OCELOT);
                    colorChanged = true;
                }
                else if (itemStack.getData() == 0 && this.getMyPet().getCatType() != Ocelot.Type.BLACK_CAT) {
                    this.getMyPet().setCatType(Ocelot.Type.BLACK_CAT);
                    colorChanged = true;
                }
                else if (itemStack.getData() == 14 && this.getMyPet().getCatType() != Ocelot.Type.RED_CAT) {
                    this.getMyPet().setCatType(Ocelot.Type.RED_CAT);
                    colorChanged = true;
                }
                else if (itemStack.getData() == 7 && this.getMyPet().getCatType() != Ocelot.Type.SIAMESE_CAT) {
                    this.getMyPet().setCatType(Ocelot.Type.SIAMESE_CAT);
                    colorChanged = true;
                }
                if (colorChanged) {
                    if (!entityhuman.abilities.canInstantlyBuild) {
                        final ItemStack itemStack2 = itemStack;
                        if (--itemStack2.count <= 0) {
                            entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                        }
                    }
                    return true;
                }
            }
            else if (Configuration.MyPet.Ocelot.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack3 = itemStack;
                    if (--itemStack3.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                }
                this.getMyPet().setBaby(false);
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(12, (Object)0);
        this.datawatcher.a(16, (Object)0);
        this.datawatcher.a(17, (Object)"");
        this.datawatcher.a(18, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        if (this.getMyPet().isBaby()) {
            this.datawatcher.watch(12, (Object)(-128));
        }
        else {
            this.datawatcher.watch(12, (Object)0);
        }
        this.datawatcher.watch(18, (Object)(byte)this.getMyPet().getCatType().ordinal());
    }
    
    @Override
    public MyOcelot getMyPet() {
        return (MyOcelot)this.myPet;
    }
}
