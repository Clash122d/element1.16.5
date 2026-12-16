// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown.service;

import org.bukkit.Bukkit;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import ru.cwcode.tkach.elementutilities.cooldown.data.CooldownData;
import java.util.Optional;
import ru.cwcode.tkach.elementutilities.cooldown.data.Cooldown;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import java.util.WeakHashMap;
import net.minelink.ctplus.CombatTagPlus;
import ru.cwcode.tkach.elementutilities.cooldown.config.CooldownRepository;
import ru.cwcode.tkach.elementutilities.cooldown.PlayerCooldownData;
import java.util.UUID;
import java.util.Map;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class CooldownService
{
    Map<UUID, PlayerCooldownData> cooldowns;
    CooldownRepository cooldownRepository;
    CombatTagPlus combatTagPlus;
    
    public CooldownService() {
        this.cooldowns = new WeakHashMap<UUID, PlayerCooldownData>();
    }
    
    public Optional<CooldownData> getOrSetItemCooldown(final Player player, final ItemStack item, final Cooldown.Action action) {
        if (item == null) {
            return Optional.empty();
        }
        final Optional<CooldownData> itemCooldown = this.getItemCooldown(player, item, action);
        if (itemCooldown.isPresent()) {
            return itemCooldown;
        }
        this.setCooldown(player, item, action);
        return Optional.empty();
    }
    
    public Optional<CooldownData> getItemCooldown(final Player player, final ItemStack item, final Cooldown.Action action) {
        if (item == null) {
            return Optional.empty();
        }
        final boolean isInBattle = this.combatTagPlus.getTagManager().isTagged(player.getUniqueId());
        if (!isInBattle) {
            return Optional.empty();
        }
        for (final Cooldown cooldown : this.cooldownRepository.copy()) {
            if (!cooldown.getRestrictedActions().contains(action)) {
                continue;
            }
            if (!cooldown.isSimilar(item)) {
                continue;
            }
            final CooldownData data = this.getPlayerCooldownData(player).getCooldown(cooldown).filter(x -> !x.cooldownDuration().isExpired()).orElse(null);
            if (data != null) {
                return Optional.of(data);
            }
        }
        return Optional.empty();
    }
    
    public List<Cooldown> setCooldown(final Player player, final ItemStack item, final Cooldown.Action action) {
        if (item == null) {
            return List.of();
        }
        final boolean isInBattle = this.combatTagPlus.getTagManager().isTagged(player.getUniqueId());
        if (!isInBattle) {
            return List.of();
        }
        final List<Cooldown> applied = new ArrayList<Cooldown>(1);
        for (final Cooldown cooldown : this.cooldownRepository.copy()) {
            if (!cooldown.getRestrictedActions().contains(action)) {
                continue;
            }
            if (!cooldown.isSimilar(item)) {
                continue;
            }
            this.getPlayerCooldownData(player).addCooldown(cooldown);
            if (cooldown.isAddingCooldownToMaterial()) {
                player.setCooldown(item.getType(), (int)(cooldown.getCooldown() / 50L));
            }
            applied.add(cooldown);
        }
        return applied;
    }
    
    public PlayerCooldownData getPlayerCooldownData(final Player player) {
        return this.getPlayerCooldownData(player.getUniqueId());
    }
    
    public PlayerCooldownData getPlayerCooldownData(final UUID player) {
        return this.cooldowns.computeIfAbsent(player, uuid -> new PlayerCooldownData());
    }
    
    public void clearCooldowns(final UUID player) {
        final PlayerCooldownData playerCooldownData = this.getPlayerCooldownData(player);
        final Player onlinePlayer = Bukkit.getPlayer(player);
        if (onlinePlayer != null) {
            playerCooldownData.getCooldowns().forEach(cooldownData -> this.cooldownRepository.get((Object)cooldownData.cooldownKey()).filter(x -> x.isAddingCooldownToMaterial() && x.getMaterial() != null).ifPresent(cooldown -> onlinePlayer.setCooldown(cooldown.getMaterial(), 0)));
        }
        playerCooldownData.clearCooldown();
    }
}
