// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.scoreboard.ScoreboardManager;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class ScoreboardCommand extends SubCommand
{
    public ScoreboardCommand() {
        super("scoreboard", null);
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        final ScoreboardManager scoreboard = (ScoreboardManager)TAB.getInstance().getFeatureManager().getFeature("scoreboard");
        if (scoreboard == null) {
            this.sendMessage(sender, TAB.getInstance().getPlaceholderManager().color("&cScoreboard feature is not enabled, therefore toggle command cannot be used."));
            return;
        }
        if (!scoreboard.permToToggle || sender.hasPermission("tab.togglescoreboard")) {
            if (args.length == 0) {
                sender.toggleScoreboard(true);
            }
            TabPlayer p = sender;
            if (args.length >= 2 && TAB.getInstance().getPlayer(args[1]) != null) {
                p = TAB.getInstance().getPlayer(args[1]);
            }
            if (args.length >= 1) {
                if (args[0].equalsIgnoreCase("on")) {
                    p.setScoreboardVisible(true, true);
                }
                if (args[0].equalsIgnoreCase("off")) {
                    p.setScoreboardVisible(false, true);
                }
                if (args[0].equalsIgnoreCase("toggle")) {
                    p.toggleScoreboard(true);
                }
            }
        }
        else {
            sender.sendMessage(this.getTranslation("no_permission"), true);
        }
    }
}
