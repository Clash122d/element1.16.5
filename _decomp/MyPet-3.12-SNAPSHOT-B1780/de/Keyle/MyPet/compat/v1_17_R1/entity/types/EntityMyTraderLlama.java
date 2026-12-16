// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyTraderLlama;
import net.minecraft.world.level.block.BlockCarpet;
import net.minecraft.world.level.block.Block;
import de.Keyle.MyPet.api.Configuration;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_17_R1.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
import net.minecraft.tags.TagsItem;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import java.util.UUID;
import java.util.Optional;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

@EntitySize(width = 0.9f, height = 1.87f)
public class EntityMyTraderLlama extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Byte> SADDLE_CHEST_WATCHER;
    private static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    private static final DataWatcherObject<Boolean> CHEST_WATCHER;
    private static final DataWatcherObject<Integer> STRENGTH_WATCHER;
    private static final DataWatcherObject<Integer> COLOR_WATCHER;
    private static final DataWatcherObject<Integer> VARIANT_WATCHER;
    
    public EntityMyTraderLlama(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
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
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (itemStack != null && this.canUseItem()) {
            if (TagsItem.g.isTagged((Object)itemStack.getItem()) && !this.getMyPet().hasDecor() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setDecor(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.getItem() == Blocks.bX.getItem() && this.getOwner().getPlayer().isSneaking() && !this.getMyPet().hasChest() && !this.getMyPet().isBaby() && this.canEquip()) {
                this.getMyPet().setChest(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.getItem() == Items.pq && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                if (this.getMyPet().hasChest()) {
                    final EntityItem entityitem = new EntityItem(this.t, this.locX(), this.locY() + 1.0, this.locZ(), CraftItemStack.asNMSCopy(this.getMyPet().getChest()));
                    entityitem.ap = 10;
                    entityitem.setMot(entityitem.getMot().add(0.0, (double)(this.Q.nextFloat() * 0.05f), 0.0));
                    this.t.addEntity((Entity)entityitem);
                }
                if (this.getMyPet().hasDecor()) {
                    final EntityItem entityitem = new EntityItem(this.t, this.locX(), this.locY() + 1.0, this.locZ(), CraftItemStack.asNMSCopy(this.getMyPet().getDecor()));
                    entityitem.ap = 10;
                    entityitem.setMot(entityitem.getMot().add(0.0, (double)(this.Q.nextFloat() * 0.05f), 0.0));
                    this.t.addEntity((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setDecor(null);
                if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                    try {
                        itemStack.damage(1, (EntityLiving)entityhuman, entityhuman1 -> entityhuman1.broadcastItemBreak(enumhand));
                    }
                    catch (final Error e) {
                        itemStack.damage(1, (EntityLiving)entityhuman, entityhuman1 -> {
                            try {
                                CompatManager.ENTITY_LIVING_broadcastItemBreak.invoke(entityhuman1, enumhand);
                            }
                            catch (final IllegalAccessException | InvocationTargetException ex) {
                                ex.printStackTrace();
                            }
                            return;
                        });
                    }
                }
                return EnumInteractionResult.b;
            }
            if (Configuration.MyPet.Llama.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyTraderLlama.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTraderLlama.SADDLE_CHEST_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTraderLlama.OWNER_WATCHER, (Object)Optional.empty());
        this.getDataWatcher().register((DataWatcherObject)EntityMyTraderLlama.CHEST_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTraderLlama.STRENGTH_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTraderLlama.COLOR_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTraderLlama.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyTraderLlama.CHEST_WATCHER, (Object)this.getMyPet().hasChest());
        this.getDataWatcher().set((DataWatcherObject)EntityMyTraderLlama.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        if (this.getMyPet().hasDecor()) {
            final ItemStack is = CraftItemStack.asNMSCopy(this.getMyPet().getDecor());
            final Block block = Block.asBlock(is.getItem());
            final int color = (block instanceof BlockCarpet) ? ((BlockCarpet)block).c().getColorIndex() : 0;
            this.getDataWatcher().set((DataWatcherObject)EntityMyTraderLlama.COLOR_WATCHER, (Object)color);
        }
        else {
            this.getDataWatcher().set((DataWatcherObject)EntityMyTraderLlama.COLOR_WATCHER, (Object)(-1));
        }
        this.getDataWatcher().set((DataWatcherObject)EntityMyTraderLlama.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
    }
    
    @Override
    public MyTraderLlama getMyPet() {
        return (MyTraderLlama)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.i);
        SADDLE_CHEST_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.o);
        CHEST_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.i);
        STRENGTH_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.b);
        COLOR_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.b);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.b);
    }
}
