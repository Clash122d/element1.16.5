// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyEnderman;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import org.bukkit.craftbukkit.v1_12_R1.util.CraftMagicNumbers;
import de.Keyle.MyPet.api.Util;
import net.minecraft.server.v1_12_R1.Item;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.EntityItem;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.IBlockData;
import com.google.common.base.Optional;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 2.55f)
public class EntityMyEnderman extends EntityMyPet
{
    private static final DataWatcherObject<Optional<IBlockData>> BLOCK_WATCHER;
    private static final DataWatcherObject<Boolean> SCREAMING_WATCHER;
    
    public EntityMyEnderman(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public int getBlockData() {
        return (this.getMyPet().getBlock() != null) ? this.getMyPet().getBlock().getData().getData() : 0;
    }
    
    public int getBlockID() {
        return (this.getMyPet().getBlock() != null) ? this.getMyPet().getBlock().getTypeId() : 0;
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.endermen.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.endermen.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return this.getMyPet().isScreaming() ? "entity.endermen.scream" : "entity.endermen.ambient";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.SHEARS && this.getMyPet().hasBlock() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, CraftItemStack.asNMSCopy(this.getMyPet().getBlock()));
                entityitem.pickupDelay = 10;
                final EntityItem entityItem = entityitem;
                entityItem.motY += this.random.nextFloat() * 0.05f;
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setBlock(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (this.getMyPet().getBlock() == null && Util.isBetween(1, 255, Item.getId(itemStack.getItem())) && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setBlock(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyEnderman.BLOCK_WATCHER, (Object)Optional.absent());
        this.datawatcher.register((DataWatcherObject)EntityMyEnderman.SCREAMING_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        final IBlockData data = CraftMagicNumbers.getBlock(this.getBlockID()).fromLegacyData(this.getBlockData());
        this.datawatcher.set((DataWatcherObject)EntityMyEnderman.BLOCK_WATCHER, (Object)Optional.fromNullable((Object)data));
        this.datawatcher.set((DataWatcherObject)EntityMyEnderman.SCREAMING_WATCHER, (Object)this.getMyPet().isScreaming());
    }
    
    @Override
    protected void doMyPetTick() {
        super.doMyPetTick();
        final BehaviorImpl skill = this.getMyPet().getSkills().get(BehaviorImpl.class);
        final Behavior.BehaviorMode behavior = skill.getBehavior();
        if (behavior == Behavior.BehaviorMode.Aggressive) {
            if (!this.getMyPet().isScreaming()) {
                this.getMyPet().setScreaming(true);
            }
        }
        else if (this.getMyPet().isScreaming()) {
            this.getMyPet().setScreaming(false);
        }
    }
    
    @Override
    public MyEnderman getMyPet() {
        return (MyEnderman)this.myPet;
    }
    
    static {
        BLOCK_WATCHER = DataWatcher.a((Class)EntityMyEnderman.class, DataWatcherRegistry.g);
        SCREAMING_WATCHER = DataWatcher.a((Class)EntityMyEnderman.class, DataWatcherRegistry.h);
    }
}
