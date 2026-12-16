// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scoreboard;

import me.lucko.helper.text3.Component;
import me.lucko.helper.text3.Text;
import me.lucko.helper.text3.serializer.gson.GsonComponentSerializer;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import org.bukkit.scoreboard.DisplaySlot;
import javax.annotation.Nullable;
import me.lucko.helper.utils.Players;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerQuitEvent;
import me.lucko.helper.terminable.TerminableConsumer;
import java.util.function.Consumer;
import me.lucko.helper.Events;
import org.bukkit.event.player.PlayerJoinEvent;
import java.util.Collections;
import java.util.HashMap;
import javax.annotation.Nonnull;
import me.lucko.helper.plugin.HelperPlugin;
import java.util.UUID;
import java.util.Map;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public class PacketScoreboard implements Scoreboard
{
    private final Map<String, PacketScoreboardTeam> teams;
    private final Map<String, PacketScoreboardObjective> objectives;
    private final Map<UUID, Map<String, PacketScoreboardTeam>> playerTeams;
    private final Map<UUID, Map<String, PacketScoreboardObjective>> playerObjectives;
    
    public PacketScoreboard(@Nonnull final HelperPlugin plugin) {
        this.teams = Collections.synchronizedMap(new HashMap<String, PacketScoreboardTeam>());
        this.objectives = Collections.synchronizedMap(new HashMap<String, PacketScoreboardObjective>());
        this.playerTeams = Collections.synchronizedMap(new HashMap<UUID, Map<String, PacketScoreboardTeam>>());
        this.playerObjectives = Collections.synchronizedMap(new HashMap<UUID, Map<String, PacketScoreboardObjective>>());
        Events.subscribe(PlayerJoinEvent.class).handler(this::handlePlayerJoin).bindWith(plugin);
        Events.subscribe(PlayerQuitEvent.class).handler(this::handlePlayerQuit).bindWith(plugin);
    }
    
    private void handlePlayerJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        for (final PacketScoreboardTeam t : this.teams.values()) {
            if (t.shouldAutoSubscribe()) {
                t.subscribe(player);
            }
        }
        for (final PacketScoreboardObjective o : this.objectives.values()) {
            if (o.shouldAutoSubscribe()) {
                o.subscribe(player);
            }
        }
    }
    
    private void handlePlayerQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.teams.values().forEach(t -> {
            t.unsubscribe(player, true);
            t.removePlayer(player);
            return;
        });
        this.objectives.values().forEach(o -> o.unsubscribe(player, true));
        final Map<String, PacketScoreboardObjective> playerObjectives = this.playerObjectives.remove(player.getUniqueId());
        if (playerObjectives != null) {
            playerObjectives.values().forEach(o -> o.unsubscribe(player, true));
        }
        final Map<String, PacketScoreboardTeam> playerTeams = this.playerTeams.remove(player.getUniqueId());
        if (playerTeams != null) {
            playerTeams.values().forEach(t -> {
                t.unsubscribe(player, true);
                t.removePlayer(player);
            });
        }
    }
    
    @Override
    public PacketScoreboardTeam createTeam(final String id, final String title, final boolean autoSubscribe) {
        Preconditions.checkArgument(id.length() <= 16, (Object)"id cannot be longer than 16 characters");
        Preconditions.checkState(!this.teams.containsKey(id), (Object)"id already exists");
        final PacketScoreboardTeam team = new PacketScoreboardTeam(id, title, autoSubscribe);
        if (autoSubscribe) {
            for (final Player player : Players.all()) {
                team.subscribe(player);
            }
        }
        this.teams.put(id, team);
        return team;
    }
    
    @Nullable
    @Override
    public PacketScoreboardTeam getTeam(final String id) {
        return this.teams.get(id);
    }
    
    @Override
    public boolean removeTeam(final String id) {
        final PacketScoreboardTeam team = this.teams.remove(id);
        if (team == null) {
            return false;
        }
        team.unsubscribeAll();
        return true;
    }
    
    @Override
    public PacketScoreboardObjective createObjective(final String id, final String title, final DisplaySlot displaySlot, final boolean autoSubscribe) {
        Preconditions.checkArgument(id.length() <= 16, (Object)"id cannot be longer than 16 characters");
        Preconditions.checkState(!this.objectives.containsKey(id), (Object)"id already exists");
        final PacketScoreboardObjective objective = new PacketScoreboardObjective(id, title, displaySlot, autoSubscribe);
        if (autoSubscribe) {
            for (final Player player : Players.all()) {
                objective.subscribe(player);
            }
        }
        this.objectives.put(id, objective);
        return objective;
    }
    
    @Nullable
    @Override
    public PacketScoreboardObjective getObjective(final String id) {
        return this.objectives.get(id);
    }
    
    @Override
    public boolean removeObjective(final String id) {
        final PacketScoreboardObjective objective = this.objectives.remove(id);
        if (objective == null) {
            return false;
        }
        objective.unsubscribeAll();
        return true;
    }
    
    @Override
    public PacketScoreboardTeam createPlayerTeam(final Player player, final String id, final String title, final boolean autoSubscribe) {
        Preconditions.checkArgument(id.length() <= 16, (Object)"id cannot be longer than 16 characters");
        final Map<String, PacketScoreboardTeam> teams = this.playerTeams.computeIfAbsent(player.getUniqueId(), p -> new HashMap());
        Preconditions.checkState(!teams.containsKey(id), (Object)"id already exists");
        final PacketScoreboardTeam team = new PacketScoreboardTeam(id, title, autoSubscribe);
        if (autoSubscribe) {
            team.subscribe(player);
        }
        teams.put(id, team);
        return team;
    }
    
    @Nullable
    @Override
    public PacketScoreboardTeam getPlayerTeam(final Player player, final String id) {
        final Map<String, PacketScoreboardTeam> map = this.playerTeams.get(player.getUniqueId());
        if (map == null) {
            return null;
        }
        return map.get(id);
    }
    
    @Override
    public boolean removePlayerTeam(final Player player, final String id) {
        final Map<String, PacketScoreboardTeam> map = this.playerTeams.get(player.getUniqueId());
        if (map == null) {
            return false;
        }
        final PacketScoreboardTeam team = map.remove(id);
        if (team == null) {
            return false;
        }
        team.unsubscribeAll();
        return true;
    }
    
    @Override
    public PacketScoreboardObjective createPlayerObjective(final Player player, final String id, final String title, final DisplaySlot displaySlot, final boolean autoSubscribe) {
        Preconditions.checkArgument(id.length() <= 16, (Object)"id cannot be longer than 16 characters");
        final Map<String, PacketScoreboardObjective> objectives = this.playerObjectives.computeIfAbsent(player.getUniqueId(), p -> new HashMap());
        Preconditions.checkState(!objectives.containsKey(id), (Object)"id already exists");
        final PacketScoreboardObjective objective = new PacketScoreboardObjective(id, title, displaySlot, autoSubscribe);
        if (autoSubscribe) {
            objective.subscribe(player);
        }
        objectives.put(id, objective);
        return objective;
    }
    
    @Nullable
    @Override
    public PacketScoreboardObjective getPlayerObjective(final Player player, final String id) {
        final Map<String, PacketScoreboardObjective> map = this.playerObjectives.get(player.getUniqueId());
        if (map == null) {
            return null;
        }
        return map.get(id);
    }
    
    @Override
    public boolean removePlayerObjective(final Player player, final String id) {
        final Map<String, PacketScoreboardObjective> map = this.playerObjectives.get(player.getUniqueId());
        if (map == null) {
            return false;
        }
        final PacketScoreboardObjective objective = map.remove(id);
        if (objective == null) {
            return false;
        }
        objective.unsubscribeAll();
        return true;
    }
    
    static WrappedChatComponent toComponent(final String text) {
        return WrappedChatComponent.fromJson(GsonComponentSerializer.INSTANCE.serialize((Component)Text.fromLegacy(text)));
    }
}
