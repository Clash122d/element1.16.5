// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level2;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import me.neznamy.tab.shared.features.bossbar.BossBarLine;
import me.neznamy.tab.shared.features.bossbar.BossBar;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class AnnounceBarCommand extends SubCommand
{
    public AnnounceBarCommand() {
        super("bar", "tab.announce.bar");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (TAB.getInstance().getFeatureManager().isFeatureEnabled("bossbar")) {
            final BossBar feature = (BossBar)TAB.getInstance().getFeatureManager().getFeature("bossbar");
            if (args.length == 2) {
                final String barname = args[0];
                try {
                    final int duration = Integer.parseInt(args[1]);
                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                final BossBarLine bar = feature.lines.get(barname);
                                if (bar == null) {
                                    sender.sendMessage("Bar not found", false);
                                    return;
                                }
                                feature.announcements.add(barname);
                                feature.announceEndTime = System.currentTimeMillis() + duration * 1000;
                                for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                                    if (all.hasBossbarVisible()) {
                                        bar.create(all);
                                        all.getActiveBossBars().add(bar);
                                    }
                                }
                                Thread.sleep(duration * 1000);
                                for (final TabPlayer all : TAB.getInstance().getPlayers()) {
                                    if (all.hasBossbarVisible()) {
                                        bar.remove(all);
                                        all.getActiveBossBars().remove(bar);
                                    }
                                }
                                feature.announcements.remove(barname);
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
                this.sendMessage(sender, "Usage: /tab announce bar <bar name> <length>");
            }
        }
        else {
            this.sendMessage(sender, "&4This command requires the bossbar feature to be enabled.");
        }
    }
    
    @Override
    public List<String> complete(final TabPlayer sender, final String[] arguments) {
        final BossBar b = (BossBar)TAB.getInstance().getFeatureManager().getFeature("bossbar");
        if (b == null) {
            return new ArrayList<String>();
        }
        final List<String> suggestions = new ArrayList<String>();
        if (arguments.length == 1) {
            for (final String bar : b.lines.keySet()) {
                if (bar.toLowerCase().startsWith(arguments[0].toLowerCase())) {
                    suggestions.add(bar);
                }
            }
        }
        else if (arguments.length == 2 && b.lines.get(arguments[0]) != null) {
            for (final String time : Arrays.asList("5", "10", "30", "60", "120")) {
                if (time.startsWith(arguments[1])) {
                    suggestions.add(time);
                }
            }
        }
        return suggestions;
    }
}
