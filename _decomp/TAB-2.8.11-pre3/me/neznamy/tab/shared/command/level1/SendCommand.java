// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import java.util.Arrays;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.level2.SendBarCommand;
import me.neznamy.tab.shared.command.SubCommand;

public class SendCommand extends SubCommand
{
    public SendCommand() {
        super("send", null);
        this.subcommands.put("bar", new SendBarCommand());
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (args.length > 0) {
            final String arg0 = args[0].toLowerCase();
            final SubCommand command = this.subcommands.get(arg0);
            if (command != null) {
                if (command.hasPermission(sender)) {
                    command.execute(sender, Arrays.copyOfRange(args, 1, args.length));
                }
                else {
                    this.sendMessage(sender, this.getTranslation("no_permission"));
                }
            }
            else {
                this.sendMessage(sender, "Usage: /tab send <type> <player> <bar name> <length>");
                this.sendMessage(sender, "Currently supported types: &lbar");
            }
        }
        else {
            this.sendMessage(sender, "Usage: /tab send <type> <player> <bar name> <length>");
            this.sendMessage(sender, "Currently supported types: &lbar");
        }
    }
}
