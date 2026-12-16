// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyPig;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.EntityItem;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import org.bukkit.scheduler.BukkitRunnable;
import net.minecraft.server.v1_12_R1.Packet;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.PacketPlayOutAttachEntity;
import net.minecraft.server.v1_12_R1.WorldServer;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 0.9f)
public class EntityMyPig extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Boolean> SADDLE_WATCHER;
    
    public EntityMyPig(final World world, final MyPet myPet) {
        super(world, myPet);
        this.indirectRiding = true;
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.pig.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.pig.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.pig.ambient";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (enumhand == EnumHand.OFF_HAND) {
            if (itemStack != null && itemStack.getItem() == Items.LEAD) {
                ((WorldServer)this.world).getTracker().a((Entity)this, (Packet)new PacketPlayOutAttachEntity((Entity)this, (Entity)null));
                entityhuman.a(EnumHand.OFF_HAND, ItemStack.a);
                new BukkitRunnable() {
                    public void run() {
                        if (entityhuman instanceof EntityPlayer) {
                            entityhuman.a(EnumHand.OFF_HAND, itemStack);
                            final Player p = (Player)entityhuman.getBukkitEntity();
                            if (!p.isOnline()) {
                                p.saveData();
                            }
                        }
                    }
                }.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
            }
            return true;
        }
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.SADDLE && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                entityitem.pickupDelay = 10;
                final EntityItem entityItem = entityitem;
                entityItem.motY += this.random.nextFloat() * 0.05f;
                this.world.addEntity((Entity)entityitem);
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setSaddle(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (Configuration.MyPet.Pig.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.datawatcher.register((DataWatcherObject)EntityMyPig.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyPig.SADDLE_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyPig.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.datawatcher.set((DataWatcherObject)EntityMyPig.SADDLE_WATCHER, (Object)this.getMyPet().hasSaddle());
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.pig.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyPig getMyPet() {
        return (MyPig)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyPig.class, DataWatcherRegistry.h);
        SADDLE_WATCHER = DataWatcher.a((Class)EntityMyPig.class, DataWatcherRegistry.h);
    }
}
