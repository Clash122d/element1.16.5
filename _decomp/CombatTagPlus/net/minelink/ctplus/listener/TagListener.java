// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.listener;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import net.minelink.ctplus.task.SafeLogoutTask;
import net.minelink.ctplus.task.TagUpdateTask;
import net.minelink.ctplus.event.PlayerCombatTagEvent;
import java.util.List;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import net.minelink.ctplus.Tag;
import java.util.EnumSet;
import org.bukkit.Bukkit;
import net.minelink.ctplus.TagManager;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import java.util.Iterator;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.potion.PotionEffect;
import org.bukkit.event.entity.PotionSplashEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Creature;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import org.bukkit.entity.AnimalTamer;
import org.bukkit.entity.Tameable;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import java.util.Objects;
import org.bukkit.entity.Player;
import org.bukkit.GameMode;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import net.minelink.ctplus.CombatTagPlus;
import org.bukkit.potion.PotionEffectType;
import java.util.Set;
import org.bukkit.event.Listener;

public final class TagListener implements Listener
{
    private static final Set<PotionEffectType> harmfulEffects;
    private final CombatTagPlus plugin;
    
    public TagListener(final CombatTagPlus plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void tagPlayer(final EntityDamageByEntityEvent event) {
        final Entity victimEntity = event.getEntity();
        final Entity attackerEntity = event.getDamager();
        Player victim = this.determineVictim(victimEntity);
        if (victim == null) {
            return;
        }
        if (victim.getGameMode() == GameMode.CREATIVE && this.plugin.getSettings().disableCreativeTags()) {
            victim = null;
        }
        final LivingEntity attacker = this.determineAttacker(attackerEntity, victim);
        if (attacker == null) {
            return;
        }
        final Player attackingPlayer = (attacker instanceof Player) ? attacker : null;
        if (Objects.equals(victim, attacker) && this.plugin.getSettings().disableSelfTagging()) {
            return;
        }
        if (attackingPlayer != null && attackingPlayer.getGameMode() == GameMode.CREATIVE && this.plugin.getSettings().disableCreativeTags()) {
            return;
        }
        this.plugin.getTagManager().tag(victim, attackingPlayer);
    }
    
    @Nullable
    private Player determineVictim(final Entity victimEntity) {
        if (victimEntity instanceof final Tameable tameable) {
            final AnimalTamer owner = tameable.getOwner();
            if (!(owner instanceof Player)) {
                return null;
            }
            return (Player)owner;
        }
        else {
            if (victimEntity instanceof final Player player) {
                return player;
            }
            return null;
        }
    }
    
    @Nullable
    private LivingEntity determineAttacker(final Entity attackerEntity, final Player victim) {
        if (attackerEntity instanceof Creature && this.plugin.getSettings().mobTagging()) {
            return (LivingEntity)attackerEntity;
        }
        if (!(attackerEntity instanceof Projectile)) {
            if (attackerEntity instanceof final Tameable tameable) {
                final AnimalTamer owner = tameable.getOwner();
                if (owner instanceof Player) {
                    return (LivingEntity)owner;
                }
            }
            else if (attackerEntity instanceof Player) {
                return (LivingEntity)attackerEntity;
            }
            return null;
        }
        final Projectile p = (Projectile)attackerEntity;
        if (!(p.getShooter() instanceof Entity)) {
            return null;
        }
        final Entity source = (Entity)p.getShooter();
        if (p.getType() == EntityType.ENDER_PEARL && Objects.equals(victim, source)) {
            return null;
        }
        return this.determineAttacker(source, victim);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void tagPlayer(final PotionSplashEvent event) {
        final ProjectileSource source = event.getEntity().getShooter();
        if (!(source instanceof Player)) {
            return;
        }
        final Player attacker = (Player)source;
        boolean isHarmful = false;
        for (final PotionEffect effect : event.getPotion().getEffects()) {
            if (TagListener.harmfulEffects.contains(effect.getType())) {
                isHarmful = true;
                break;
            }
        }
        if (!isHarmful) {
            return;
        }
        for (final LivingEntity entity : event.getAffectedEntities()) {
            if (entity instanceof final Player victim) {
                if (victim == attacker) {
                    continue;
                }
                if (this.plugin.getNpcPlayerHelper().isNpc(victim)) {
                    continue;
                }
                this.plugin.getTagManager().tag(victim, attacker);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void tagPlayer(final ProjectileLaunchEvent event) {
        if (!this.plugin.getSettings().resetTagOnPearl()) {
            return;
        }
        final Projectile entity = event.getEntity();
        if (entity.getType() != EntityType.ENDER_PEARL) {
            return;
        }
        final ProjectileSource shooter = entity.getShooter();
        if (!(shooter instanceof Player)) {
            return;
        }
        final Player player = (Player)shooter;
        if (player.hasPermission("ctplus.bypass.tag")) {
            return;
        }
        final Tag tag = this.plugin.getTagManager().getTag(player.getUniqueId());
        if (tag == null) {
            return;
        }
        TagManager.Flag flag;
        if (player.getUniqueId().equals(tag.getAttackerId())) {
            flag = TagManager.Flag.TAG_ATTACKER;
        }
        else {
            if (!player.getUniqueId().equals(tag.getVictimId())) {
                return;
            }
            flag = TagManager.Flag.TAG_VICTIM;
        }
        Player victim = null;
        if (tag.getVictimId() != null) {
            victim = Bukkit.getPlayer(tag.getVictimId());
        }
        Player attacker = null;
        if (tag.getAttackerId() != null) {
            attacker = Bukkit.getPlayer(tag.getAttackerId());
        }
        this.plugin.getTagManager().tag(victim, attacker, EnumSet.of(flag));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void untagPlayer(final PlayerDeathEvent event) {
        final Player player = event.getEntity();
        if (!this.plugin.getNpcPlayerHelper().isNpc(player)) {
            this.plugin.getTagManager().untag(player.getUniqueId());
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void untagPlayer(final PlayerKickEvent event) {
        if (!this.plugin.getSettings().untagOnKick()) {
            return;
        }
        final List<String> messages = this.plugin.getSettings().getUntagOnKickBlacklist();
        final String reason = event.getReason();
        for (final String message : messages) {
            if (reason.contains(message)) {
                final Player player = event.getPlayer();
                this.plugin.getTagManager().untag(player.getUniqueId());
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void sendTagMessage(final PlayerCombatTagEvent event) {
        final Player attacker = event.getAttacker();
        final Player victim = event.getVictim();
        if (victim != null && !this.plugin.getTagManager().isTagged(victim.getUniqueId()) && !this.plugin.getSettings().onlyTagAttacker()) {
            if (attacker != null) {
                final String message = this.plugin.getSettings().getTagMessage();
                if (!message.isEmpty()) {
                    victim.sendMessage(message.replace("{opponent}", attacker.getName()));
                }
            }
            else {
                final String message = this.plugin.getSettings().getTagUnknownMessage();
                if (!message.isEmpty()) {
                    victim.sendMessage(message);
                }
            }
        }
        if (attacker != null && !this.plugin.getTagManager().isTagged(attacker.getUniqueId())) {
            if (victim != null) {
                final String message = this.plugin.getSettings().getTagMessage();
                if (!message.isEmpty()) {
                    attacker.sendMessage(message.replace("{opponent}", victim.getName()));
                }
            }
            else {
                final String message = this.plugin.getSettings().getTagUnknownMessage();
                if (!message.isEmpty()) {
                    attacker.sendMessage(message);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void updateTag(final PlayerCombatTagEvent event) {
        final Player victim = event.getVictim();
        if (victim != null) {
            TagUpdateTask.run(this.plugin, victim);
        }
        final Player attacker = event.getAttacker();
        if (attacker != null) {
            TagUpdateTask.run(this.plugin, attacker);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void cancelLogout(final PlayerCombatTagEvent event) {
        final Player player = event.getPlayer();
        if (!SafeLogoutTask.cancel(player)) {
            return;
        }
        if (!this.plugin.getSettings().getLogoutCancelledMessage().isEmpty()) {
            player.sendMessage(this.plugin.getSettings().getLogoutCancelledMessage());
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void disableInWorld(final PlayerCombatTagEvent event) {
        final String world = event.getPlayer().getWorld().getName();
        if (this.plugin.getSettings().getDisabledWorlds().contains(world)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void disableInSafeRegion(final PlayerCombatTagEvent event) {
        if (!this.plugin.getHookManager().isPvpEnabledAt(event.getPlayer().getLocation())) {
            event.setCancelled(true);
        }
    }
    
    static {
        harmfulEffects = (Set)ImmutableSet.of((Object)PotionEffectType.BLINDNESS, (Object)PotionEffectType.CONFUSION, (Object)PotionEffectType.HARM, (Object)PotionEffectType.HUNGER, (Object)PotionEffectType.POISON, (Object)PotionEffectType.SLOW, (Object[])new PotionEffectType[] { PotionEffectType.SLOW_DIGGING, PotionEffectType.WEAKNESS, PotionEffectType.WITHER });
    }
}
