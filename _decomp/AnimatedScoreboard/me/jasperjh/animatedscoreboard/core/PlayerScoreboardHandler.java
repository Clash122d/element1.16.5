// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.core;

import org.bukkit.plugin.Plugin;
import java.util.logging.Level;
import org.bukkit.World;
import java.util.Collection;
import java.util.Collections;
import me.jasperjh.animatedscoreboard.config.PlayerScoreboardFile;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import com.google.common.collect.Lists;
import java.util.Comparator;
import java.util.TreeMap;
import com.google.common.collect.Maps;
import org.bukkit.scheduler.BukkitTask;
import me.jasperjh.animatedscoreboard.objects.ScoreboardOption;
import me.jasperjh.animatedscoreboard.enums.WorldOption;
import me.jasperjh.animatedscoreboard.objects.trigger.PlayerScoreboardTriggerTemplate;
import java.util.List;
import me.jasperjh.animatedscoreboard.objects.ScoreboardWorld;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardTemplate;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import java.util.UUID;
import java.util.Map;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class PlayerScoreboardHandler
{
    private final AnimatedScoreboard plugin;
    private final Map<UUID, ScoreboardPlayer> players;
    private final Map<String, PlayerScoreboardTemplate> scoreboards;
    private final Map<String, ScoreboardWorld> worlds;
    private final List<PlayerScoreboardTriggerTemplate> triggerBoards;
    private final Map<WorldOption, ScoreboardOption> optionTemplates;
    private BukkitTask task;
    
    public PlayerScoreboardHandler(final AnimatedScoreboard plugin) {
        this.plugin = plugin;
        this.players = Maps.newConcurrentMap();
        this.scoreboards = new TreeMap<String, PlayerScoreboardTemplate>(String.CASE_INSENSITIVE_ORDER);
        this.worlds = new TreeMap<String, ScoreboardWorld>(String.CASE_INSENSITIVE_ORDER);
        this.triggerBoards = Lists.newArrayList();
        this.optionTemplates = Maps.newEnumMap((Class)WorldOption.class);
    }
    
    public void loadOnlinePlayers() {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final ScoreboardPlayer scoreboardPlayer = new ScoreboardPlayer(this.plugin, player);
            this.players.put(player.getUniqueId(), scoreboardPlayer);
            scoreboardPlayer.switchScoreboard(player.getWorld());
        }
    }
    
    public ScoreboardPlayer registerPlayer(final Player player) {
        if (!player.isOnline()) {
            return null;
        }
        return this.players.computeIfAbsent(player.getUniqueId(), k -> new ScoreboardPlayer(this.plugin, player));
    }
    
    public void removePlayer(final Player player) {
        final ScoreboardPlayer scoreboardPlayer = this.players.remove(player.getUniqueId());
        if (scoreboardPlayer == null) {
            return;
        }
        scoreboardPlayer.removeScoreboardNow();
        this.plugin.getPlayerStorage().setScoreboardEnabled(player.getUniqueId(), scoreboardPlayer.isScoreboardEnabled());
    }
    
    public void updatePlayer(final Player player) {
        final ScoreboardPlayer scoreboardPlayer = this.players.get(player.getUniqueId());
        if (scoreboardPlayer != null) {
            scoreboardPlayer.switchScoreboard(player.getWorld());
        }
        else {
            this.registerPlayer(player);
        }
    }
    
    private ScoreboardWorld getWorld(final String name) {
        if (this.worlds.containsKey(name)) {
            return this.worlds.get(name);
        }
        final ScoreboardWorld scoreboardWorld = new ScoreboardWorld(this);
        this.worlds.put(name, scoreboardWorld);
        return scoreboardWorld;
    }
    
    public ScoreboardOption getOption(final WorldOption option) {
        return this.optionTemplates.get(option);
    }
    
    public PlayerScoreboardTemplate getOrCreateTemplate(final String file) {
        if (this.scoreboards.containsKey(file)) {
            return this.scoreboards.get(file);
        }
        final String permission = this.plugin.getConfigFile().getString("permissions." + file);
        final PlayerScoreboardFile scoreboardFile = new PlayerScoreboardFile(this.plugin, file);
        final PlayerScoreboardTemplate template = new PlayerScoreboardTemplate(scoreboardFile, permission);
        this.scoreboards.put(file, template);
        return template;
    }
    
    public PlayerScoreboardFile getScoreboardConfig(final String name) {
        return new PlayerScoreboardFile(this.plugin, name);
    }
    
    public void addTemplate(final WorldOption option, final String file) {
        this.getOrCreateTemplate(file);
        this.optionTemplates.computeIfAbsent(option, key -> new ScoreboardOption(this)).addBoard(file);
    }
    
    public void addTemplate(final String world, final String file) {
        this.getOrCreateTemplate(file);
        this.getWorld(world).addBoard(file);
    }
    
    public Map<String, PlayerScoreboardTemplate> getScoreboards() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends PlayerScoreboardTemplate>)this.scoreboards);
    }
    
    public Collection<String> getScoreboardNames() {
        return Collections.unmodifiableCollection((Collection<? extends String>)this.scoreboards.keySet());
    }
    
    public Map<WorldOption, ScoreboardOption> getOptionsWithBoards() {
        return Collections.unmodifiableMap((Map<? extends WorldOption, ? extends ScoreboardOption>)this.optionTemplates);
    }
    
    public Map<String, ScoreboardWorld> getWorlds() {
        return this.worlds;
    }
    
    public boolean isActiveIn(final String board, final World world) {
        if (board == null) {
            return false;
        }
        for (final Map.Entry<WorldOption, ScoreboardOption> entries : this.optionTemplates.entrySet()) {
            if (entries.getValue().hasScoreboard(board)) {
                return true;
            }
        }
        if (world == null) {
            return false;
        }
        final ScoreboardWorld scoreboardWorld = this.worlds.get(world.getName());
        return scoreboardWorld != null && scoreboardWorld.hasScoreboard(board);
    }
    
    public PlayerScoreboardTemplate getScoreboardByName(final String name) {
        if (name == null) {
            return null;
        }
        return this.scoreboards.get(name);
    }
    
    public void addTriggerScoreboard(final PlayerScoreboardTriggerTemplate template) {
        this.triggerBoards.add(template);
    }
    
    public void init() {
        if (this.task != null) {
            this.task.cancel();
        }
        this.task = Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this.plugin, () -> {
            final Iterator<ScoreboardPlayer> players = this.players.values().iterator();
            while (players.hasNext()) {
                final ScoreboardPlayer player = players.next();
                try {
                    if (!player.tickScoreboards()) {
                        players.remove();
                    }
                    else {
                        continue;
                    }
                }
                catch (final Exception e) {
                    this.plugin.log(Level.SEVERE, "Something went wrong during a scoreboard tick of {0}:", (player.getPlayer() == null) ? "null" : player.getPlayer().getName());
                    if (player.getPlayer() != null) {
                        player.switchScoreboard(player.getPlayer().getWorld());
                    }
                    e.printStackTrace();
                }
            }
        }, 20L, 1L);
    }
    
    public void clearScoreboards() {
        if (this.task != null) {
            this.task.cancel();
        }
        for (final ScoreboardPlayer player : this.players.values()) {
            player.removeScoreboardNow();
            this.plugin.getPlayerStorage().setScoreboardEnabled(player.getPlayer().getUniqueId(), player.isScoreboardEnabled());
        }
        for (final ScoreboardWorld world : this.worlds.values()) {
            world.clearScoreboards();
        }
        this.scoreboards.clear();
        this.worlds.clear();
        this.triggerBoards.clear();
        this.optionTemplates.clear();
    }
    
    public ScoreboardWorld getScoreboardWorldByName(final String name) {
        return this.worlds.get(name);
    }
    
    public ScoreboardPlayer getPlayer(final UUID uniqueId) {
        final ScoreboardPlayer scoreboardPlayer = this.players.get(uniqueId);
        if (scoreboardPlayer == null) {
            final Player player = Bukkit.getPlayer(uniqueId);
            if (player != null) {
                return this.registerPlayer(player);
            }
        }
        return scoreboardPlayer;
    }
    
    public ScoreboardPlayer getPlayer(final Player player) {
        return this.registerPlayer(player);
    }
    
    public boolean hasScoreboardEnabled(final UUID uuid) {
        final ScoreboardPlayer player = this.getPlayer(uuid);
        return player != null && player.isScoreboardEnabled();
    }
    
    public boolean hasScoreboardEnabled(final Player player) {
        final ScoreboardPlayer scoreboardPlayer = this.getPlayer(player);
        return scoreboardPlayer != null && scoreboardPlayer.isScoreboardEnabled();
    }
}
