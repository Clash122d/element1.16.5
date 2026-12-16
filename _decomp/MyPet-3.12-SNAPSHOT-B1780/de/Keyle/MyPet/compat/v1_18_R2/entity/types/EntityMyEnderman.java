// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_18_R2.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyEnderman;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import org.bukkit.craftbukkit.v1_18_R2.util.CraftMagicNumbers;
import de.Keyle.MyPet.api.Util;
import net.minecraft.world.item.Item;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_18_R2.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_18_R2.inventory.CraftItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.state.IBlockData;
import java.util.Optional;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_18_R2.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 2.55f)
public class EntityMyEnderman extends EntityMyPet
{
    private static final DataWatcherObject<Optional<IBlockData>> BLOCK_WATCHER;
    private static final DataWatcherObject<Boolean> SCREAMING_WATCHER;
    
    public EntityMyEnderman(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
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
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.c() == Items.pq && this.getMyPet().hasBlock() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.s, this.dc(), this.de() + 1.0, this.di(), CraftItemStack.asNMSCopy(this.getMyPet().getBlock()));
                entityitem.ap = 10;
                entityitem.g(entityitem.da().b(0.0, (double)(this.R.nextFloat() * 0.05f), 0.0));
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setBlock(null);
                if (itemStack != ItemStack.b && !entityhuman.fs().d) {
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
            if (this.getMyPet().getBlock() == null && Util.isBetween(1, 255, Item.a(itemStack.c())) && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setBlock(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.fs().d) {
                    itemStack.g(1);
                    if (itemStack.J() <= 0) {
                        entityhuman.fr().a(entityhuman.fr().k, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void a_() {
        super.a_();
        this.ai().a((DataWatcherObject)EntityMyEnderman.BLOCK_WATCHER, (Object)Optional.empty());
        this.ai().a((DataWatcherObject)EntityMyEnderman.SCREAMING_WATCHER, (Object)false);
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
        this.ai().b((DataWatcherObject)EntityMyEnderman.BLOCK_WATCHER, (Object)block);
        this.ai().b((DataWatcherObject)EntityMyEnderman.SCREAMING_WATCHER, (Object)this.getMyPet().isScreaming());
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
