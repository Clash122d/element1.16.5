// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import com.wimbli.WorldBorder.BorderData;
import com.wimbli.WorldBorder.Config;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CmdRadius extends WBCmd
{
    public CmdRadius() {
        final String s = "radius";
        this.permission = s;
        this.name = s;
        this.hasWorldNameInput = true;
        this.minParams = 1;
        this.maxParams = 2;
        this.addCmdExample(this.nameEmphasizedW() + "<radiusX> [radiusZ] - change radius.");
        this.helpText = "Using this command you can adjust the radius of an existing border. If [radiusZ] is not specified, the radiusX value will be used for both. You can also optionally specify + or - at the start of <radiusX> and [radiusZ] to increase or decrease the existing radius rather than setting a new value.";
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, String worldName) {
        if (worldName == null) {
            worldName = player.getWorld().getName();
        }
        final BorderData border = Config.Border(worldName);
        if (border == null) {
            this.sendErrorAndHelp(sender, "This world (\"" + worldName + "\") must first have a border set normally.");
            return;
        }
        final double x = border.getX();
        final double z = border.getZ();
        int radiusX;
        int radiusZ;
        try {
            if (params.get(0).startsWith("+")) {
                radiusX = border.getRadiusX();
                radiusX += Integer.parseInt(params.get(0).substring(1));
            }
            else if (params.get(0).startsWith("-")) {
                radiusX = border.getRadiusX();
                radiusX -= Integer.parseInt(params.get(0).substring(1));
            }
            else {
                radiusX = Integer.parseInt(params.get(0));
            }
            if (params.size() == 2) {
                if (params.get(1).startsWith("+")) {
                    radiusZ = border.getRadiusZ();
                    radiusZ += Integer.parseInt(params.get(1).substring(1));
                }
                else if (params.get(1).startsWith("-")) {
                    radiusZ = border.getRadiusZ();
                    radiusZ -= Integer.parseInt(params.get(1).substring(1));
                }
                else {
                    radiusZ = Integer.parseInt(params.get(1));
                }
            }
            else {
                radiusZ = radiusX;
            }
        }
        catch (final NumberFormatException ex) {
            this.sendErrorAndHelp(sender, "The radius value(s) must be integers.");
            return;
        }
        Config.setBorder(worldName, radiusX, radiusZ, x, z);
        if (player != null) {
            sender.sendMessage("Radius has been set. " + Config.BorderDescription(worldName));
        }
    }
}
