// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown.listener;

import ru.cwcode.tkach.elementutilities.cooldown.data.CooldownData;
import org.bukkit.event.block.Action;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import java.util.Optional;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityResurrectEvent;
import ru.cwcode.tkach.elementutilities.cooldown.data.Cooldown;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.cwutils.items.ItemStackUtils;
import org.bukkit.event.EventPriority;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventHandler;
import net.minelink.ctplus.event.PlayerCombatTagEndEvent;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.elementutilities.config.Messages;
import ru.cwcode.tkach.elementutilities.cooldown.service.CooldownService;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class ItemCooldownListener implements Listener
{
    CooldownService cooldownService;
    Messages messages;
    JavaPlugin plugin;
    
    @EventHandler
    void onBattleEnd(final PlayerCombatTagEndEvent event) {
        this.cooldownService.clearCooldowns(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void onPostItemInteract(final PlayerInteractEvent event) {
        if (event.useItemInHand() == Event.Result.DENY) {
            return;
        }
        Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, () -> this.cooldownService.setCooldown(event.getPlayer(), event.getItem(), getAction(event)), 1L);
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    void onPreItemInteract(final PlayerInteractEvent event) {
        if (event.useItemInHand() == Event.Result.DENY) {
            return;
        }
        this.cooldownService.getItemCooldown(event.getPlayer(), event.getItem(), getAction(event)).ifPresent(cooldownData -> {
            this.messages.interactCooldown.send((Audience)event.getPlayer(), cooldownData.getPlaceholders().add("item", ItemStackUtils.getDisplayNameWithoutBrackets(event.getItem())));
            event.setCancelled(true);
        });
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    void onPreItemConsume(final PlayerItemConsumeEvent event) {
        this.cooldownService.getItemCooldown(event.getPlayer(), event.getItem(), Cooldown.Action.CONSUME).ifPresent(cooldownData -> {
            this.messages.consumeCooldown.send((Audience)event.getPlayer(), cooldownData.getPlaceholders().add("item", ItemStackUtils.getDisplayNameWithoutBrackets(event.getItem())));
            event.setCancelled(true);
        });
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void onPostItemConsume(final PlayerItemConsumeEvent event) {
        this.cooldownService.setCooldown(event.getPlayer(), event.getItem(), Cooldown.Action.CONSUME);
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    void onPreTotemOfUndyingActivate(final EntityResurrectEvent event) {
        final LivingEntity entity = event.getEntity();
        if (entity instanceof final Player player) {
            getTotemItem(player).ifPresent(itemStack -> this.cooldownService.getItemCooldown(player, itemStack, Cooldown.Action.CONSUME).ifPresent(cooldownData -> {
                event.setCancelled(true);
                this.messages.totemCooldown.send((Audience)player, cooldownData.getPlaceholders().add("item", ItemStackUtils.getDisplayNameWithoutBrackets(itemStack)));
            }));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onPostTotemOfUndyingActivate(final EntityResurrectEvent event) {
        final LivingEntity entity = event.getEntity();
        if (entity instanceof final Player player) {
            getTotemItem(player).ifPresent(itemStack -> this.cooldownService.setCooldown(player, itemStack, Cooldown.Action.CONSUME));
        }
    }
    
    private static Optional<ItemStack> getTotemItem(final Player player) {
        final ItemStack itemInOffHand = player.getInventory().getItemInOffHand();
        if (itemInOffHand != null && itemInOffHand.getType() == Material.TOTEM_OF_UNDYING) {
            return Optional.of(itemInOffHand);
        }
        final ItemStack itemInMainHand = player.getInventory().getItemInMainHand();
        if (itemInMainHand != null && itemInMainHand.getType() == Material.TOTEM_OF_UNDYING) {
            return Optional.of(itemInMainHand);
        }
        return Optional.empty();
    }
    
    private static Cooldown.Action getAction(final PlayerInteractEvent event) {
        return isLeftInteract(event) ? Cooldown.Action.INTERACT_LEFT : Cooldown.Action.INTERACT_RIGHT;
    }
    
    private static boolean isLeftInteract(final PlayerInteractEvent event) {
        return event.getAction() == Action.LEFT_CLICK_AIR || event.getAction() == Action.LEFT_CLICK_BLOCK;
    }
}
