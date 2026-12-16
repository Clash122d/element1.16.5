// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.commands;

import com.trafalcraft.antiRedstoneClock.util.Msg;
import com.trafalcraft.antiRedstoneClock.Main;
import org.bukkit.command.CommandSender;

public class SetMaxPulses
{
    private static final SetMaxPulses ourInstance;
    
    public static SetMaxPulses getInstance() {
        return SetMaxPulses.ourInstance;
    }
    
    private SetMaxPulses() {
    }
    
    public void performCMD(final CommandSender sender, final String... args) {
        try {
            Main.getInstance().getConfig().set("MaxPulses", (Object)Integer.parseInt(args[1]));
            Main.getInstance().saveConfig();
            sender.sendMessage(Msg.PREFIX + Msg.NEW_VALUE_IN_CONFIG.toString().replace("$setting", "\"MaxPulses\"").replace("$value", args[1]));
        }
        catch (final NumberFormatException e) {
            sender.sendMessage(Msg.COMMAND_USE.toString().replace("$command", "setMaxPulses <number>"));
        }
    }
    
    static {
        ourInstance = new SetMaxPulses();
    }
}
