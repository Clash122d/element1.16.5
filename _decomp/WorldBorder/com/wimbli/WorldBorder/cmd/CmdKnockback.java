// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdKnockback extends WBCmd
{
    public CmdKnockback() {
        final String s = "knockback";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<distance> - how far to move the player back.");
        this.helpText = "Default value: 3.0 (blocks). Players who cross the border will be knocked back to this distance inside.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        final double kb = Config.KnockBack();
        if (kb < 1.0) {
            sender.sendMessage(CmdKnockback.C_HEAD + "Knockback is set to 0, disabling border enforcement.");
        }
        else {
            sender.sendMessage(CmdKnockback.C_HEAD + "Knockback is set to " + kb + " blocks inside the border.");
        }
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        double numBlocks = 0.0;
        try {
            numBlocks = Double.parseDouble(params.get(0));
            if (numBlocks < 0.0 || (numBlocks > 0.0 && numBlocks < 1.0)) {
                throw new NumberFormatException();
            }
        }
        catch (final NumberFormatException ex) {
            this.sendErrorAndHelp(sender, "The knockback must be a decimal value of at least 1.0, or it can be 0.");
            return;
        }
        Config.setKnockBack(numBlocks);
        if (player != null) {
            this.cmdStatus(sender);
        }
    }
}
