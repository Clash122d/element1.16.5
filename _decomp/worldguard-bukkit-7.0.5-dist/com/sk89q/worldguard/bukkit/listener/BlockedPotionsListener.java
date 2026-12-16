// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.Material;
import com.sk89q.worldguard.bukkit.event.inventory.UseItemEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import java.util.Iterator;
import com.sk89q.worldguard.config.ConfigurationManager;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.potion.PotionEffect;
import org.bukkit.entity.Arrow;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.SpectralArrow;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.util.Entities;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import com.sk89q.worldguard.bukkit.event.entity.DamageEntityEvent;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;

public class BlockedPotionsListener extends AbstractListener
{
    public BlockedPotionsListener(final WorldGuardPlugin plugin) {
        super(plugin);
    }
    
    @EventHandler
    public void onProjectile(final DamageEntityEvent event) {
        if (event.getOriginalEvent() instanceof EntityDamageByEntityEvent) {
            final EntityDamageByEntityEvent originalEvent = (EntityDamageByEntityEvent)event.getOriginalEvent();
            if (Entities.isPotionArrow(originalEvent.getDamager())) {
                final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
                final BukkitWorldConfiguration wcfg = (BukkitWorldConfiguration)cfg.get(BukkitAdapter.adapt(event.getWorld()));
                PotionEffectType blockedEffect = null;
                if (originalEvent.getDamager() instanceof SpectralArrow) {
                    if (wcfg.blockPotions.contains(PotionEffectType.GLOWING)) {
                        blockedEffect = PotionEffectType.GLOWING;
                    }
                }
                else if (originalEvent.getDamager() instanceof Arrow) {
                    final Arrow tippedArrow = (Arrow)originalEvent.getDamager();
                    final PotionEffectType baseEffect = tippedArrow.getBasePotionData().getType().getEffectType();
                    if (wcfg.blockPotions.contains(baseEffect)) {
                        blockedEffect = baseEffect;
                    }
                    else {
                        for (final PotionEffect potionEffect : tippedArrow.getCustomEffects()) {
                            if (wcfg.blockPotions.contains(potionEffect.getType())) {
                                blockedEffect = potionEffect.getType();
                                break;
                            }
                        }
                    }
                }
                if (blockedEffect != null) {
                    final Player player = event.getCause().getFirstPlayer();
                    if (player != null) {
                        if (this.getPlugin().hasPermission((CommandSender)player, "worldguard.override.potions")) {
                            return;
                        }
                        player.sendMessage(ChatColor.RED + "\u0418\u0437\u0432\u0438\u043d\u0438\u0442\u0435, \u0441\u0442\u0440\u0435\u043b\u044b \u0441 " + blockedEffect.getName() + " are presently disabled.");
                    }
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler
    public void onItemInteract(final UseItemEvent event) {
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final BukkitWorldConfiguration wcfg = (BukkitWorldConfiguration)cfg.get(BukkitAdapter.adapt(event.getWorld()));
        final ItemStack item = event.getItemStack();
        if (item.getType() != Material.POTION && item.getType() != Material.SPLASH_POTION && item.getType() != Material.LINGERING_POTION) {
            return;
        }
        if (!wcfg.blockPotions.isEmpty()) {
            PotionEffectType blockedEffect = null;
            if (!(item.getItemMeta() instanceof PotionMeta)) {
                return;
            }
            final PotionMeta meta = (PotionMeta)item.getItemMeta();
            final PotionEffectType baseEffect = meta.getBasePotionData().getType().getEffectType();
            if (wcfg.blockPotions.contains(baseEffect)) {
                blockedEffect = baseEffect;
            }
            if (blockedEffect == null && meta.hasCustomEffects()) {
                for (final PotionEffect effect : meta.getCustomEffects()) {
                    if (wcfg.blockPotions.contains(effect.getType())) {
                        blockedEffect = effect.getType();
                        break;
                    }
                }
            }
            if (blockedEffect != null) {
                final Player player = event.getCause().getFirstPlayer();
                if (player != null) {
                    if (this.getPlugin().hasPermission((CommandSender)player, "worldguard.override.potions")) {
                        if (wcfg.blockPotionsAlways && (item.getType() == Material.SPLASH_POTION || item.getType() == Material.LINGERING_POTION)) {
                            player.sendMessage(ChatColor.RED + "\u0418\u0437\u0432\u0438\u043d\u0438\u0442\u0435, \u0437\u0435\u043b\u044c\u044f \u0441 " + blockedEffect.getName() + " can't be thrown, even if you have a permission to bypass it, due to limitations (and because overly-reliable potion blocking is on).");
                            event.setCancelled(true);
                        }
                    }
                    else {
                        player.sendMessage(ChatColor.RED + "\u0418\u0437\u0432\u0438\u043d\u0438\u0442\u0435, \u0437\u0435\u043b\u044c\u044f \u0441 " + blockedEffect.getName() + " are presently disabled.");
                        event.setCancelled(true);
                    }
                }
                else {
                    event.setCancelled(true);
                }
            }
        }
    }
}
