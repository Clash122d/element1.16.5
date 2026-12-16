// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import us.ajg0702.leaderboards.boards.StatEntry;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import us.ajg0702.leaderboards.boards.TimedType;
import org.bukkit.Bukkit;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class ListBoards extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public ListBoards(final LeaderboardPlugin plugin) {
        super("list", Collections.emptyList(), "ajleaderboards.use", "List all boards in ajleaderboards, or list the top 10 players in a certain board.");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender commandSender, final String[] args) {
        return this.filterCompletion(this.plugin.getTopManager().getBoards(), args[0]);
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
            if (args.length < 1) {
                final StringBuilder list = new StringBuilder("&6Boards");
                this.plugin.getTopManager().getBoards().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final String boardn = iterator.next();
                    list.append("\n&7- &e").append(boardn);
                }
                sender.sendMessage(LeaderboardPlugin.message(list.toString()));
            }
            else {
                final String boardn2 = args[0];
                if (!this.plugin.getCache().boardExists(boardn2)) {
                    sender.sendMessage(LeaderboardPlugin.message("&cThe board '" + boardn2 + "' does not exist."));
                }
                else {
                    final StringBuilder list2 = new StringBuilder("&6Top for " + boardn2);
                    for (int i = 1; i <= 10; ++i) {
                        final StatEntry e = this.plugin.getCache().getStat(i, boardn2, TimedType.ALLTIME);
                        list2.append("\n&6").append(i).append(". &e").append(e.getPlayerName()).append(" &7- &e").append(e.getScorePretty());
                    }
                    sender.sendMessage(LeaderboardPlugin.message(list2.toString()));
                }
            }
        });
    }
}
