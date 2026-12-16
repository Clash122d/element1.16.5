// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.queue;

import lombok.Generated;
import java.util.Objects;
import java.util.Collection;
import java.util.Set;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import java.util.LinkedList;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.DuelsPlugin;
import java.util.List;
import me.realized.duels.api.kit.Kit;
import me.realized.duels.api.queue.DQueue;
import me.realized.duels.gui.BaseButton;

public class Queue extends BaseButton implements DQueue
{
    private final Kit kit;
    private final int bet;
    private final List<QueueEntry> players;
    private boolean removed;
    
    public Queue(final DuelsPlugin plugin, final Kit kit, final int bet) {
        super(plugin, ItemBuilder.of((plugin.getConfiguration().isInheritKitItemType() && kit != null) ? kit.getDisplayed().clone() : ItemBuilder.of(Material.DIAMOND_SWORD).build()).name(plugin.getLang().getMessage("GUI.queues.buttons.queue.name", "kit", (kit != null) ? kit.getName() : plugin.getLang().getMessage("GENERAL.none"), "bet_amount", bet, "in_queue", 0, "in_match", 0)).lore(plugin.getLang().getMessage("GUI.queues.buttons.queue.lore", "kit", (kit != null) ? kit.getName() : plugin.getLang().getMessage("GENERAL.none"), "bet_amount", bet, "in_queue", 0, "in_match", 0).split("\n")).build());
        this.players = new LinkedList<QueueEntry>();
        this.kit = kit;
        this.bet = bet;
    }
    
    @Override
    public boolean isInQueue(@NotNull final Player player) {
        return this.players.stream().anyMatch(entry -> entry.getPlayer().equals(player));
    }
    
    @NotNull
    @Override
    public List<Player> getQueuedPlayers() {
        return Collections.unmodifiableList((List<? extends Player>)this.players.stream().sequential().map((Function<? super Object, ?>)QueueEntry::getPlayer).collect((Collector<? super Object, ?, List<? extends T>>)Collectors.toList()));
    }
    
    void addPlayer(final QueueEntry entry) {
        this.players.add(entry);
        this.update();
        this.queueManager.getGui().calculatePages();
    }
    
    boolean removePlayer(final Player player) {
        if (this.players.removeIf(entry -> entry.getPlayer().equals(player))) {
            this.update();
            this.queueManager.getGui().calculatePages();
            return true;
        }
        return false;
    }
    
    boolean removeAll(final Set<QueueEntry> players) {
        if (this.players.removeAll(players)) {
            this.update();
            return true;
        }
        return false;
    }
    
    public long getPlayersInMatch() {
        return this.arenaManager.getPlayersInMatch(this);
    }
    
    public void update() {
        final int inQueue = this.players.size();
        final long inMatch = this.getPlayersInMatch();
        this.setDisplayName(this.lang.getMessage("GUI.queues.buttons.queue.name", "kit", (this.kit != null) ? this.kit.getName() : this.lang.getMessage("GENERAL.none"), "bet_amount", this.bet, "in_queue", inQueue, "in_match", inMatch));
        this.setLore(this.lang.getMessage("GUI.queues.buttons.queue.lore", "kit", (this.kit != null) ? this.kit.getName() : this.lang.getMessage("GENERAL.none"), "bet_amount", this.bet, "in_queue", inQueue, "in_match", inMatch).split("\n"));
    }
    
    @Override
    public void onClick(final Player player) {
        this.queueManager.addToQueue(player, this);
    }
    
    @Override
    public String toString() {
        return ((this.kit != null) ? this.kit.getName() : "none") + " ($" + this.bet;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final Queue queue = (Queue)other;
        return this.bet == queue.bet && Objects.equals(this.kit, queue.kit);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.kit, this.bet);
    }
    
    @Generated
    @Override
    public Kit getKit() {
        return this.kit;
    }
    
    @Generated
    @Override
    public int getBet() {
        return this.bet;
    }
    
    @Generated
    public List<QueueEntry> getPlayers() {
        return this.players;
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
