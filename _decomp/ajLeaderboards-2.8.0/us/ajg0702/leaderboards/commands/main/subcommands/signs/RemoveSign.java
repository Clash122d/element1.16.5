// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands.signs;

import org.bukkit.block.Block;
import java.util.Set;
import org.bukkit.entity.Player;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class RemoveSign extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public RemoveSign(final LeaderboardPlugin plugin) {
        super("remove", Collections.emptyList(), null, "Remove the sign youre looking at");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender commandSender, final String[] strings) {
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (!sender.isPlayer()) {
            sender.sendMessage(LeaderboardPlugin.message("&cYou must be in-game to do this!"));
            return;
        }
        final Player player = (Player)sender.getHandle();
        final Block target = player.getTargetBlock((Set)null, 10);
        if (!target.getType().toString().contains("SIGN")) {
            sender.sendMessage(LeaderboardPlugin.message("&cThe block you are looking at is not a sign! Please look at a sign to remove."));
            return;
        }
        if (this.plugin.getSignManager().removeSign(target.getLocation())) {
            sender.sendMessage(LeaderboardPlugin.message("&aSign removed!"));
        }
        else {
            sender.sendMessage(LeaderboardPlugin.message("&cThat is not an ajLeaderboards sign!"));
        }
    }
}
