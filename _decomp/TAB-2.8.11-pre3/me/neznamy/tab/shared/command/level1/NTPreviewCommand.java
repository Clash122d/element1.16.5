// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class NTPreviewCommand extends SubCommand
{
    public NTPreviewCommand() {
        super("ntpreview", "tab.ntpreview");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        if (TAB.getInstance().getFeatureManager().getFeature("nametagx") != null) {
            if (sender != null) {
                sender.toggleNametagPreview();
            }
            else {
                this.sendMessage(sender, "&c[TAB] This command must be ran from the game");
            }
        }
        else {
            this.sendMessage(sender, this.getTranslation("unlimited_nametag_mode_not_enabled"));
        }
    }
}
