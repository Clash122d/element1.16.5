// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyTraderLlama;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import org.bukkit.craftbukkit.v1_21_R2.inventory.CraftItemStack;
import net.minecraft.tags.TagsItem;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;

@EntitySize(width = 0.9f, height = 1.87f)
public class EntityMyTraderLlama extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Byte> SADDLE_CHEST_WATCHER;
    private static final DataWatcherObject<Boolean> CHEST_WATCHER;
    private static final DataWatcherObject<Integer> STRENGTH_WATCHER;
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
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (itemStack != null && this.canUseItem()) {
            if (itemStack.a(TagsItem.g) && !this.getMyPet().hasDecor() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setDecor(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (itemStack.h() == Blocks.cD.j() && this.getOwner().getPlayer().isSneaking() && !this.getMyPet().hasChest() && !this.getMyPet().isBaby() && this.canEquip()) {
                this.getMyPet().setChest(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (itemStack.h() == Items.sJ && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                if (this.getMyPet().hasChest()) {
                    final EntityItem entityitem = new EntityItem(this.dW(), this.dB(), this.dD() + 1.0, this.dH(), CraftItemStack.asNMSCopy(this.getMyPet().getChest()));
                    entityitem.i = 10;
                    entityitem.h(entityitem.dz().b(0.0, (double)(this.ae.i() * 0.05f), 0.0));
                    this.dW().b((Entity)entityitem);
                }
                if (this.getMyPet().hasDecor()) {
                    final EntityItem entityitem = new EntityItem(this.dW(), this.dB(), this.dD() + 1.0, this.dH(), CraftItemStack.asNMSCopy(this.getMyPet().getDecor()));
                    entityitem.i = 10;
                    entityitem.h(entityitem.dz().b(0.0, (double)(this.ae.i() * 0.05f), 0.0));
                    this.dW().b((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setDecor(null);
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                    }
                    catch (final Error error) {}
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (Configuration.MyPet.Llama.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                this.getMyPet().setBaby(false);
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyTraderLlama.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyTraderLlama.SADDLE_CHEST_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyTraderLlama.CHEST_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyTraderLlama.STRENGTH_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyTraderLlama.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyTraderLlama.CHEST_WATCHER, (Object)this.getMyPet().hasChest());
        this.au().a((DataWatcherObject)EntityMyTraderLlama.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.au().a((DataWatcherObject)EntityMyTraderLlama.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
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
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyTraderLlama.class, DataWatcherRegistry.b);
    }
}
