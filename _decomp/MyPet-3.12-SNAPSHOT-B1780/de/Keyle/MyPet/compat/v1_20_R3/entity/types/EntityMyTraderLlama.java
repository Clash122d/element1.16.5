// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyTraderLlama;
import net.minecraft.world.level.block.BlockCarpet;
import net.minecraft.world.level.block.Block;
import de.Keyle.MyPet.api.Configuration;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_20_R3.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import org.bukkit.craftbukkit.v1_20_R3.inventory.CraftItemStack;
import net.minecraft.tags.TagsItem;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R3.entity.EntityMyPet;

@EntitySize(width = 0.9f, height = 1.87f)
public class EntityMyTraderLlama extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Byte> SADDLE_CHEST_WATCHER;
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
            if (itemStack.a(TagsItem.g) && !this.getMyPet().hasDecor() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setDecor(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.d() == Blocks.cv.k() && this.getOwner().getPlayer().isSneaking() && !this.getMyPet().hasChest() && !this.getMyPet().isBaby() && this.canEquip()) {
                this.getMyPet().setChest(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.d() == Items.rS && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                if (this.getMyPet().hasChest()) {
                    final EntityItem entityitem = new EntityItem(this.dM(), this.dr(), this.dt() + 1.0, this.dx(), CraftItemStack.asNMSCopy(this.getMyPet().getChest()));
                    entityitem.h = 10;
                    entityitem.g(entityitem.dp().b(0.0, (double)(this.ag.i() * 0.05f), 0.0));
                    this.dM().b((Entity)entityitem);
                }
                if (this.getMyPet().hasDecor()) {
                    final EntityItem entityitem = new EntityItem(this.dM(), this.dr(), this.dt() + 1.0, this.dx(), CraftItemStack.asNMSCopy(this.getMyPet().getDecor()));
                    entityitem.h = 10;
                    entityitem.g(entityitem.dp().b(0.0, (double)(this.ag.i() * 0.05f), 0.0));
                    this.dM().b((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setDecor(null);
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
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
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void c_() {
        super.c_();
        this.an().a((DataWatcherObject)EntityMyTraderLlama.AGE_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyTraderLlama.SADDLE_CHEST_WATCHER, (Object)0);
        this.an().a((DataWatcherObject)EntityMyTraderLlama.CHEST_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyTraderLlama.STRENGTH_WATCHER, (Object)0);
        this.an().a((DataWatcherObject)EntityMyTraderLlama.COLOR_WATCHER, (Object)0);
        this.an().a((DataWatcherObject)EntityMyTraderLlama.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.an().b((DataWatcherObject)EntityMyTraderLlama.CHEST_WATCHER, (Object)this.getMyPet().hasChest());
        this.an().b((DataWatcherObject)EntityMyTraderLlama.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        if (this.getMyPet().hasDecor()) {
            final ItemStack is = CraftItemStack.asNMSCopy(this.getMyPet().getDecor());
            final Block block = Block.a(is.d());
            final int color = (block instanceof BlockCarpet) ? ((BlockCarpet)block).b().a() : 0;
            this.an().b((DataWatcherObject)EntityMyTraderLlama.COLOR_WATCHER, (Object)color);
        }
        else {
            this.an().b((DataWatcherObject)EntityMyTraderLlama.COLOR_WATCHER, (Object)(-1));
        }
        this.an().b((DataWatcherObject)EntityMyTraderLlama.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
    }
    
    @Override
    public MyTraderLlama getMyPet() {
        return (MyTraderLlama)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.k);
        SADDLE_CHEST_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.a);
        CHEST_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.k);
        STRENGTH_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.b);
        COLOR_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.b);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.b);
    }
}
