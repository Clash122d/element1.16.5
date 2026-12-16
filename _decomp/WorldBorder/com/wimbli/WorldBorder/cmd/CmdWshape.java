// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import com.wimbli.WorldBorder.BorderData;
import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdWshape extends WBCmd
{
    public CmdWshape() {
        final String s = "wshape";
        this.permission = s;
        this.name = s;
        this.minParams = 1;
        this.maxParams = 2;
        this.addCmdExample(this.nameEmphasized() + "{world} <elliptic|rectangular|default> - shape");
        this.addCmdExample(CmdWshape.C_DESC + "     override for a single world.", true, true, false);
        this.addCmdExample(this.nameEmphasized() + "{world} <round|square|default> - same as above.");
        this.helpText = "This will override the default border shape for a single world. The value \"default\" implies a world is just using the default border shape. See the " + this.commandEmphasized("shape") + CmdWshape.C_DESC + "command for more info and to set the default border shape.";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, String worldName) {
        if (player == null && params.size() == 1) {
            this.sendErrorAndHelp(sender, "When running this command from console, you must specify a world.");
            return;
        }
        String shapeName = "";
        if (params.size() == 2) {
            worldName = params.get(0);
            shapeName = params.get(1).toLowerCase();
        }
        else {
            worldName = player.getWorld().getName();
            shapeName = params.get(0).toLowerCase();
        }
        final BorderData border = Config.Border(worldName);
        if (border == null) {
            this.sendErrorAndHelp(sender, "This world (\"" + worldName + "\") does not have a border set.");
            return;
        }
        Boolean shape = null;
        if (shapeName.equals("rectangular") || shapeName.equals("square")) {
            shape = false;
        }
        else if (shapeName.equals("elliptic") || shapeName.equals("round")) {
            shape = true;
        }
        border.setShape(shape);
        Config.setBorder(worldName, border, false);
        sender.sendMessage("Border shape for world \"" + worldName + "\" is now set to \"" + Config.ShapeName(shape) + "\".");
    }
}
