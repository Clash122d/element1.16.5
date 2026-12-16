// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import us.ajg0702.leaderboards.libs.configurate.ConfigurateException;
import java.util.logging.Level;
import us.ajg0702.leaderboards.TimeUtils;
import us.ajg0702.leaderboards.Debug;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Reload extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Reload(final LeaderboardPlugin plugin) {
        super("reload", Collections.emptyList(), "ajleaderboards.use", "Reload the config files");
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
        try {
            this.plugin.getAConfig().reload();
            this.plugin.setWeeklyResetDay();
            this.plugin.getMessages().reload();
            this.plugin.getSignManager().reload();
            this.plugin.reloadInterval();
            Debug.setDebug(this.plugin.getAConfig().getBoolean("debug"));
            Debug.setParticles(this.plugin.getAConfig().getBoolean("particles"));
            TimeUtils.setStrings(this.plugin.getMessages());
        }
        catch (final ConfigurateException e) {
            this.plugin.getLogger().log(Level.WARNING, "Unable to reload the config:", e);
            sender.sendMessage(this.plugin.getMessages().getComponent("commands.reload.fail", new String[0]));
            return;
        }
        this.plugin.getContextLoader().checkReload();
        sender.sendMessage(this.plugin.getMessages().getComponent("commands.reload.success", new String[0]));
    }
}
