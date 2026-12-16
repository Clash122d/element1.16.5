// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyPig;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_20_R4.inventory.CraftItemStack;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.server.level.EntityPlayer;
import org.bukkit.scheduler.BukkitRunnable;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.protocol.game.PacketPlayOutAttachEntity;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyPet;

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
    protected String getMyPetDeathSound() {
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
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (enumhand == EnumHand.b) {
            if (itemStack != null && itemStack.g() == Items.uK) {
                ((WorldServer)this.dP()).l().a((Entity)this, (Packet)new PacketPlayOutAttachEntity((Entity)this, (Entity)null));
                entityhuman.a(EnumHand.b, ItemStack.l);
                new BukkitRunnable(this) {
                    public void run() {
                        if (entityhuman instanceof EntityPlayer) {
                            entityhuman.a(EnumHand.b, itemStack);
                            final Player p = (Player)entityhuman.getBukkitEntity();
                            if (!p.isOnline()) {
                                p.saveData();
                            }
                        }
                    }
                }.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
            }
            return EnumInteractionResult.c;
        }
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.g() == Items.nL && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.l && !entityhuman.gd().d) {
                    itemStack.h(1);
                    if (itemStack.I() <= 0) {
                        entityhuman.gc().a(entityhuman.gc().k, ItemStack.l);
                    }
                }
                return EnumInteractionResult.c;
            }
            if (itemStack.g() == Items.rV && this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.dP(), this.du(), this.dw() + 1.0, this.dA(), CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                entityitem.j = 10;
                entityitem.h(entityitem.ds().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                this.dP().b((Entity)entityitem);
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setSaddle(null);
                if (itemStack != ItemStack.l && !entityhuman.gd().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                    }
                    catch (final Error error) {}
                }
                return EnumInteractionResult.c;
            }
            if (Configuration.MyPet.Pig.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.l && !entityhuman.gd().d) {
                    itemStack.h(1);
                    if (itemStack.I() <= 0) {
                        entityhuman.gc().a(entityhuman.gc().k, ItemStack.l);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.c;
            }
        }
        return EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyPig.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyPig.SADDLE_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.ap().a((DataWatcherObject)EntityMyPig.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.ap().a((DataWatcherObject)EntityMyPig.SADDLE_WATCHER, (Object)this.getMyPet().hasSaddle());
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
        AGE_WATCHER = DataWatcher.a((Class)EntityMyPig.class, DataWatcherRegistry.k);
        SADDLE_WATCHER = DataWatcher.a((Class)EntityMyPig.class, DataWatcherRegistry.k);
    }
}
