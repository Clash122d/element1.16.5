// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import org.bukkit.entity.Entity;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.block.Block;
import org.bukkit.Location;
import ru.cwcode.cwutils.numbers.Rand;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.entity.EntityExplodeEvent;
import ru.cwcode.cwutils.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.Material;
import java.util.Set;

public class CustomTNT extends AbstractCustomTNT
{
    public static final String CUSTOM_TNT_TYPE_TAG = "custom_tnt_type";
    public static final String SECONDARY_EXPLOSION_TAG = "custom_tnt_secondary";
    private Set<Material> breakUnbreakableBlocks;
    private int unbreakableBlocksBreakRange;
    
    public CustomTNT() {
        this.breakUnbreakableBlocks = Set.of();
        this.unbreakableBlocksBreakRange = 3;
    }
    
    @Override
    protected void initializeEventHandlers() {
        this.subscribe(EntityDamageByEntityEvent.class, EventPriority.HIGHEST, (EventHandler.TemporaryEvent<EntityDamageByEntityEvent>)(event -> {
            if (event.isCancelled()) {
                return;
            }
            final Entity patt1061$temp = event.getDamager();
            if (patt1061$temp instanceof final TNTPrimed tnt) {
                if (NBT.getPersistentData((Entity)tnt, readableNBT -> readableNBT.hasTag("custom_tnt_secondary"))) {
                    event.setCancelled(true);
                }
            }
        }));
        this.initializeExplosionHandler(EventPriority.HIGHEST);
    }
    
    @Override
    protected String getTntTypeTag() {
        return "custom_tnt_type";
    }
    
    @Override
    protected void handleExplosion(final EntityExplodeEvent event, final TNTPrimed tnt) {
        if (this.breakUnbreakableBlocks.isEmpty()) {
            return;
        }
        final Location location = event.getLocation();
        event.blockList().clear();
        final int squaredRange = this.unbreakableBlocksBreakRange * this.unbreakableBlocksBreakRange;
        for (int x = -this.unbreakableBlocksBreakRange; x <= this.unbreakableBlocksBreakRange; ++x) {
            for (int y = -this.unbreakableBlocksBreakRange; y <= this.unbreakableBlocksBreakRange; ++y) {
                for (int z = -this.unbreakableBlocksBreakRange; z <= this.unbreakableBlocksBreakRange; ++z) {
                    final Location blockLocation = location.clone().add((double)x, (double)y, (double)z);
                    final Block block = blockLocation.getBlock();
                    if (this.breakUnbreakableBlocks.contains(block.getType())) {
                        final double chanceToBreak = NumbersUtils.bound(1.0 - location.distanceSquared(blockLocation) / squaredRange, 0.0, 1.0);
                        if (Rand.testChance(chanceToBreak)) {
                            event.blockList().add(block);
                        }
                    }
                }
            }
        }
        this.createSecondaryExplosion(event.getLocation());
    }
    
    private void createSecondaryExplosion(final Location location) {
        location.getWorld().spawn(location.toCenterLocation(), (Class)TNTPrimed.class, tntPrimed -> {
            this.configureTntPrimed(tntPrimed);
            tntPrimed.setFuseTicks(0);
            tntPrimed.setSource(tntPrimed.getSource());
            NBT.modifyPersistentData((Entity)tntPrimed, readWriteNBT -> readWriteNBT.setBoolean("custom_tnt_secondary", Boolean.valueOf(true)));
        }, CreatureSpawnEvent.SpawnReason.CUSTOM);
    }
}
