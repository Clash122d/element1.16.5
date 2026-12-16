// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.updater;

import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import it.emmerrei.mycommand.utilities.CenteredMessage;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.Main;
import java.util.logging.Logger;

public class SendUpdaterMessage
{
    static Logger log;
    
    static {
        SendUpdaterMessage.log = Logger.getLogger("Minecraft");
    }
    
    public static void Send() {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                SendUpdaterMessage.log.info("[MyCommand] found an update for MyCommand. Type /mycommand for more infos.");
                for (final Player p : Bukkit.getOnlinePlayers()) {
                    if (p.isOp()) {
                        p.sendMessage(CenteredMessage.returnCenteredMessage(p, "§3Your version of §bMyCommand §3doesn't match"));
                        p.sendMessage(CenteredMessage.returnCenteredMessage(p, "§3the latest version available on dev.bukkit.org"));
                        p.sendMessage(CenteredMessage.returnCenteredMessage(p, "§3Are you up to date? §b/mycommand §3for more info."));
                    }
                }
            }
        }, 200L);
    }
}
