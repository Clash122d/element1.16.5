// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.commands;

import org.bukkit.configuration.file.FileConfiguration;
import com.trafalcraft.antiRedstoneClock.util.Msg;
import com.trafalcraft.antiRedstoneClock.Main;
import org.bukkit.command.CommandSender;

public class AutoRemoveDetectedClock
{
    private static final AutoRemoveDetectedClock ourInstance;
    
    public static AutoRemoveDetectedClock getInstance() {
        return AutoRemoveDetectedClock.ourInstance;
    }
    
    private AutoRemoveDetectedClock() {
    }
    
    public void performCMD(final CommandSender sender, final String... args) {
        final FileConfiguration config = Main.getInstance().getConfig();
        if (args.length == 1) {
            this.changeValueAndSendMessage(sender, config, !config.getBoolean("AutomaticallyBreakDetectedClock"));
        }
        else if (args[1].equalsIgnoreCase("true")) {
            this.changeValueAndSendMessage(sender, config, true);
        }
        else if (!args[1].equalsIgnoreCase("false")) {
            sender.sendMessage(Msg.COMMAND_USE.toString().replace("$command", "AutomaticallyBreakDetectedClock <true/false>"));
        }
    }
    
    private void changeValueAndSendMessage(final CommandSender sender, final FileConfiguration config, final boolean newValue) {
        config.set("AutomaticallyBreakDetectedClock", (Object)newValue);
        Main.getInstance().saveConfig();
        sender.sendMessage(Msg.PREFIX + Msg.NEW_VALUE_IN_CONFIG.toString().replace("$setting", "\"AutomaticallyBreakDetectedClock\"").replace("$value", String.valueOf(newValue)));
    }
    
    static {
        ourInstance = new AutoRemoveDetectedClock();
    }
}
