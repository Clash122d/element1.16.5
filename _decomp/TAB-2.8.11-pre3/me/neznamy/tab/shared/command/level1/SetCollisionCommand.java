// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class SetCollisionCommand extends SubCommand
{
    public SetCollisionCommand() {
        super("setcollision", "tab.setcollision");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (args.length == 2) {
            final TabPlayer target = TAB.getInstance().getPlayer(args[0]);
            if (target == null) {
                this.sendMessage(sender, this.getTranslation("player_not_found"));
                return;
            }
            try {
                final boolean value = Boolean.parseBoolean(args[1]);
                target.setCollisionRule(value);
                target.updateTeamData();
            }
            catch (final Exception e) {
                this.sendMessage(sender, "&c\"" + args[1] + "\" is not a valid true/false value");
            }
        }
        else {
            this.sendMessage(sender, "&cUsage: /tab setcollision <player> <true/false>");
        }
    }
}
