// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyDonkey;
import net.minecraft.world.level.block.SoundEffectType;
import net.minecraft.sounds.SoundEffects;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.core.BlockPosition;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import org.bukkit.craftbukkit.v1_21_R2.inventory.CraftItemStack;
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
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;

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
        final int i = (byte)this.au().a((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER);
        if (flag) {
            this.au().a((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER, (Object)(byte)(i | value));
        }
        else {
            this.au().a((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER, (Object)(byte)(i & ~value));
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
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (itemStack != null && this.canUseItem()) {
            if (itemStack.h() == Items.oe && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (itemStack.h() == Item.a(Blocks.cD) && this.getOwner().getPlayer().isSneaking() && !this.getMyPet().hasChest() && this.canEquip()) {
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
                if (this.getMyPet().hasSaddle()) {
                    final EntityItem entityitem = new EntityItem(this.dW(), this.dB(), this.dD() + 1.0, this.dH(), CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                    entityitem.i = 10;
                    entityitem.h(entityitem.dz().b(0.0, (double)(this.ae.i() * 0.05f), 0.0));
                    this.dW().b((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setSaddle(null);
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                    }
                    catch (final Error error) {}
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (Configuration.MyPet.Donkey.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        builder.a((DataWatcherObject)EntityMyDonkey.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyDonkey.CHEST_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyDonkey.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.au().a((DataWatcherObject)EntityMyDonkey.CHEST_WATCHER, (Object)this.getMyPet().hasChest());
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
        if (!blockdata.n()) {
            final IBlockData blockdataUp = this.dW().a_(blockposition.d());
            SoundEffectType soundeffecttype = blockdata.A();
            if (blockdataUp.b() == Blocks.ea) {
                soundeffecttype = blockdata.A();
            }
            if (this.ca()) {
                ++this.soundCounter;
                if (this.soundCounter > 5 && this.soundCounter % 3 == 0) {
                    this.a(SoundEffects.ne, soundeffecttype.a() * 0.16f, soundeffecttype.b());
                }
                else if (this.soundCounter <= 5) {
                    this.a(SoundEffects.nk, soundeffecttype.a() * 0.16f, soundeffecttype.b());
                }
            }
            else if (!blockdata.n()) {
                ++this.soundCounter;
                this.a(SoundEffects.nk, soundeffecttype.a() * 0.16f, soundeffecttype.b());
            }
            else {
                this.a(SoundEffects.nj, soundeffecttype.a() * 0.16f, soundeffecttype.b());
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
