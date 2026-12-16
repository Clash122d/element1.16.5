// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.cwcode.cwutils.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.entity.Entity;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.event.entity.CreatureSpawnEvent;
import dev.lone.itemsadder.api.CustomBlock;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Arrow;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.block.Block;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.EntityExplodeEvent;
import ru.cwcode.tkach.customitems.CustomItems;
import org.bukkit.Material;
import java.util.Set;
import org.bukkit.plugin.java.JavaPlugin;
import lombok.Generated;
import java.util.logging.Logger;

public abstract class AbstractCustomTNT extends CustomItem
{
    @Generated
    private static final Logger log;
    protected transient JavaPlugin plugin;
    protected float yield;
    protected boolean isIncendiary;
    protected int fuseTicks;
    protected Set<Material> activatedWith;
    
    public AbstractCustomTNT() {
        this.yield = 2.0f;
        this.isIncendiary = false;
        this.fuseTicks = 60;
        this.activatedWith = Set.of(Material.FLINT_AND_STEEL, Material.FIRE_CHARGE);
        this.plugin = JavaPlugin.getPlugin((Class)CustomItems.class);
        this.initializeEventHandlers();
    }
    
    protected abstract void initializeEventHandlers();
    
    protected abstract String getTntTypeTag();
    
    protected abstract void handleExplosion(final EntityExplodeEvent event, final TNTPrimed tnt);
    
    @Override
    public void handleRedstonePower(final Block block) {
        this.activateTnt(block);
    }
    
    @Override
    public void handleEventOnBlock(final PlayerInteractEvent event) {
        if (!this.activatedWith.contains(event.getMaterial())) {
            return;
        }
        event.setCancelled(true);
        final ItemStack item = event.getItem();
        final ItemMeta itemMeta = item.getItemMeta();
        if (itemMeta instanceof final Damageable damageable) {
            if (item.getType().getMaxDurability() <= damageable.getDamage()) {
                item.subtract();
            }
            else {
                damageable.setDamage(damageable.getDamage() + 1);
                item.setItemMeta((ItemMeta)damageable);
            }
        }
        this.activateTnt(event.getClickedBlock());
    }
    
    @Override
    public void handleExplodeOnBlock(final BlockExplodeEvent event, final Block block) {
        event.blockList().remove(block);
        this.activateTnt(block);
    }
    
    @Override
    public void handleExplodeOnBlock(final EntityExplodeEvent event, final Block block) {
        event.blockList().remove(block);
        this.activateTnt(block);
    }
    
    @Override
    public void handleEventOnBlock(final ProjectileHitEvent event) {
        final Projectile entity = event.getEntity();
        boolean b = false;
        Label_0044: {
            Label_0039: {
                if (entity instanceof final Arrow arrow) {
                    if (arrow.getFireTicks() > 0) {
                        break Label_0039;
                    }
                }
                if (!(event.getEntity() instanceof Fireball)) {
                    b = false;
                    break Label_0044;
                }
            }
            b = true;
        }
        final boolean shouldPrime = b;
        if (shouldPrime) {
            this.activateTnt(event.getHitBlock());
        }
    }
    
    protected void activateTnt(final Block block) {
        try {
            if (block == null) {
                return;
            }
            if (block.getType() == Material.AIR) {
                return;
            }
            final boolean isRemoved = CustomBlock.remove(block.getLocation());
            AbstractCustomTNT.log.warning(isRemoved + " " + String.valueOf(block.getLocation()));
            block.getWorld().spawn(block.getLocation().toCenterLocation(), (Class)TNTPrimed.class, tntPrimed -> {
                this.configureTntPrimed(tntPrimed);
                NBT.modifyPersistentData((Entity)tntPrimed, readWriteNBT -> readWriteNBT.setString(this.getTntTypeTag(), this.getKey()));
            }, CreatureSpawnEvent.SpawnReason.CUSTOM);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    protected void configureTntPrimed(final TNTPrimed tntPrimed) {
        tntPrimed.setYield(this.yield);
        tntPrimed.setFuseTicks(this.fuseTicks);
        tntPrimed.setIsIncendiary(this.isIncendiary);
    }
    
    protected String getCustomTntType(final TNTPrimed tnt) {
        return (String)NBT.getPersistentData((Entity)tnt, readWriteNBT -> readWriteNBT.getOrDefault(this.getTntTypeTag(), (Object)""));
    }
    
    protected void initializeExplosionHandler(final EventPriority priority) {
        this.subscribe(EntityExplodeEvent.class, priority, (EventHandler.TemporaryEvent<EntityExplodeEvent>)(event -> {
            if (event.isCancelled()) {
                return;
            }
            final Entity patt4250$temp = event.getEntity();
            if (!(patt4250$temp instanceof TNTPrimed)) {
                return;
            }
            final TNTPrimed tnt = (TNTPrimed)patt4250$temp;
            final String customTntType = this.getCustomTntType(tnt);
            if (!this.getKey().equals(customTntType)) {
                return;
            }
            this.handleExplosion(event, tnt);
        }));
    }
    
    static {
        log = Logger.getLogger(AbstractCustomTNT.class.getName());
    }
}
