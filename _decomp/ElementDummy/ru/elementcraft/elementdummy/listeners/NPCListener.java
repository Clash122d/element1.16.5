// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.listeners;

import lombok.Generated;
import org.bukkit.Material;
import ru.elementcraft.elementdummy.tasks.DamageAnimationTask;
import org.bukkit.util.Vector;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.util.DamageHandler;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import ru.elementcraft.elementdummy.WrappedNPC;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.event.NPCDamageEvent;
import ru.elementcraft.elementdummy.managers.DummyManager;
import ru.elementcraft.elementdummy.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

public class NPCListener implements Listener
{
    private final Plugin plugin;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final DummyManager dummyManager;
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onNPCDamageEvent(final NPCDamageEvent e) {
        final NPC npc = e.getNPC();
        if (npc == null) {
            return;
        }
        if (this.dummyManager.getNPCByUUID(npc.getUniqueId()) == null) {
            return;
        }
        e.setDamage(0);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onEntityTargetLivingEntityEvent(final EntityTargetLivingEntityEvent e) {
        final LivingEntity target = e.getTarget();
        if (target == null) {
            return;
        }
        if (this.dummyManager.getNPCByUUID(target.getUniqueId()) == null) {
            return;
        }
        e.setTarget((Entity)null);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onEntityDamageEvent(final EntityDamageEvent e) {
        final EntityDamageEvent.DamageCause damageCause = e.getCause();
        if (damageCause == EntityDamageEvent.DamageCause.ENTITY_ATTACK) {
            return;
        }
        final Entity entity = e.getEntity();
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity livingEntity = (LivingEntity)entity;
        final WrappedNPC wrappedNPC = this.dummyManager.getNPCByUUID(livingEntity.getUniqueId());
        if (wrappedNPC == null) {
            return;
        }
        this.handleNpcDamage(wrappedNPC, livingEntity, e.getDamage());
        e.setDamage(0.0);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onEntityDamageByEntityEvent(final EntityDamageByEntityEvent e) {
        final Entity entity = e.getEntity();
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        final LivingEntity livingEntity = (LivingEntity)entity;
        final WrappedNPC wrappedNPC = this.dummyManager.getNPCByUUID(livingEntity.getUniqueId());
        if (wrappedNPC == null) {
            return;
        }
        final Entity damager = e.getDamager();
        if (damager instanceof final Player player) {
            if (!this.canBuild(player, wrappedNPC.getLocation())) {
                player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDummyInteractInRegion());
                e.setCancelled(true);
                return;
            }
            if (!DamageHandler.isReceivingDamage(livingEntity)) {
                final ItemStack itemStack = player.getInventory().getItemInMainHand();
                if (itemStack != null && isHoe(itemStack.getType())) {
                    this.dummyManager.deleteDummy(wrappedNPC);
                    livingEntity.getWorld().dropItem(livingEntity.getLocation(), this.dummyManager.createDummyItemWithName(wrappedNPC.getNpc().getFullName()));
                    e.setCancelled(true);
                    return;
                }
            }
        }
        this.handleNpcDamage(wrappedNPC, livingEntity, e.getDamage());
        e.setDamage(0.0);
    }
    
    private boolean canBuild(final Player player, final Location location) {
        final WorldGuardPlugin wgPlugin = WorldGuardPlugin.inst();
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        return query.testBuild(BukkitAdapter.adapt(location), wgPlugin.wrapPlayer(player), new StateFlag[0]);
    }
    
    private void handleNpcDamage(final WrappedNPC wrappedNPC, final LivingEntity livingEntity, final double damage) {
        wrappedNPC.receiveDamage(this.configurationProvider, damage);
        livingEntity.setVelocity(new Vector());
        if (damage > 0.0) {
            new DamageAnimationTask(this.plugin.getLogger(), damage, livingEntity.getLocation(), (ComponentLike)((Configuration)this.configurationProvider.get()).getDamageHolo()).runTaskTimer(this.plugin, 0L, 1L);
        }
    }
    
    private static boolean isHoe(final Material material) {
        return material == Material.WOODEN_HOE || material == Material.STONE_HOE || material == Material.IRON_HOE || material == Material.GOLDEN_HOE || material == Material.DIAMOND_HOE;
    }
    
    @Generated
    public NPCListener(final Plugin plugin, final ConfigurationProvider<Configuration> configurationProvider, final DummyManager dummyManager) {
        this.plugin = plugin;
        this.configurationProvider = configurationProvider;
        this.dummyManager = dummyManager;
    }
}
