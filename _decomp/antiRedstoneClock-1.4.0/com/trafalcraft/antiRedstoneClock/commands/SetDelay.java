// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.commands;

import com.trafalcraft.antiRedstoneClock.util.Msg;
import com.trafalcraft.antiRedstoneClock.Main;
import org.bukkit.command.CommandSender;

public class SetDelay
{
    private static final SetDelay ourInstance;
    
    public static SetDelay getInstance() {
        return SetDelay.ourInstance;
    }
    
    private SetDelay() {
    }
    
    public void performCMD(final CommandSender sender, final String... args) {
        try {
            Main.getInstance().getConfig().set("Delay", (Object)Integer.parseInt(args[1]));
            Main.getInstance().saveConfig();
            sender.sendMessage(Msg.PREFIX + Msg.NEW_VALUE_IN_CONFIG.toString().replace("$setting", "\"Delay\"").replace("$value", args[1]));
        }
        catch (final NumberFormatException e) {
            sender.sendMessage(Msg.COMMAND_USE.toString().replace("$command", "SetDelay <number>"));
        }
    }
    
    static {
        ourInstance = new SetDelay();
    }
}
