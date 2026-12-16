// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyDonkey;
import net.minecraft.world.level.block.SoundEffectType;
import net.minecraft.sounds.SoundEffects;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.core.BlockPosition;
import de.Keyle.MyPet.api.Configuration;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_20_R3.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import org.bukkit.craftbukkit.v1_20_R3.inventory.CraftItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R3.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 1.6f)
public class EntityMyDonkey extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SADDLE_WATCHER;
    private static final DataWatcherObject<Boolean> CHEST_WATCHER;
    int soundCounter;
    int rearCounter;
    
    public EntityMyDonkey(final World world, final MyPet myPet) {
        super(world, myPet);
        this.soundCounter = 0;
        this.rearCounter = -1;
        this.indirectRiding = true;
    }
    
    protected void applyVisual(final int value, final boolean flag) {
        final int i = (byte)this.an().b((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER);
        if (flag) {
            this.an().b((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER, (Object)(byte)(i | value));
        }
        else {
            this.an().b((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER, (Object)(byte)(i & ~value));
        }
    }
    
    @Override
    public boolean attack(final Entity entity) {
        boolean flag = false;
        try {
            flag = super.attack(entity);
            if (flag) {
                this.applyVisual(64, true);
                this.rearCounter = 10;
                this.makeSound("entity.donkey.angry", 1.0f, 1.0f);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (itemStack != null && this.canUseItem()) {
            if (itemStack.d() == Items.nK && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.d() == Item.a(Blocks.cv) && this.getOwner().getPlayer().isSneaking() && !this.getMyPet().hasChest() && this.canEquip()) {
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
                if (this.getMyPet().hasSaddle()) {
                    final EntityItem entityitem = new EntityItem(this.dM(), this.dr(), this.dt() + 1.0, this.dx(), CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                    entityitem.h = 10;
                    entityitem.g(entityitem.dp().b(0.0, (double)(this.ag.i() * 0.05f), 0.0));
                    this.dM().b((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setSaddle(null);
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
            if (Configuration.MyPet.Donkey.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.an().a((DataWatcherObject)EntityMyDonkey.AGE_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER, (Object)0);
        this.an().a((DataWatcherObject)EntityMyDonkey.CHEST_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.an().b((DataWatcherObject)EntityMyDonkey.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.an().b((DataWatcherObject)EntityMyDonkey.CHEST_WATCHER, (Object)this.getMyPet().hasChest());
        this.applyVisual(4, this.getMyPet().hasSaddle());
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.donkey.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.donkey.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.donkey.ambient";
    }
    
    @Override
    public void onLivingUpdate() {
        final boolean oldRiding = this.hasRider;
        super.onLivingUpdate();
        if (!this.hasRider && this.rearCounter > -1 && this.rearCounter-- == 0) {
            this.applyVisual(64, false);
            this.rearCounter = -1;
        }
        if (oldRiding != this.hasRider) {
            if (this.hasRider) {
                this.applyVisual(4, true);
            }
            else {
                this.applyVisual(4, this.getMyPet().hasSaddle());
            }
        }
    }
    
    public void b(final BlockPosition blockposition, final IBlockData blockdata) {
        if (!blockdata.k()) {
            final IBlockData blockdataUp = this.dM().a_(blockposition.c());
            SoundEffectType soundeffecttype = blockdata.w();
            if (blockdataUp.b() == Blocks.dN) {
                soundeffecttype = blockdata.w();
            }
            if (this.bP()) {
                ++this.soundCounter;
                if (this.soundCounter > 5 && this.soundCounter % 3 == 0) {
                    this.a(SoundEffects.lY, soundeffecttype.a() * 0.16f, soundeffecttype.b());
                }
                else if (this.soundCounter <= 5) {
                    this.a(SoundEffects.me, soundeffecttype.a() * 0.16f, soundeffecttype.b());
                }
            }
            else if (!blockdata.k()) {
                ++this.soundCounter;
                this.a(SoundEffects.me, soundeffecttype.a() * 0.16f, soundeffecttype.b());
            }
            else {
                this.a(SoundEffects.md, soundeffecttype.a() * 0.16f, soundeffecttype.b());
            }
        }
    }
    
    @Override
    public MyDonkey getMyPet() {
        return (MyDonkey)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyDonkey.class, DataWatcherRegistry.k);
        SADDLE_WATCHER = DataWatcher.a((Class)EntityMyDonkey.class, DataWatcherRegistry.a);
        CHEST_WATCHER = DataWatcher.a((Class)EntityMyDonkey.class, DataWatcherRegistry.k);
    }
}
