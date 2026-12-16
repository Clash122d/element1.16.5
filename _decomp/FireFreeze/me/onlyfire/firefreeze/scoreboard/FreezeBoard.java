// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.scoreboard;

import java.util.Iterator;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.DisplaySlot;
import me.onlyfire.firefreeze.utils.ColorUtil;
import me.onlyfire.firefreeze.objects.FreezeProfile;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.ScoreboardManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import me.onlyfire.firefreeze.Firefreeze;

public class FreezeBoard
{
    private Firefreeze plugin;
    private static FreezeBoard instance;
    
    public FreezeBoard(final Firefreeze plugin) {
        this.plugin = plugin;
    }
    
    public void createScoreboard(final Player player, final Player staff) {
        final ScoreboardManager manager = Bukkit.getScoreboardManager();
        final Scoreboard scoreboard = manager.getNewScoreboard();
        if (this.plugin.getScoreboardFile().getBoolean("enable_freeze_scoreboard")) {
            player.setScoreboard(scoreboard);
            this.plugin.getScoreboardPlayers().put(player.getUniqueId(), new ScoreBoardUpdater(player, staff));
        }
    }
    
    public void deleteScoreboard(final Player player) {
        player.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
        this.plugin.getScoreboardPlayers().remove(player.getUniqueId());
    }
    
    public static FreezeBoard getInstance() {
        if (FreezeBoard.instance == null) {
            FreezeBoard.instance = new FreezeBoard(Firefreeze.getInstance());
        }
        return FreezeBoard.instance;
    }
    
    public static class ScoreBoardUpdater extends BukkitRunnable
    {
        private Player player;
        private Player staff;
        private Firefreeze plugin;
        
        public ScoreBoardUpdater(final Player player, final Player staff) {
            this.plugin = Firefreeze.getInstance();
            this.player = player;
            this.staff = staff;
            this.runTaskTimerAsynchronously((Plugin)this.plugin, 2L, 20L);
        }
        
        public void run() {
            if (this.player == null) {
                this.cancel();
            }
            final FreezeProfile profile = new FreezeProfile(this.player);
            if (profile.isFrozen()) {
                Scoreboard scoreboard = this.player.getScoreboard();
                if (scoreboard == null) {
                    scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();
                }
                if (this.plugin.getScoreboardFile().getBoolean("enable_freeze_scoreboard")) {
                    Objective objective = scoreboard.getObjective("firefreezescore");
                    if (objective == null) {
                        objective = scoreboard.registerNewObjective("firefreezescore", "dummy");
                        objective.setDisplayName(ColorUtil.colorize(this.plugin.getScoreboardFile().getString("title")));
                        objective.setDisplaySlot(DisplaySlot.SIDEBAR);
                    }
                    int size = this.plugin.getScoreboardFile().getStringList("lines").size();
                    final StringBuilder noLine = new StringBuilder("§r");
                    for (final String s : this.plugin.getScoreboardFile().getStringList("lines")) {
                        if (s.isEmpty() || s.equals("")) {
                            noLine.append("§r");
                            objective.getScore(ColorUtil.colorizePAPI(this.player, noLine.toString()).replace("{staff}", this.staff.getName())).setScore(size);
                        }
                        else {
                            objective.getScore(ColorUtil.colorizePAPI(this.player, s).replace("{staff}", this.staff.getName())).setScore(size);
                        }
                        --size;
                    }
                }
                this.player.setScoreboard(scoreboard);
            }
            else {
                this.cancel();
            }
        }
    }
}
