// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.commands;

import java.util.Iterator;
import java.util.HashMap;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.command.CommandSender;
import me.jet315.antiafkpro.properties.Messages;
import me.jet315.antiafkpro.JetsAntiAFKPro;

public class TopTenCommand extends CommandExecutor
{
    private JetsAntiAFKPro instance;
    private Messages messages;
    
    public TopTenCommand(final JetsAntiAFKPro instance, final Messages messages) {
        this.instance = instance;
        this.messages = messages;
        this.setCommand("top");
        this.setPermission("jetsantiafkpro.players.top");
        this.setLength(1);
        this.setBoth();
        this.setUsage("/playtime top");
    }
    
    @Override
    public void execute(final CommandSender commandSender, final String[] array) {
        final HashMap<Integer, AFKPlayer> top100 = this.instance.getAntiAFKProAPI().getTop100();
        if (top100.size() == 0) {
            commandSender.sendMessage(this.messages.getUnableToLoadData());
            return;
        }
        int n = 0;
        for (final Integer n2 : top100.keySet()) {
            if (++n > 10) {
                return;
            }
            final AFKPlayer afkPlayer = top100.get(n2);
            final int[] playtime = afkPlayer.getPlaytime(false);
            commandSender.sendMessage(this.messages.getTop10Data().replaceAll("%NAME%", String.valueOf(afkPlayer.getOfflinePlayer().getName())).replaceAll("%NUMBER%", String.valueOf(n2)).replaceAll("%DAYS%", String.valueOf(playtime[0])).replaceAll("%HOURS%", String.valueOf(playtime[1])).replaceAll("%MINUTES%", String.valueOf(playtime[2])));
        }
    }
}
