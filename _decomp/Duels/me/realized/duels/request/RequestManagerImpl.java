// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.request;

import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import net.md_5.bungee.api.chat.ClickEvent;
import me.realized.duels.util.TextBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import me.realized.duels.repository.entites.DuelEntity;
import org.bukkit.event.Event;
import me.realized.duels.api.request.Request;
import me.realized.duels.api.event.request.RequestSendEvent;
import me.realized.duels.setting.Settings;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.HashSet;
import java.util.HashMap;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.repository.DuelsRepository;
import java.util.Set;
import java.util.UUID;
import java.util.Map;
import me.realized.duels.config.modern.duels.DuelsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import org.bukkit.event.Listener;
import me.realized.duels.util.Loadable;
import me.realized.duels.api.request.RequestManager;

public class RequestManagerImpl implements RequestManager, Loadable, Listener
{
    private final Config config;
    private final Lang lang;
    private final ConfigurationProvider<DuelsConfiguration> configurationProvider;
    private final Map<UUID, Map<UUID, RequestImpl>> requests;
    private final Map<UUID, Long> autoRequestsCooldowns;
    private final Set<UUID> autoRequests;
    private final DuelsRepository duelsRepository;
    
    public RequestManagerImpl(final DuelsPlugin plugin) {
        this.requests = new HashMap<UUID, Map<UUID, RequestImpl>>();
        this.autoRequestsCooldowns = new HashMap<UUID, Long>();
        this.autoRequests = new HashSet<UUID>();
        this.config = plugin.getConfiguration();
        this.lang = plugin.getLang();
        this.configurationProvider = plugin.getDuelsConfigurationProvider();
        this.duelsRepository = plugin.getDuelsRepository();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @Override
    public void handleLoad() {
    }
    
    @Override
    public void handleUnload() {
        this.requests.clear();
        this.autoRequests.clear();
        this.autoRequestsCooldowns.clear();
    }
    
    @Override
    public Set<UUID> getAutoRequests() {
        return new HashSet<UUID>(this.autoRequests);
    }
    
    @Override
    public boolean isOnAutoRequest(final UUID uuid) {
        return this.autoRequests.contains(uuid);
    }
    
    @Override
    public void addAutoRequest(final UUID uuid) {
        this.autoRequests.add(uuid);
    }
    
    @Override
    public void removeAutoRequest(final UUID uuid) {
        this.autoRequests.remove(uuid);
    }
    
    @Override
    public void resetAutoRequests() {
        this.autoRequests.clear();
    }
    
    @Override
    public void autoRemoveAutoRequest(final Player player) {
        if (!this.isOnAutoRequest(player.getUniqueId())) {
            return;
        }
        this.removeAutoRequest(player.getUniqueId());
        this.lang.sendMessage((CommandSender)player, "DUEL.auto.auto-cancel", new Object[0]);
    }
    
    public Long getAutoRequestCooldown(final UUID uuid) {
        return this.autoRequestsCooldowns.get(uuid);
    }
    
    public void addAutoRequestsCooldown(final UUID uuid) {
        this.autoRequestsCooldowns.put(uuid, System.currentTimeMillis());
    }
    
    private Map<UUID, RequestImpl> get(final Player player, final boolean create) {
        Map<UUID, RequestImpl> cached = this.requests.get(player.getUniqueId());
        if (cached == null && create) {
            this.requests.put(player.getUniqueId(), cached = new HashMap<UUID, RequestImpl>());
            return cached;
        }
        return cached;
    }
    
    public void send(final Player sender, final Player target, final Settings settings) {
        final RequestImpl request = new RequestImpl(sender, target, settings);
        final RequestSendEvent event = new RequestSendEvent(sender, target, request);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        this.get(sender, true).put(target.getUniqueId(), request);
        final String kit = (settings.getKit() != null) ? settings.getKit().getName() : this.lang.getMessage("GENERAL.not-selected");
        final String ownInventory = settings.isOwnInventory() ? this.lang.getMessage("GENERAL.enabled") : this.lang.getMessage("GENERAL.disabled");
        final String arena = (settings.getArena() != null) ? settings.getArena().getName() : this.lang.getMessage("GENERAL.random");
        final int betAmount = settings.getBet();
        final String itemBetting = settings.isItemBetting() ? this.lang.getMessage("GENERAL.enabled") : this.lang.getMessage("GENERAL.disabled");
        int targetRating = 0;
        final DuelEntity targetEntity = this.duelsRepository.getCachedDuelEntityByUUID(target.getUniqueId()).getData();
        if (targetEntity != null) {
            targetRating = targetEntity.getRating();
        }
        this.lang.sendMessage((CommandSender)sender, "COMMAND.duel.request.send.sender", "name", target.getName(), "kit", kit, "parameter", settings.getMatchOption().getDisplayName(this.configurationProvider), "own_inventory", ownInventory, "arena", arena, "bet_amount", betAmount, "item_betting", itemBetting, "rating", targetRating);
        int senderRating = 0;
        final DuelEntity senderEntity = this.duelsRepository.getCachedDuelEntityByUUID(sender.getUniqueId()).getData();
        if (senderEntity != null) {
            senderRating = senderEntity.getRating();
        }
        this.lang.sendMessage((CommandSender)target, "COMMAND.duel.request.send.receiver", "name", sender.getName(), "kit", kit, "parameter", settings.getMatchOption().getDisplayName(this.configurationProvider), "own_inventory", ownInventory, "arena", arena, "bet_amount", betAmount, "item_betting", itemBetting, "rating", senderRating);
        final String path = "COMMAND.duel.request.send.clickable-text.";
        TextBuilder.of(this.lang.getMessage("COMMAND.duel.request.send.clickable-text.info.text"), null, null, HoverEvent.Action.SHOW_TEXT, this.lang.getMessage("COMMAND.duel.request.send.clickable-text.info.hover-text")).add(this.lang.getMessage("COMMAND.duel.request.send.clickable-text.accept.text"), ClickEvent.Action.RUN_COMMAND, "/duel accept " + sender.getName(), HoverEvent.Action.SHOW_TEXT, this.lang.getMessage("COMMAND.duel.request.send.clickable-text.accept.hover-text")).add(this.lang.getMessage("COMMAND.duel.request.send.clickable-text.deny.text"), ClickEvent.Action.RUN_COMMAND, "/duel deny " + sender.getName(), HoverEvent.Action.SHOW_TEXT, this.lang.getMessage("COMMAND.duel.request.send.clickable-text.deny.hover-text")).send(target);
        TextBuilder.of(this.lang.getMessage("COMMAND.duel.request.send.clickable-text.extra.text"), null, null, HoverEvent.Action.SHOW_TEXT, this.lang.getMessage("COMMAND.duel.request.send.clickable-text.extra.hover-text")).send(target);
    }
    
    @Override
    public RequestImpl get(final Player sender, final Player target) {
        final Map<UUID, RequestImpl> cached = this.get(sender, false);
        if (cached == null) {
            return null;
        }
        final RequestImpl request = cached.get(target.getUniqueId());
        if (request == null) {
            return null;
        }
        if (System.currentTimeMillis() - request.getCreation() >= this.config.getExpiration() * 1000L) {
            cached.remove(target.getUniqueId());
            return null;
        }
        return request;
    }
    
    @Override
    public boolean has(final Player sender, final Player target) {
        return this.get(sender, target) != null;
    }
    
    @Override
    public RequestImpl remove(final Player sender, final Player target) {
        final Map<UUID, RequestImpl> cached = this.get(sender, false);
        if (cached == null) {
            return null;
        }
        final RequestImpl request = cached.remove(target.getUniqueId());
        if (request == null) {
            return null;
        }
        if (System.currentTimeMillis() - request.getCreation() >= this.config.getExpiration() * 1000L) {
            cached.remove(target.getUniqueId());
            return null;
        }
        return request;
    }
    
    @Override
    public void remove(final Player player) {
        this.requests.remove(player.getUniqueId());
    }
    
    @EventHandler
    public void onPlayerQuitEvent(final PlayerQuitEvent event) {
        final UUID uuid = event.getPlayer().getUniqueId();
        this.requests.remove(uuid);
        this.autoRequests.remove(uuid);
    }
}
