// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class ReloadCommand extends SubCommand
{
    public ReloadCommand() {
        super("reload", "tab.reload");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        TAB.getInstance().unload();
        TAB.getInstance().load();
        if (TAB.getInstance().isDisabled()) {
            if (sender != null) {
                this.sendMessage(sender, TAB.getInstance().getConfiguration().reloadFailed.replace("%file%", TAB.getInstance().brokenFile));
            }
        }
        else {
            this.sendMessage(sender, this.getTranslation("reloaded"));
        }
    }
}
