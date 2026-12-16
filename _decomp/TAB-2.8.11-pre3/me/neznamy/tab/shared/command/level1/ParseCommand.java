// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class ParseCommand extends SubCommand
{
    public ParseCommand() {
        super("parse", "tab.parse");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (args.length > 0) {
            String replaced = String.join(" ", (CharSequence[])args);
            final String message = TAB.getInstance().getPlaceholderManager().color("&6Replacing placeholder &e%placeholder%" + ((sender == null) ? "" : ("&6 for player &e" + sender.getName()))).replace("%placeholder%", replaced);
            this.sendRawMessage(sender, message);
            replaced = TAB.getInstance().getPlatform().replaceAllPlaceholders(replaced, sender);
            final IChatBaseComponent colored = IChatBaseComponent.fromColoredText("With colors: " + replaced);
            if (sender != null) {
                sender.sendMessage(colored);
            }
            else {
                this.sendRawMessage(sender, colored.toLegacyText());
            }
            this.sendRawMessage(sender, "Without colors: " + replaced.replace('§', '&'));
        }
        else {
            this.sendMessage(sender, "Usage: /tab parse <placeholder>");
        }
    }
}
