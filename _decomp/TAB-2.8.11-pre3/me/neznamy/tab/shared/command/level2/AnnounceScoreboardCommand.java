// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level2;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import me.neznamy.tab.api.Scoreboard;
import me.neznamy.tab.shared.features.scoreboard.ScoreboardManager;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class AnnounceScoreboardCommand extends SubCommand
{
    public AnnounceScoreboardCommand() {
        super("scoreboard", "tab.announce.scoreboard");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (TAB.getInstance().getFeatureManager().isFeatureEnabled("scoreboard")) {
            final ScoreboardManager feature = (ScoreboardManager)TAB.getInstance().getFeatureManager().getFeature("scoreboard");
            if (args.length == 2) {
                final String scoreboard = args[0];
                try {
                    final int duration = Integer.parseInt(args[1]);
                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                final Scoreboard sb = feature.getScoreboards().get(scoreboard);
                                if (sb == null) {
                                    sender.sendMessage("Scoreboard not found", false);
                                    return;
                                }
                                feature.announcement = sb;
                                final Map<TabPlayer, Scoreboard> previous = new HashMap<TabPlayer, Scoreboard>();
                                for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                                    if (all.isScoreboardVisible()) {
                                        previous.put(all, all.getActiveScoreboard());
                                        if (all.getActiveScoreboard() != null) {
                                            all.getActiveScoreboard().unregister(all);
                                        }
                                        sb.register(all);
                                    }
                                }
                                Thread.sleep(duration * 1000);
                                for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                                    if (all.hasBossbarVisible()) {
                                        sb.unregister(all);
                                        if (previous.get(all) == null) {
                                            continue;
                                        }
                                        previous.get(all).register(all);
                                    }
                                }
                                feature.announcement = null;
                            }
                            catch (final Exception ex) {}
                        }
                    }).start();
                }
                catch (final Exception e) {
                    sender.sendMessage(args[1] + " is not a number!", false);
                }
            }
            else {
                this.sendMessage(sender, "Usage: /tab announce scoreboard <scoreboard name> <length>");
            }
        }
        else {
            this.sendMessage(sender, "&4This command requires the scoreboard feature to be enabled.");
        }
    }
    
    @Override
    public List<String> complete(final TabPlayer sender, final String[] arguments) {
        final ScoreboardManager s = (ScoreboardManager)TAB.getInstance().getFeatureManager().getFeature("scoreboard");
        if (s == null) {
            return new ArrayList<String>();
        }
        final List<String> suggestions = new ArrayList<String>();
        if (arguments.length == 1) {
            for (final String bar : s.getScoreboards().keySet()) {
                if (bar.toLowerCase().startsWith(arguments[0].toLowerCase())) {
                    suggestions.add(bar);
                }
            }
        }
        else if (arguments.length == 2 && s.getScoreboards().get(arguments[0]) != null) {
            for (final String time : Arrays.asList("5", "10", "30", "60", "120")) {
                if (time.startsWith(arguments[1])) {
                    suggestions.add(time);
                }
            }
        }
        return suggestions;
    }
}
