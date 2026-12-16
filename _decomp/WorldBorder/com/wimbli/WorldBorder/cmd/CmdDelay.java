// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.cmd;

import java.util.List;
import org.bukkit.entity.Player;
import com.wimbli.WorldBorder.Config;
import org.bukkit.command.CommandSender;

public class CmdDelay extends WBCmd
{
    public CmdDelay() {
        final String s = "delay";
        this.permission = s;
        this.name = s;
        final int n = 1;
        this.maxParams = n;
        this.minParams = n;
        this.addCmdExample(this.nameEmphasized() + "<amount> - time between border checks.");
        this.helpText = "Default value: 5. The <amount> is in server ticks, of which there are roughly 20 every second, each tick taking ~50ms. The default value therefore has border checks run about 4 times per second.";
    }
    
    @Override
    public void cmdStatus(final CommandSender sender) {
        final int delay = Config.TimerTicks();
        sender.sendMessage(CmdDelay.C_HEAD + "Timer delay is set to " + delay + " tick(s). That is roughly " + delay * 50 + "ms.");
    }
    
    @Override
    public void execute(final CommandSender sender, final Player player, final List<String> params, final String worldName) {
        int delay = 0;
        try {
            delay = Integer.parseInt(params.get(0));
            if (delay < 1) {
                throw new NumberFormatException();
            }
        }
        catch (final NumberFormatException ex) {
            this.sendErrorAndHelp(sender, "The timer delay must be an integer of 1 or higher.");
            return;
        }
        Config.setTimerTicks(delay);
        if (player != null) {
            this.cmdStatus(sender);
        }
    }
}
