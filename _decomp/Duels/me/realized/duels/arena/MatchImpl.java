// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.arena;

import me.realized.duels.api.arena.Arena;
import me.realized.duels.api.kit.Kit;
import lombok.Generated;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import java.util.Collections;
import java.util.stream.Stream;
import java.util.HashSet;
import java.util.Collection;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.HashMap;
import java.util.Set;
import org.bukkit.entity.Player;
import me.realized.duels.queue.Queue;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import me.realized.duels.setting.MatchOption;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.api.match.Match;

public class MatchImpl implements Match
{
    private final ArenaImpl arena;
    private final long start;
    private final KitImpl kit;
    private final MatchOption matchOption;
    private final Map<UUID, List<ItemStack>> items;
    private final int bet;
    private final Queue source;
    private final Map<Player, Boolean> players;
    private boolean finished;
    private final Map<UUID, Set<String>> usedAbilities;
    
    MatchImpl(final ArenaImpl arena, final KitImpl kit, final MatchOption matchOption, final Map<UUID, List<ItemStack>> items, final int bet, final Queue source) {
        this.players = new HashMap<Player, Boolean>();
        this.usedAbilities = new HashMap<UUID, Set<String>>();
        this.arena = arena;
        this.start = System.currentTimeMillis();
        this.kit = kit;
        this.matchOption = matchOption;
        this.items = items;
        this.bet = bet;
        this.source = source;
    }
    
    Map<Player, Boolean> getPlayerMap() {
        return this.players;
    }
    
    Set<Player> getAlivePlayers() {
        return this.players.entrySet().stream().filter(entry -> !entry.getValue()).map((Function<? super Object, ?>)Map.Entry::getKey).collect((Collector<? super Object, ?, Set<Player>>)Collectors.toSet());
    }
    
    public boolean isSameAddress() {
        final List<Player> pls = new ArrayList<Player>(this.players.keySet());
        if (pls.size() == 2) {
            final Player first = pls.get(0);
            final Player second = pls.get(1);
            return first.getAddress().getAddress().getHostAddress().equals(second.getAddress().getAddress().getHostAddress());
        }
        return false;
    }
    
    public Set<String> getPlayerUsedAbilities(final UUID uuid) {
        return this.usedAbilities.computeIfAbsent(uuid, uuid1 -> new HashSet());
    }
    
    public Set<Player> getAllPlayers() {
        return this.players.keySet();
    }
    
    public boolean isDead(final Player player) {
        return this.players.getOrDefault(player, true);
    }
    
    public boolean isFromQueue() {
        return this.source != null;
    }
    
    public boolean isOwnInventory() {
        return this.kit == null;
    }
    
    public List<ItemStack> getItems() {
        return (List<ItemStack>)((this.items != null) ? this.items.values().stream().flatMap((Function<? super List<ItemStack>, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()) : Collections.emptyList());
    }
    
    void setFinished() {
        this.finished = true;
    }
    
    public long getDurationInMillis() {
        return System.currentTimeMillis() - this.start;
    }
    
    @NotNull
    @Override
    public List<ItemStack> getItems(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        if (this.items == null) {
            return Collections.emptyList();
        }
        final List<ItemStack> items = this.items.get(player.getUniqueId());
        return (items != null) ? items : Collections.emptyList();
    }
    
    @NotNull
    @Override
    public Set<Player> getPlayers() {
        return Collections.unmodifiableSet((Set<? extends Player>)this.getAlivePlayers());
    }
    
    @NotNull
    @Override
    public Set<Player> getStartingPlayers() {
        return Collections.unmodifiableSet((Set<? extends Player>)this.getAllPlayers());
    }
    
    @Generated
    @Override
    public ArenaImpl getArena() {
        return this.arena;
    }
    
    @Generated
    @Override
    public long getStart() {
        return this.start;
    }
    
    @Generated
    @Override
    public KitImpl getKit() {
        return this.kit;
    }
    
    @Generated
    public MatchOption getMatchOption() {
        return this.matchOption;
    }
    
    @Generated
    @Override
    public int getBet() {
        return this.bet;
    }
    
    @Generated
    public Queue getSource() {
        return this.source;
    }
    
    @Generated
    @Override
    public boolean isFinished() {
        return this.finished;
    }
}
