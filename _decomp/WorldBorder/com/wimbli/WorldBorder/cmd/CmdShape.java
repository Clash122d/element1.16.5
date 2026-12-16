// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdShape extends WBCmd
{
    public CmdShape() {
        final String s = "shape";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<round|square> - set the default border shape.");
        this.addCmdExample(this.nameEmphasized() + "<elliptic|rectangular> - same as above.");
        this.helpText = "Default value: round/elliptic. The default border shape will be used on all worlds which don't have an individual shape set using the " + this.commandEmphasized("wshape") + CmdShape.C_DESC + "command. Elliptic and round work the same, as rectangular and square do. The difference is down to whether the X and Z radius are the same.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        sender.sendMessage(CmdShape.C_HEAD + "The default border shape for all worlds is currently set to \"" + Config.ShapeName() + "\".");
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        final String shape = params.get(0).toLowerCase();
        if (shape.equals("rectangular") || shape.equals("square")) {
            Config.setShape(false);
        }
        else {
            if (!shape.equals("elliptic") && !shape.equals("round")) {
                this.sendErrorAndHelp(sender, "You must specify one of the 4 valid shape names below.");
                return;
            }
            Config.setShape(true);
        }
        if (player != null) {
            this.cmdStatus(sender);
        }
    }
}
