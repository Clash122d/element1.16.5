// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands.debug;

import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.boards.StatEntry;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Format extends SubCommand
{
    public Format() {
        super("format", Collections.emptyList(), "ajleaderboards.use", null);
        this.setShowInTabComplete(false);
    }
    
    @Override
    public List<String> autoComplete(final CommandSender sender, final String[] args) {
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        sender.sendMessage(LeaderboardPlugin.message(StatEntry.formatDouble(Double.parseDouble(args[0]))));
    }
}
