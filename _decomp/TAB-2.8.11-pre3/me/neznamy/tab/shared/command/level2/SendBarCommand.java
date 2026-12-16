// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level2;

import java.util.Iterator;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import me.neznamy.tab.shared.features.bossbar.BossBarLine;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.bossbar.BossBar;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class SendBarCommand extends SubCommand
{
    public SendBarCommand() {
        super("bar", "tab.send.bar");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        final BossBar feature = (BossBar)TAB.getInstance().getFeatureManager().getFeature("bossbar");
        if (feature == null) {
            this.sendMessage(sender, "&4This command requires the bossbar feature to be enabled.");
            return;
        }
        if (args.length != 3) {
            this.sendMessage(sender, "Usage: /tab send bar <player> <bar name> <length>");
            return;
        }
        final TabPlayer target = TAB.getInstance().getPlayer(args[0]);
        if (target == null) {
            this.sendMessage(sender, this.getTranslation("player_not_found"));
            return;
        }
        final String barname = args[1];
        int duration;
        try {
            duration = Integer.parseInt(args[2]);
        }
        catch (final Exception e) {
            this.sendMessage(sender, args[1] + " is not a number!");
            return;
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    final BossBarLine bar = feature.lines.get(barname);
                    if (bar == null) {
                        sender.sendMessage("Bar not found", false);
                        return;
                    }
                    if (target.hasBossbarVisible()) {
                        bar.create(target);
                        target.getActiveBossBars().add(bar);
                    }
                    Thread.sleep(duration * 1000);
                    if (target.hasBossbarVisible()) {
                        bar.remove(target);
                        target.getActiveBossBars().remove(bar);
                    }
                }
                catch (final Exception ex) {}
            }
        }).start();
    }
    
    @Override
    public List<String> complete(final TabPlayer sender, final String[] arguments) {
        final BossBar b = (BossBar)TAB.getInstance().getFeatureManager().getFeature("bossbar");
        if (b == null) {
            return new ArrayList<String>();
        }
        final List<String> suggestions = new ArrayList<String>();
        if (arguments.length == 1) {
            return this.getPlayers(arguments[0]);
        }
        if (arguments.length == 2) {
            for (final String bar : b.lines.keySet()) {
                if (bar.toLowerCase().startsWith(arguments[1].toLowerCase())) {
                    suggestions.add(bar);
                }
            }
        }
        else if (arguments.length == 3 && b.lines.get(arguments[1]) != null) {
            for (final String time : Arrays.asList("5", "10", "30", "60", "120")) {
                if (time.startsWith(arguments[2])) {
                    suggestions.add(time);
                }
            }
        }
        return suggestions;
    }
}
