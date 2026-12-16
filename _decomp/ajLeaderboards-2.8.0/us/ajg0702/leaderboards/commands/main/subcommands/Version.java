// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Version extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Version(final LeaderboardPlugin plugin) {
        super("version", Collections.singletonList("ver"), null, "Show the version of ajLeaderboards");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender commandSender, final String[] strings) {
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        sender.sendMessage(LeaderboardPlugin.message("<gold>ajLedeaderboards v<yellow>" + this.plugin.getDescription().getVersion() + "<gold> by ajgeiss0702"));
    }
}
