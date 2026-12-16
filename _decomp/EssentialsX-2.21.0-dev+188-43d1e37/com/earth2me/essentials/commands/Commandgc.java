// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Chunk;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import org.bukkit.World;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.utils.DateUtil;
import java.lang.management.ManagementFactory;
import org.bukkit.ChatColor;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commandgc extends EssentialsCommand
{
    public Commandgc() {
        super("gc");
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        final double tps = this.ess.getTimer().getAverageTPS();
        ChatColor color;
        if (tps >= 18.0) {
            color = ChatColor.GREEN;
        }
        else if (tps >= 15.0) {
            color = ChatColor.YELLOW;
        }
        else {
            color = ChatColor.RED;
        }
        sender.sendTl("uptime", DateUtil.formatDateDiff(ManagementFactory.getRuntimeMXBean().getStartTime()));
        sender.sendTl("tps", "" + color + NumberUtil.formatDouble(tps));
        sender.sendTl("gcmax", Runtime.getRuntime().maxMemory() / 1024L / 1024L);
        sender.sendTl("gctotal", Runtime.getRuntime().totalMemory() / 1024L / 1024L);
        sender.sendTl("gcfree", Runtime.getRuntime().freeMemory() / 1024L / 1024L);
        final List<World> worlds = server.getWorlds();
        for (final World w : worlds) {
            String worldType = "World";
            switch (w.getEnvironment()) {
                case NETHER: {
                    worldType = "Nether";
                    break;
                }
                case THE_END: {
                    worldType = "The End";
                    break;
                }
            }
            int tileEntities = 0;
            try {
                for (final Chunk chunk : w.getLoadedChunks()) {
                    tileEntities += chunk.getTileEntities().length;
                }
            }
            catch (final ClassCastException ex) {
                this.ess.getLogger().log(Level.SEVERE, "Corrupted chunk data on world " + w, ex);
            }
            sender.sendTl("gcWorld", worldType, w.getName(), w.getLoadedChunks().length, w.getEntities().size(), tileEntities);
        }
    }
}
