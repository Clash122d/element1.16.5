// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.bossbar.BossBar;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class BossBarCommand extends SubCommand
{
    public BossBarCommand() {
        super("bossbar", null);
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        final BossBar bossbar = (BossBar)TAB.getInstance().getFeatureManager().getFeature("bossbar");
        if (bossbar == null) {
            sender.sendMessage("&cBossbar feature is not enabled, therefore toggle command cannot be used.", true);
            return;
        }
        if (!bossbar.permToToggle || sender.hasPermission("tab.togglebar")) {
            sender.setBossbarVisible(!sender.hasBossbarVisible());
            if (sender.hasBossbarVisible()) {
                if (sender != null) {
                    bossbar.detectBossBarsAndSend(sender);
                }
                sender.sendMessage(this.getTranslation("bossbar-toggle-on"), true);
                if (bossbar.remember_toggle_choice) {
                    bossbar.bossbar_off_players.remove(sender.getName());
                    TAB.getInstance().getConfiguration().playerdata.set("bossbar-off", bossbar.bossbar_off_players);
                }
            }
            else {
                for (final me.neznamy.tab.api.bossbar.BossBar line : sender.getActiveBossBars().toArray(new me.neznamy.tab.api.bossbar.BossBar[0])) {
                    sender.removeBossBar(line);
                }
                sender.getActiveBossBars().clear();
                sender.sendMessage(this.getTranslation("bossbar-toggle-off"), true);
                if (bossbar.remember_toggle_choice && !bossbar.bossbar_off_players.contains(sender.getName())) {
                    bossbar.bossbar_off_players.add(sender.getName());
                    TAB.getInstance().getConfiguration().playerdata.set("bossbar-off", bossbar.bossbar_off_players);
                }
            }
        }
        else {
            sender.sendMessage(this.getTranslation("no_permission"), true);
        }
    }
}
