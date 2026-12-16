// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyLlama;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityItem;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.Block;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import net.minecraft.server.v1_12_R1.Item;
import net.minecraft.server.v1_12_R1.Blocks;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.9f, height = 1.87f)
public class EntityMyLlama extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Byte> SADDLE_CHEST_WATCHER;
    private static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    private static final DataWatcherObject<Boolean> CHEST_WATCHER;
    private static final DataWatcherObject<Integer> STRENGTH_WATCHER;
    private static final DataWatcherObject<Integer> COLOR_WATCHER;
    private static final DataWatcherObject<Integer> VARIANT_WATCHER;
    
    public EntityMyLlama(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.llama.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.llama.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.llama.ambient";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Item.getItemOf(Blocks.CARPET) && !this.getMyPet().hasDecor() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setDecor(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Item.getItemOf((Block)Blocks.CHEST) && this.getOwner().getPlayer().isSneaking() && !this.getMyPet().hasChest() && !this.getMyPet().isBaby() && this.canEquip()) {
                this.getMyPet().setChest(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                if (this.getMyPet().hasChest()) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, CraftItemStack.asNMSCopy(this.getMyPet().getChest()));
                    entityitem.pickupDelay = 10;
                    final EntityItem entityItem = entityitem;
                    entityItem.motY += this.random.nextFloat() * 0.05f;
                    this.world.addEntity((Entity)entityitem);
                }
                if (this.getMyPet().hasDecor()) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, CraftItemStack.asNMSCopy(this.getMyPet().getDecor()));
                    entityitem.pickupDelay = 10;
                    final EntityItem entityItem2 = entityitem;
                    entityItem2.motY += this.random.nextFloat() * 0.05f;
                    this.world.addEntity((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setDecor(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (Configuration.MyPet.Llama.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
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
        this.datawatcher.register((DataWatcherObject)EntityMyLlama.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyLlama.SADDLE_CHEST_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyLlama.OWNER_WATCHER, (Object)Optional.absent());
        this.datawatcher.register((DataWatcherObject)EntityMyLlama.CHEST_WATCHER, (Object)true);
        this.datawatcher.register((DataWatcherObject)EntityMyLlama.STRENGTH_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyLlama.COLOR_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyLlama.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyLlama.CHEST_WATCHER, (Object)this.getMyPet().hasChest());
        this.datawatcher.set((DataWatcherObject)EntityMyLlama.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        if (this.getMyPet().hasDecor()) {
            this.datawatcher.set((DataWatcherObject)EntityMyLlama.COLOR_WATCHER, (Object)(int)this.getMyPet().getDecor().getData().getData());
        }
        else {
            this.datawatcher.set((DataWatcherObject)EntityMyLlama.COLOR_WATCHER, (Object)(-1));
        }
        this.datawatcher.set((DataWatcherObject)EntityMyLlama.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
    }
    
    @Override
    public MyLlama getMyPet() {
        return (MyLlama)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyLlama.class, DataWatcherRegistry.h);
        SADDLE_CHEST_WATCHER = DataWatcher.a((Class)EntityMyLlama.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyLlama.class, DataWatcherRegistry.m);
        CHEST_WATCHER = DataWatcher.a((Class)EntityMyLlama.class, DataWatcherRegistry.h);
        STRENGTH_WATCHER = DataWatcher.a((Class)EntityMyLlama.class, DataWatcherRegistry.b);
        COLOR_WATCHER = DataWatcher.a((Class)EntityMyLlama.class, DataWatcherRegistry.b);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyLlama.class, DataWatcherRegistry.b);
    }
}
