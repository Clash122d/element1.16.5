// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyDonkey;
import net.minecraft.server.v1_12_R1.SoundEffectType;
import net.minecraft.server.v1_12_R1.SoundEffects;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.EntityHorseAbstract;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.EntityItem;
import net.minecraft.server.v1_12_R1.Block;
import net.minecraft.server.v1_12_R1.Item;
import net.minecraft.server.v1_12_R1.Blocks;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import net.minecraft.server.v1_12_R1.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 1.6f)
public class EntityMyDonkey extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SADDLE_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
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
        final int i = (byte)this.datawatcher.get((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER);
        if (flag) {
            this.datawatcher.set((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER, (Object)(byte)(i | value));
        }
        else {
            this.datawatcher.set((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER, (Object)(byte)(i & ~value));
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
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.SADDLE && !this.getMyPet().hasSaddle() && !this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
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
                if (this.getMyPet().hasSaddle()) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                    entityitem.pickupDelay = 10;
                    final EntityItem entityItem2 = entityitem;
                    entityItem2.motY += this.random.nextFloat() * 0.05f;
                    this.world.addEntity((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setSaddle(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (Configuration.MyPet.Donkey.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.datawatcher.register((DataWatcherObject)EntityMyDonkey.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyDonkey.SADDLE_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyDonkey.OWNER_WATCHER, (Object)Optional.absent());
        this.datawatcher.register((DataWatcherObject)EntityMyDonkey.CHEST_WATCHER, (Object)false);
    }
    
    protected void initAttributes() {
        super.initAttributes();
        this.getAttributeMap().b(EntityHorseAbstract.attributeJumpStrength);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyDonkey.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.datawatcher.set((DataWatcherObject)EntityMyDonkey.CHEST_WATCHER, (Object)this.getMyPet().hasChest());
        this.applyVisual(4, this.getMyPet().hasSaddle());
    }
    
    @Override
    protected String getDeathSound() {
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
    
    @Override
    public void playStepSound(final BlockPosition pos, final Block block) {
        SoundEffectType soundeffecttype = block.getStepSound();
        if (this.world.getType(pos) == Blocks.SNOW) {
            soundeffecttype = Blocks.SNOW_LAYER.getStepSound();
        }
        if (this.isVehicle()) {
            ++this.soundCounter;
            if (this.soundCounter > 5 && this.soundCounter % 3 == 0) {
                this.a(SoundEffects.cL, soundeffecttype.a() * 0.15f, soundeffecttype.b());
            }
            else if (this.soundCounter <= 5) {
                this.a(SoundEffects.cR, soundeffecttype.a() * 0.15f, soundeffecttype.b());
            }
        }
        else if (!block.getBlockData().getMaterial().isLiquid()) {
            ++this.soundCounter;
            this.a(SoundEffects.cR, soundeffecttype.a() * 0.15f, soundeffecttype.b());
        }
        else {
            this.a(SoundEffects.cQ, soundeffecttype.a() * 0.15f, soundeffecttype.b());
        }
    }
    
    @Override
    public MyDonkey getMyPet() {
        return (MyDonkey)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyDonkey.class, DataWatcherRegistry.h);
        SADDLE_WATCHER = DataWatcher.a((Class)EntityMyDonkey.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyDonkey.class, DataWatcherRegistry.m);
        CHEST_WATCHER = DataWatcher.a((Class)EntityMyDonkey.class, DataWatcherRegistry.h);
    }
}
