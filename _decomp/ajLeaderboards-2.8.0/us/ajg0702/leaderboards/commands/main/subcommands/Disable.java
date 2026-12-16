// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Disable extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Disable(final LeaderboardPlugin plugin) {
        super("disable", Collections.emptyList(), "ajleaderboards.disable", "disable the plugin");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender commandSender, final String[] strings) {
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (!this.checkPermission(sender)) {
            sender.sendMessage(this.plugin.getMessages().getComponent("noperm", new String[0]));
            return;
        }
        this.plugin.performDisable();
        sender.sendMessage(Component.text("Plugin successfully disabled."));
    }
}
