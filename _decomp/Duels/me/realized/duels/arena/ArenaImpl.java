// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.arena;

import me.realized.duels.spectate.SpectatorImpl;
import lombok.Generated;
import me.realized.duels.setting.Settings;
import java.util.stream.Stream;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.Collections;
import org.bukkit.plugin.Plugin;
import me.realized.duels.hook.hooks.custom.ProjectKorraHook;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.OfflinePlayer;
import java.util.Collection;
import java.util.ArrayList;
import me.realized.duels.util.function.Pair;
import me.realized.duels.api.match.Match;
import me.realized.duels.api.event.match.MatchEndEvent;
import me.realized.duels.queue.Queue;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.util.UUID;
import me.realized.duels.setting.MatchOption;
import me.realized.duels.api.event.arena.ArenaStateChangeEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import me.realized.duels.api.event.arena.ArenaSetPositionEvent;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import java.util.HashMap;
import java.util.HashSet;
import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.util.compat.Items;
import me.realized.duels.DuelsPlugin;
import org.bukkit.Location;
import java.util.Map;
import me.realized.duels.kit.KitImpl;
import java.util.Set;
import me.realized.duels.api.arena.Arena;
import me.realized.duels.gui.BaseButton;

public class ArenaImpl extends BaseButton implements Arena
{
    private final String name;
    private final Set<KitImpl> kits;
    private final Map<Integer, Location> positions;
    private MatchImpl match;
    private Countdown countdown;
    private boolean removed;
    
    public ArenaImpl(final DuelsPlugin plugin, final String name) {
        super(plugin, ItemBuilder.of(Items.EMPTY_MAP).name(plugin.getLang().getMessage("GUI.arena-selector.buttons.arena.name", "name", name)).lore(plugin.getLang().getMessage("GUI.arena-selector.buttons.arena.lore-unavailable").split("\n")).build());
        this.kits = new HashSet<KitImpl>();
        this.positions = new HashMap<Integer, Location>();
        this.name = name;
    }
    
    public void refreshGui(final boolean available) {
        this.setLore(this.lang.getMessage("GUI.arena-selector.buttons.arena.lore-" + (available ? "available" : "unavailable")).split("\n"));
        this.arenaManager.getGui().calculatePages();
    }
    
    @Nullable
    @Override
    public Location getPosition(final int pos) {
        return this.positions.get(pos);
    }
    
    @Override
    public boolean setPosition(@Nullable final Player source, final int pos, @NotNull final Location location) {
        Objects.requireNonNull(location, "location");
        if (pos <= 0 || pos > 2) {
            return false;
        }
        final ArenaSetPositionEvent event = new ArenaSetPositionEvent((CommandSender)source, this, pos, location);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return false;
        }
        this.positions.put(pos, location);
        this.arenaManager.saveArenas();
        this.refreshGui(this.isAvailable());
        return true;
    }
    
    @Override
    public boolean setPosition(final int pos, @NotNull final Location location) {
        return this.setPosition(null, pos, location);
    }
    
    @Override
    public boolean setDisabled(@Nullable final CommandSender source, final boolean disabled) {
        final ArenaStateChangeEvent event = new ArenaStateChangeEvent(source, this, disabled);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return false;
        }
        this.arenaManager.saveArenas();
        this.refreshGui(this.isAvailable());
        return true;
    }
    
    @Override
    public boolean setDisabled(final boolean disabled) {
        return this.setDisabled(null, disabled);
    }
    
    @Override
    public boolean isDisabled() {
        return false;
    }
    
    public boolean isBoundless() {
        return this.kits.isEmpty();
    }
    
    public boolean isBound(@Nullable final KitImpl kit) {
        return kit != null && this.kits.contains(kit);
    }
    
    public void bind(final KitImpl kit) {
        if (this.isBound(kit)) {
            this.kits.remove(kit);
        }
        else {
            this.kits.add(kit);
        }
        this.arenaManager.saveArenas();
    }
    
    @Override
    public boolean isUsed() {
        return this.match != null;
    }
    
    public boolean isAvailable() {
        return !this.isDisabled() && !this.isUsed() && this.getPosition(1) != null && this.getPosition(2) != null;
    }
    
    public MatchImpl startMatch(final KitImpl kit, final MatchOption matchOption, final Map<UUID, List<ItemStack>> items, final int bet, final Queue source) {
        this.match = new MatchImpl(this, kit, matchOption, items, bet, source);
        this.refreshGui(false);
        return this.match;
    }
    
    public void endMatch(final Player winner, final Player loser, final MatchEndEvent.Reason reason) {
        this.spectateManager.stopSpectating(this);
        final MatchEndEvent event = new MatchEndEvent(this.match, winner, loser, reason);
        Bukkit.getPluginManager().callEvent((Event)event);
        final Queue source = this.match.getSource();
        this.match.setFinished();
        this.match = null;
        if (source != null) {
            source.update();
            this.queueManager.getGui().calculatePages();
        }
        this.refreshGui(true);
    }
    
    public void startCountdown(final String kit, final Map<UUID, Pair<String, Integer>> info) {
        final List<String> messages = this.config.getCdMessages();
        if (messages.isEmpty()) {
            return;
        }
        final List<UUID> starting = new ArrayList<Object>(this.match.getStartingPlayers()).stream().map((Function<? super Object, ?>)OfflinePlayer::getUniqueId).collect((Collector<? super Object, ?, List<UUID>>)Collectors.toList());
        ProjectKorraHook.getON_COUNTDOWN().addAll(starting);
        (this.countdown = new Countdown((DuelsPlugin)this.plugin, this, kit, this.match.getMatchOption(), info, messages, this.config.getTitles(), starting)).runTaskTimer((Plugin)this.plugin, 0L, 20L);
    }
    
    boolean isCounting() {
        return this.countdown != null;
    }
    
    @Override
    public boolean has(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        return this.isUsed() && !this.match.getPlayerMap().getOrDefault(player, true);
    }
    
    public void add(final Player player) {
        if (this.isUsed()) {
            this.match.getPlayerMap().put(player, false);
        }
    }
    
    public void remove(final Player player) {
        if (this.isUsed() && this.match.getPlayerMap().containsKey(player)) {
            this.match.getPlayerMap().put(player, true);
        }
    }
    
    public boolean isEndGame() {
        return this.size() <= 1;
    }
    
    public int size() {
        return this.isUsed() ? this.match.getAlivePlayers().size() : 0;
    }
    
    public Player first() {
        return this.isUsed() ? this.match.getAlivePlayers().iterator().next() : null;
    }
    
    public Player getOpponent(final Player player) {
        return this.isUsed() ? this.match.getAllPlayers().stream().filter(other -> !player.equals(other)).findFirst().orElse(null) : null;
    }
    
    public Set<Player> getPlayers() {
        return this.isUsed() ? this.match.getAllPlayers() : Collections.emptySet();
    }
    
    public void broadcast(final String message) {
        final List<Player> receivers = Lists.newArrayList((Iterable)this.getPlayers());
        final Stream<Object> map = this.spectateManager.getSpectatorsImpl(this).stream().map(spectator -> Bukkit.getPlayer(spectator.getUuid()));
        final List<Player> obj = receivers;
        Objects.requireNonNull(obj);
        map.forEach(obj::add);
        receivers.forEach(player -> player.sendMessage(message));
    }
    
    @Override
    public void onClick(final Player player) {
        if (!this.isAvailable()) {
            return;
        }
        final Settings settings = this.settingManager.getSafely(player);
        final String kitName = (settings.getKit() != null) ? settings.getKit().getName() : this.lang.getMessage("GENERAL.none");
        if (!this.arenaManager.isSelectable(settings.getKit(), this)) {
            this.lang.sendMessage((CommandSender)player, "ERROR.setting.arena-not-applicable", "kit", kitName, "arena", this.name);
            return;
        }
        settings.setArena(this);
        settings.openGui(player);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final ArenaImpl arena = (ArenaImpl)other;
        return Objects.equals(this.name, arena.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
    
    @Generated
    public Set<KitImpl> getKits() {
        return this.kits;
    }
    
    @Generated
    public Map<Integer, Location> getPositions() {
        return this.positions;
    }
    
    @Generated
    @Override
    public MatchImpl getMatch() {
        return this.match;
    }
    
    @Generated
    Countdown getCountdown() {
        return this.countdown;
    }
    
    @Generated
    void setCountdown(final Countdown countdown) {
        this.countdown = countdown;
    }
    
    @Generated
    @Override
    public boolean isRemoved() {
        return this.removed;
    }
    
    @Generated
    void setRemoved(final boolean removed) {
        this.removed = removed;
    }
}
