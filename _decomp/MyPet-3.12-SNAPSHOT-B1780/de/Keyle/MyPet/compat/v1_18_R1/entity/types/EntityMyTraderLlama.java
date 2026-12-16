// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_18_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyTraderLlama;
import net.minecraft.world.level.block.BlockCarpet;
import net.minecraft.world.level.block.Block;
import de.Keyle.MyPet.api.Configuration;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_18_R1.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import org.bukkit.craftbukkit.v1_18_R1.inventory.CraftItemStack;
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
import de.Keyle.MyPet.compat.v1_18_R1.entity.EntityMyPet;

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
            if (TagsItem.g.a((Object)itemStack.c()) && !this.getMyPet().hasDecor() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setDecor(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.fr().d) {
                    itemStack.g(1);
                    if (itemStack.I() <= 0) {
                        entityhuman.fq().a(entityhuman.fq().k, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.c() == Blocks.bX.k() && this.getOwner().getPlayer().isSneaking() && !this.getMyPet().hasChest() && !this.getMyPet().isBaby() && this.canEquip()) {
                this.getMyPet().setChest(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.fr().d) {
                    itemStack.g(1);
                    if (itemStack.I() <= 0) {
                        entityhuman.fq().a(entityhuman.fq().k, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.c() == Items.pq && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                if (this.getMyPet().hasChest()) {
                    final EntityItem entityitem = new EntityItem(this.t, this.dc(), this.de() + 1.0, this.di(), CraftItemStack.asNMSCopy(this.getMyPet().getChest()));
                    entityitem.aq = 10;
                    entityitem.g(entityitem.da().b(0.0, (double)(this.R.nextFloat() * 0.05f), 0.0));
                    this.t.b((Entity)entityitem);
                }
                if (this.getMyPet().hasDecor()) {
                    final EntityItem entityitem = new EntityItem(this.t, this.dc(), this.de() + 1.0, this.di(), CraftItemStack.asNMSCopy(this.getMyPet().getDecor()));
                    entityitem.aq = 10;
                    entityitem.g(entityitem.da().b(0.0, (double)(this.R.nextFloat() * 0.05f), 0.0));
                    this.t.b((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setDecor(null);
                if (itemStack != ItemStack.b && !entityhuman.fr().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, entityhuman1 -> entityhuman1.d(enumhand));
                    }
                    catch (final Error e) {
                        itemStack.a(1, (EntityLiving)entityhuman, entityhuman1 -> {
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
                if (itemStack != ItemStack.b && !entityhuman.fr().d) {
                    itemStack.g(1);
                    if (itemStack.I() <= 0) {
                        entityhuman.fq().a(entityhuman.fq().k, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void a_() {
        super.a_();
        this.ai().a((DataWatcherObject)EntityMyTraderLlama.AGE_WATCHER, (Object)false);
        this.ai().a((DataWatcherObject)EntityMyTraderLlama.SADDLE_CHEST_WATCHER, (Object)0);
        this.ai().a((DataWatcherObject)EntityMyTraderLlama.OWNER_WATCHER, (Object)Optional.empty());
        this.ai().a((DataWatcherObject)EntityMyTraderLlama.CHEST_WATCHER, (Object)false);
        this.ai().a((DataWatcherObject)EntityMyTraderLlama.STRENGTH_WATCHER, (Object)0);
        this.ai().a((DataWatcherObject)EntityMyTraderLlama.COLOR_WATCHER, (Object)0);
        this.ai().a((DataWatcherObject)EntityMyTraderLlama.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.ai().b((DataWatcherObject)EntityMyTraderLlama.CHEST_WATCHER, (Object)this.getMyPet().hasChest());
        this.ai().b((DataWatcherObject)EntityMyTraderLlama.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        if (this.getMyPet().hasDecor()) {
            final ItemStack is = CraftItemStack.asNMSCopy(this.getMyPet().getDecor());
            final Block block = Block.a(is.c());
            final int color = (block instanceof BlockCarpet) ? ((BlockCarpet)block).c().a() : 0;
            this.ai().b((DataWatcherObject)EntityMyTraderLlama.COLOR_WATCHER, (Object)color);
        }
        else {
            this.ai().b((DataWatcherObject)EntityMyTraderLlama.COLOR_WATCHER, (Object)(-1));
        }
        this.ai().b((DataWatcherObject)EntityMyTraderLlama.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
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
