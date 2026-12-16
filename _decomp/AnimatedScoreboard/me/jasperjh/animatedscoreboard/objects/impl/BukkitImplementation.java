// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.impl;

import org.bukkit.ChatColor;
import java.util.Iterator;
import org.bukkit.scoreboard.Team;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import org.bukkit.Bukkit;
import me.jasperjh.animatedscoreboard.enums.ScoreboardState;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboard;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.objects.ScoreboardImplementation;

public class BukkitImplementation implements ScoreboardImplementation
{
    @Override
    public boolean hasMaxLength() {
        return true;
    }
    
    @Override
    public boolean hasScoreboard(final Player player, final String name) {
        return player.getScoreboard().getObjective(DisplaySlot.SIDEBAR) != null && (name != null && name.equalsIgnoreCase(player.getScoreboard().getObjective(DisplaySlot.SIDEBAR).getName()));
    }
    
    @Override
    public boolean isInitialized(final PlayerScoreboard playerScoreboard) {
        return playerScoreboard.getState() == ScoreboardState.INITIALIZED || (playerScoreboard.getState() == ScoreboardState.INITIALIZING && !Bukkit.isPrimaryThread());
    }
    
    @Override
    public void initialize(final PlayerScoreboard playerScoreboard, final String title) {
        if (this.isInitialized(playerScoreboard)) {
            return;
        }
        final String objectiveName = playerScoreboard.getScoreboardPlayer().getObjectiveName();
        if (!Bukkit.isPrimaryThread()) {
            Bukkit.getScheduler().runTask((Plugin)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class), () -> this.initialize(playerScoreboard, title));
            playerScoreboard.setState(ScoreboardState.INITIALIZING);
            return;
        }
        playerScoreboard.setState(ScoreboardState.INITIALIZING);
        final Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
        Objective obj = board.getObjective(objectiveName);
        if (obj == null) {
            obj = board.registerNewObjective(objectiveName, "dummy");
        }
        obj.setDisplaySlot(DisplaySlot.SIDEBAR);
        playerScoreboard.getScoreboardPlayer().getPlayer().setScoreboard(board);
        playerScoreboard.setState(ScoreboardState.INITIALIZED);
    }
    
    @Override
    public boolean isValid(final PlayerScoreboard playerScoreboard) {
        if (playerScoreboard.getScoreboardPlayer() == null) {
            return false;
        }
        final Scoreboard board = playerScoreboard.getScoreboardPlayer().getPlayer().getScoreboard();
        if (board == null || board.getObjective(DisplaySlot.SIDEBAR) == null || board.getObjective(playerScoreboard.getScoreboardPlayer().getObjectiveName()) == null) {
            if (playerScoreboard.getState() == ScoreboardState.INITIALIZED) {
                playerScoreboard.setState(ScoreboardState.UNINITIALIZED);
            }
            return false;
        }
        return true;
    }
    
    @Override
    public void setTitle(final PlayerScoreboard playerScoreboard, final String title) {
        final ScoreboardPlayer scoreboardPlayer = playerScoreboard.getScoreboardPlayer();
        if (scoreboardPlayer == null) {
            return;
        }
        scoreboardPlayer.getPlayer().getScoreboard().getObjective(scoreboardPlayer.getObjectiveName()).setDisplayName(title);
    }
    
    @Override
    public void setLine(final Player player, final String teamName, final String prefix, final String suffix, final boolean forceLegacy) {
        final Scoreboard scoreboard = player.getScoreboard();
        if (scoreboard == null) {
            return;
        }
        final Team team = scoreboard.getTeam(teamName);
        team.setPrefix(prefix);
        team.setSuffix(suffix);
    }
    
    @Override
    public void remove(final PlayerScoreboard playerScoreboard) {
        final Scoreboard scoreboard = playerScoreboard.getScoreboardPlayer().getPlayer().getScoreboard();
        if (scoreboard == null) {
            return;
        }
        final Objective obj = scoreboard.getObjective(playerScoreboard.getScoreboardPlayer().getObjectiveName());
        for (final Team team : scoreboard.getTeams()) {
            team.unregister();
        }
        for (final String string : scoreboard.getEntries()) {
            scoreboard.resetScores(string);
        }
        if (obj != null) {
            obj.unregister();
        }
        if (playerScoreboard.getScoreboardPlayer().getPlayer() != null) {
            playerScoreboard.getScoreboardPlayer().getPlayer().setScoreboard(Bukkit.getScoreboardManager().getMainScoreboard());
        }
    }
    
    @Override
    public void updateScore(final PlayerScoreboard playerScoreboard, final String teamMember, final int score, final boolean hideScore) {
        final Scoreboard scoreboard = playerScoreboard.getScoreboardPlayer().getPlayer().getScoreboard();
        if (scoreboard == null) {
            return;
        }
        scoreboard.getObjective(DisplaySlot.SIDEBAR).getScore(teamMember).setScore(score);
    }
    
    @Override
    public void resetScores(final Player player, final PlayerScoreboard playerScoreboard, final String name) {
        final Scoreboard scoreboard = player.getScoreboard();
        if (scoreboard == null) {
            return;
        }
        scoreboard.resetScores(name);
    }
    
    @Override
    public void registerTeam(final Player player, final String name, final String teamMember, final boolean forceLegacy) {
        final Scoreboard scoreboard = player.getScoreboard();
        if (scoreboard == null) {
            return;
        }
        Team team = scoreboard.getTeam(name);
        if (team == null) {
            team = scoreboard.registerNewTeam(name);
            team.addEntry(teamMember);
        }
        if (forceLegacy) {
            team.setColor(ChatColor.WHITE);
        }
    }
    
    @Override
    public void unregisterTeam(final Player player, final String name) {
        final Scoreboard scoreboard = player.getScoreboard();
        if (scoreboard == null) {
            return;
        }
        final Team team = scoreboard.getTeam(name);
        if (team != null) {
            team.unregister();
        }
    }
}
