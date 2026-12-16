// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyEnderman;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import org.bukkit.craftbukkit.v1_16_R3.util.CraftMagicNumbers;
import de.Keyle.MyPet.api.Util;
import net.minecraft.server.v1_16_R3.Item;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_16_R3.CompatManager;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.EntityItem;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_16_R3.Items;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.IBlockData;
import java.util.Optional;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 2.55f)
public class EntityMyEnderman extends EntityMyPet
{
    private static final DataWatcherObject<Optional<IBlockData>> BLOCK_WATCHER;
    private static final DataWatcherObject<Boolean> SCREAMING_WATCHER;
    
    public EntityMyEnderman(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.enderman.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.enderman.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return this.getMyPet().isScreaming() ? "entity.enderman.scream" : "entity.enderman.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.SHEARS && this.getMyPet().hasBlock() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.world, this.locX(), this.locY() + 1.0, this.locZ(), CraftItemStack.asNMSCopy(this.getMyPet().getBlock()));
                entityitem.pickupDelay = 10;
                entityitem.setMot(entityitem.getMot().add(0.0, (double)(this.random.nextFloat() * 0.05f), 0.0));
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setBlock(null);
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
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
                return EnumInteractionResult.CONSUME;
            }
            if (this.getMyPet().getBlock() == null && Util.isBetween(1, 255, Item.getId(itemStack.getItem())) && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setBlock(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                return EnumInteractionResult.CONSUME;
            }
        }
        return EnumInteractionResult.PASS;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyEnderman.BLOCK_WATCHER, (Object)Optional.empty());
        this.getDataWatcher().register((DataWatcherObject)EntityMyEnderman.SCREAMING_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        Optional<IBlockData> block;
        if (this.getMyPet().getBlock() != null) {
            final IBlockData data = CraftMagicNumbers.getBlock(this.getMyPet().getBlock().getData());
            block = Optional.ofNullable(data);
        }
        else {
            block = Optional.empty();
        }
        this.getDataWatcher().set((DataWatcherObject)EntityMyEnderman.BLOCK_WATCHER, (Object)block);
        this.getDataWatcher().set((DataWatcherObject)EntityMyEnderman.SCREAMING_WATCHER, (Object)this.getMyPet().isScreaming());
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
        BLOCK_WATCHER = DataWatcher.a((Class)EntityMyEnderman.class, DataWatcherRegistry.h);
        SCREAMING_WATCHER = DataWatcher.a((Class)EntityMyEnderman.class, DataWatcherRegistry.i);
    }
}
