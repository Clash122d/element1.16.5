// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.listener;

import net.minelink.ctplus.event.NpcDespawnEvent;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Callable;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import java.util.UUID;
import org.bukkit.plugin.Plugin;
import net.minelink.ctplus.event.NpcDespawnReason;
import org.bukkit.Bukkit;
import org.bukkit.event.entity.PlayerDeathEvent;
import net.minelink.ctplus.Npc;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import net.minelink.ctplus.event.CombatLogEvent;
import java.util.Iterator;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.entity.Player;
import net.minelink.ctplus.CombatTagPlus;
import org.bukkit.event.Listener;

public final class NpcListener implements Listener
{
    private final CombatTagPlus plugin;
    
    public NpcListener(final CombatTagPlus plugin) {
        this.plugin = plugin;
    }
    
    private static double getRealMaxHealth(final Player npcPlayer) {
        double health = npcPlayer.getMaxHealth();
        for (final PotionEffect p : npcPlayer.getActivePotionEffects()) {
            if (p.getType().equals((Object)PotionEffectType.HEALTH_BOOST)) {
                health -= (p.getAmplifier() + 1) * 4;
            }
        }
        return health;
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCombatLog(final CombatLogEvent event) {
        final Player player = event.getPlayer();
        if (this.plugin.getSettings().instantlyKill()) {
            return;
        }
        this.plugin.getNpcManager().spawn(player);
    }
    
    @EventHandler
    public void despawnNpc(final PlayerJoinEvent event) {
        final Npc npc = this.plugin.getNpcManager().getSpawnedNpc(event.getPlayer().getUniqueId());
        if (npc != null) {
            this.plugin.getNpcManager().despawn(npc);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void despawnNpc(final PlayerDeathEvent event) {
        final Player player = event.getEntity();
        if (!this.plugin.getNpcPlayerHelper().isNpc(player)) {
            return;
        }
        final UUID id = this.plugin.getNpcPlayerHelper().getIdentity(player).getId();
        final Npc npc = this.plugin.getNpcManager().getSpawnedNpc(id);
        if (npc == null) {
            return;
        }
        this.plugin.getTagManager().untag(id);
        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                NpcListener.this.plugin.getNpcManager().despawn(npc, NpcDespawnReason.DEATH);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.NORMAL)
    public void onNPCDamage(final EntityDamageByEntityEvent event) {
        final Entity damager = event.getDamager();
        if (damager instanceof final Player attacker) {
            final Entity entity = event.getEntity();
            if (entity instanceof final Player npc) {
                if (this.plugin.getNpcPlayerHelper().isNpc((Player)event.getEntity())) {
                    final UUID npcPlayerId = this.plugin.getNpcPlayerHelper().getIdentity(npc).getId();
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void updateDespawnTime(final EntityDamageByEntityEvent event) {
        if (!this.plugin.getSettings().resetDespawnTimeOnHit()) {
            return;
        }
        final Entity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        if (!this.plugin.getNpcPlayerHelper().isNpc(player)) {
            return;
        }
        final UUID npcId = this.plugin.getNpcPlayerHelper().getIdentity(player).getId();
        final Npc npc = this.plugin.getNpcManager().getSpawnedNpc(npcId);
        if (this.plugin.getNpcManager().hasDespawnTask(npc)) {
            final long despawnTime = System.currentTimeMillis() + this.plugin.getSettings().getNpcDespawnMillis();
            this.plugin.getNpcManager().getDespawnTask(npc).setTime(despawnTime);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void syncOffline(final PlayerDeathEvent event) {
        final Player player = event.getEntity();
        if (!this.plugin.getNpcPlayerHelper().isNpc(player)) {
            return;
        }
        this.plugin.getTagManager().untag(player.getUniqueId());
        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                NpcListener.this.plugin.getNpcPlayerHelper().syncOffline(player);
            }
        });
    }
    
    @EventHandler
    public void syncOffline(final AsyncPlayerPreLoginEvent event) {
        if (event.getLoginResult() != AsyncPlayerPreLoginEvent.Result.ALLOWED) {
            return;
        }
        final UUID playerId = event.getUniqueId();
        if (!this.plugin.getNpcManager().npcExists(playerId)) {
            return;
        }
        final Future<?> future = Bukkit.getScheduler().callSyncMethod((Plugin)this.plugin, (Callable)new Callable<Void>() {
            @Override
            public Void call() throws Exception {
                final Npc npc = NpcListener.this.plugin.getNpcManager().getSpawnedNpc(playerId);
                if (npc == null) {
                    return null;
                }
                NpcListener.this.plugin.getNpcPlayerHelper().syncOffline(npc.getEntity());
                return null;
            }
        });
        try {
            future.get();
        }
        catch (final InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
    
    @EventHandler
    public void syncOffline(final NpcDespawnEvent event) {
        final Npc npc = event.getNpc();
        final Player player = this.plugin.getPlayerCache().getPlayer(npc.getIdentity().getId());
        if (player == null) {
            this.plugin.getNpcPlayerHelper().syncOffline(npc.getEntity());
            return;
        }
        final Player npcPlayer = npc.getEntity();
        player.setMaximumAir(npcPlayer.getMaximumAir());
        player.setRemainingAir(npcPlayer.getRemainingAir());
        player.setHealthScale(npcPlayer.getHealthScale());
        player.setMaxHealth(getRealMaxHealth(npcPlayer));
        player.setHealth(npcPlayer.getHealth());
        player.setTotalExperience(npcPlayer.getTotalExperience());
        player.setFoodLevel(npcPlayer.getFoodLevel());
        player.setExhaustion(npcPlayer.getExhaustion());
        player.setSaturation(npcPlayer.getSaturation());
        player.setFireTicks(npcPlayer.getFireTicks());
        player.getInventory().setContents(npcPlayer.getInventory().getContents());
        player.getInventory().setArmorContents(npcPlayer.getInventory().getArmorContents());
        player.addPotionEffects(npcPlayer.getActivePotionEffects());
    }
}
