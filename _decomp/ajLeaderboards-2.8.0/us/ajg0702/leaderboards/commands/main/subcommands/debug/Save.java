// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands.debug;

import java.util.Locale;
import us.ajg0702.leaderboards.boards.TimedType;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Save extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Save(final LeaderboardPlugin plugin) {
        super("save", Collections.emptyList(), "ajleaderboards.debug", "");
        this.plugin = plugin;
        this.setShowInTabComplete(false);
    }
    
    @Override
    public List<String> autoComplete(final CommandSender sender, final String[] args) {
        if (args.length == 1) {
            return this.filterCompletion(this.plugin.getTopManager().getBoards(), args[0]);
        }
        if (args.length == 2) {
            return this.filterCompletion(TimedType.lowerNames(), args[1]);
        }
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (args.length < 2) {
            sender.sendMessage(LeaderboardPlugin.message("&cNot enough args! board, type"));
            return;
        }
        this.plugin.getResetSaver().save(args[0], TimedType.valueOf(args[1].toUpperCase(Locale.ROOT)));
        sender.sendMessage(LeaderboardPlugin.message("&adid it"));
    }
}
