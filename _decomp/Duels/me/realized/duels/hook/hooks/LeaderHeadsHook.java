// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import me.realized.duels.data.UserData;
import org.bukkit.entity.Player;
import java.util.List;
import java.util.Arrays;
import me.robin.leaderheads.objects.BoardType;
import me.robin.leaderheads.datacollectors.OnlineDataCollector;
import me.realized.duels.data.UserManagerImpl;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class LeaderHeadsHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "LeaderHeads";
    private final Config config;
    private final UserManagerImpl userManager;
    
    public LeaderHeadsHook(final DuelsPlugin plugin) {
        super(plugin, "LeaderHeads");
        this.config = plugin.getConfiguration();
        this.userManager = plugin.getUserManager();
        plugin.doSyncAfter(() -> {
            new DuelWinsCollector(this.config.getLhWinsTitle(), this.config.getLhWinsCmd());
            new DuelLossesCollector(this.config.getLhLossesTitle(), this.config.getLhLossesCmd());
        }, 1L);
    }
    
    public class DuelWinsCollector extends OnlineDataCollector
    {
        DuelWinsCollector(final String title, final String command) {
            super("duels-wins", "Duels", BoardType.DEFAULT, title, command, (List)Arrays.asList(null, null, null, null));
        }
        
        public Double getScore(final Player player) {
            final UserData user;
            return ((user = LeaderHeadsHook.this.userManager.get(player)) != null) ? user.getWins() : 0.0;
        }
    }
    
    public class DuelLossesCollector extends OnlineDataCollector
    {
        DuelLossesCollector(final String title, final String command) {
            super("duels-losses", "Duels", BoardType.DEFAULT, title, command, (List)Arrays.asList(null, null, null, null));
        }
        
        public Double getScore(final Player player) {
            final UserData user;
            return ((user = LeaderHeadsHook.this.userManager.get(player)) != null) ? user.getLosses() : 0.0;
        }
    }
}
