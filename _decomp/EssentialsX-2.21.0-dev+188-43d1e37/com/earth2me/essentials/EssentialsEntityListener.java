// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.PotionSplashEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.enchantments.Enchantment;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.Location;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.entity.Arrow;
import org.bukkit.event.entity.EntityCombustByEntityEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.Material;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import net.ess3.api.IEssentials;
import java.util.regex.Pattern;
import org.bukkit.event.Listener;

public class EssentialsEntityListener implements Listener
{
    private static final transient Pattern powertoolPlayer;
    private final IEssentials ess;
    
    public EssentialsEntityListener(final IEssentials ess) {
        this.ess = ess;
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void onEntityDamage(final EntityDamageByEntityEvent event) {
        final Entity eAttack = event.getDamager();
        final Entity eDefend = event.getEntity();
        if (eAttack instanceof Player) {
            final User attacker = this.ess.getUser((Player)eAttack);
            if (eDefend instanceof Player) {
                this.onPlayerVsPlayerDamage(event, (Player)eDefend, attacker);
            }
            else if (eDefend instanceof Ageable) {
                final ItemStack hand = Inventories.getItemInMainHand(attacker.getBase());
                if (this.ess.getSettings().isMilkBucketEasterEggEnabled() && hand != null && hand.getType() == Material.MILK_BUCKET) {
                    ((Ageable)eDefend).setBaby();
                    hand.setType(Material.BUCKET);
                    Inventories.setItemInMainHand(attacker.getBase(), hand);
                    attacker.getBase().updateInventory();
                    event.setCancelled(true);
                }
            }
            attacker.updateActivityOnInteract(true);
        }
        else if (eAttack instanceof Projectile && eDefend instanceof Player) {
            final Projectile projectile = (Projectile)event.getDamager();
            final Object shooter = projectile.getShooter();
            if (shooter instanceof Player) {
                final User attacker2 = this.ess.getUser((Player)shooter);
                this.onPlayerVsPlayerDamage(event, (Player)eDefend, attacker2);
                attacker2.updateActivityOnInteract(true);
            }
        }
    }
    
    private void onPlayerVsPlayerDamage(final EntityDamageByEntityEvent event, final Player defender, final User attacker) {
        if (this.ess.getSettings().getLoginAttackDelay() > 0L && System.currentTimeMillis() < attacker.getLastLogin() + this.ess.getSettings().getLoginAttackDelay() && !attacker.isAuthorized("essentials.pvpdelay.exempt")) {
            event.setCancelled(true);
        }
        if (!defender.equals((Object)attacker.getBase()) && (attacker.hasInvulnerabilityAfterTeleport() || this.ess.getUser(defender).hasInvulnerabilityAfterTeleport())) {
            event.setCancelled(true);
        }
        if (attacker.isGodModeEnabled() && !attacker.isAuthorized("essentials.god.pvp")) {
            event.setCancelled(true);
        }
        if (attacker.isHidden() && !attacker.isAuthorized("essentials.vanish.pvp")) {
            event.setCancelled(true);
        }
        if (attacker.arePowerToolsEnabled()) {
            this.onPlayerVsPlayerPowertool(event, defender, attacker);
        }
    }
    
    private void onPlayerVsPlayerPowertool(final EntityDamageByEntityEvent event, final Player defender, final User attacker) {
        final List<String> commandList = attacker.getPowertool(Inventories.getItemInHand(attacker.getBase()));
        if (commandList != null && !commandList.isEmpty()) {
            for (final String tempCommand : commandList) {
                final String command = EssentialsEntityListener.powertoolPlayer.matcher(tempCommand).replaceAll(defender.getName());
                if (command != null && !command.isEmpty() && !command.equals(tempCommand)) {
                    class PowerToolInteractTask implements Runnable
                    {
                        @Override
                        public void run() {
                            attacker.getBase().chat("/" + command);
                            EssentialsEntityListener.this.ess.getLogger().log(Level.INFO, String.format("[PT] %s issued server command: /%s", attacker.getName(), command));
                        }
                    }
                    this.ess.scheduleSyncDelayedTask(new PowerToolInteractTask());
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityDamage(final EntityDamageEvent event) {
        if (event.getEntity() instanceof Player && this.ess.getUser((Player)event.getEntity()).isGodModeEnabled()) {
            final Player player = (Player)event.getEntity();
            player.setFireTicks(0);
            player.setRemainingAir(player.getMaximumAir());
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityCombust(final EntityCombustEvent event) {
        if (event.getEntity() instanceof Player && this.ess.getUser((Player)event.getEntity()).isGodModeEnabled()) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onEntityCombustByEntity(final EntityCombustByEntityEvent event) {
        if (event.getCombuster() instanceof Arrow && event.getEntity() instanceof Player) {
            final Arrow combuster = (Arrow)event.getCombuster();
            if (combuster.getShooter() instanceof Player) {
                final Player shooter = (Player)combuster.getShooter();
                if (shooter.hasMetadata("NPC")) {
                    return;
                }
                final User srcCombuster = this.ess.getUser(shooter.getUniqueId());
                if (srcCombuster.isGodModeEnabled() && !srcCombuster.isAuthorized("essentials.god.pvp")) {
                    event.setCancelled(true);
                }
                if (srcCombuster.isHidden() && !srcCombuster.isAuthorized("essentials.vanish.pvp")) {
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerDeathEvent(final PlayerDeathEvent event) {
        final Entity entity = (Entity)event.getEntity();
        if (entity.hasMetadata("NPC")) {
            return;
        }
        final User user = this.ess.getUser(event.getEntity());
        if (this.ess.getSettings().infoAfterDeath()) {
            final Location loc = user.getLocation();
            user.sendTl("infoAfterDeath", loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        }
        if (user.isAuthorized("essentials.back.ondeath") && !this.ess.getSettings().isCommandDisabled("back")) {
            user.setLastLocation();
            user.sendTl("backAfterDeath", new Object[0]);
        }
        if (!this.ess.getSettings().areDeathMessagesEnabled()) {
            event.setDeathMessage("");
        }
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void onPlayerDeathExpEvent(final PlayerDeathEvent event) {
        final User user = this.ess.getUser(event.getEntity());
        if (user.isAuthorized("essentials.keepxp")) {
            event.setKeepLevel(true);
            event.setDroppedExp(0);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void onPlayerDeathInvEvent(final PlayerDeathEvent event) {
        final User user = this.ess.getUser(event.getEntity());
        if (user.isAuthorized("essentials.keepinv")) {
            event.setKeepInventory(true);
            final ItemStack[] inventory2;
            final ItemStack[] inventory = inventory2 = Inventories.getInventory(event.getEntity(), true);
            for (final ItemStack item : inventory2) {
                if (item != null) {
                    event.getDrops().remove(item);
                }
            }
            final ISettings.KeepInvPolicy vanish = this.ess.getSettings().getVanishingItemsPolicy();
            final ISettings.KeepInvPolicy bind = this.ess.getSettings().getBindingItemsPolicy();
            if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_11_2_R01) && (vanish != ISettings.KeepInvPolicy.KEEP || bind != ISettings.KeepInvPolicy.KEEP)) {
                Inventories.removeItems(user.getBase(), stack -> {
                    if (vanish != ISettings.KeepInvPolicy.KEEP && stack.getEnchantments().containsKey(Enchantment.VANISHING_CURSE)) {
                        if (vanish == ISettings.KeepInvPolicy.DROP) {
                            event.getDrops().add(stack.clone());
                        }
                        return true;
                    }
                    else if (bind != ISettings.KeepInvPolicy.KEEP && stack.getEnchantments().containsKey(Enchantment.BINDING_CURSE)) {
                        if (bind == ISettings.KeepInvPolicy.DROP) {
                            event.getDrops().add(stack.clone());
                        }
                        return true;
                    }
                    else {
                        return false;
                    }
                }, true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onFoodLevelChange(final FoodLevelChangeEvent event) {
        if (event.getEntity() instanceof Player) {
            final User user = this.ess.getUser((Player)event.getEntity());
            if (user.isGodModeEnabled()) {
                if (user.isGodModeEnabledRaw()) {
                    user.getBase().setFoodLevel(20);
                    user.getBase().setSaturation(10.0f);
                }
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityRegainHealth(final EntityRegainHealthEvent event) {
        if (event.getRegainReason() == EntityRegainHealthEvent.RegainReason.SATIATED && event.getEntity() instanceof Player && this.ess.getUser((Player)event.getEntity()).isAfk() && this.ess.getSettings().getFreezeAfkPlayers()) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onPotionSplashEvent(final PotionSplashEvent event) {
        for (final LivingEntity entity : event.getAffectedEntities()) {
            if (entity instanceof Player && this.ess.getUser((Player)entity).isGodModeEnabled()) {
                event.setIntensity(entity, 0.0);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityShootBow(final EntityShootBowEvent event) {
        if (event.getEntity() instanceof Player) {
            final User user = this.ess.getUser((Player)event.getEntity());
            if (user.isAfk()) {
                user.updateActivityOnInteract(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityTarget(final EntityTargetEvent event) {
        if (event.getTarget() instanceof Player) {
            final User user = this.ess.getUser((Player)event.getTarget());
            if (user.isVanished()) {
                event.setCancelled(true);
            }
        }
    }
    
    static {
        powertoolPlayer = Pattern.compile("\\{player\\}");
    }
}
