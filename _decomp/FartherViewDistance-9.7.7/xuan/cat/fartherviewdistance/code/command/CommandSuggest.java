// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.command;

import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import xuan.cat.fartherviewdistance.code.data.ConfigData;
import xuan.cat.fartherviewdistance.code.ChunkServer;
import org.bukkit.command.TabCompleter;

public final class CommandSuggest implements TabCompleter
{
    private final ChunkServer chunkServer;
    private final ConfigData configData;
    
    public CommandSuggest(final ChunkServer chunkServer, final ConfigData configData) {
        this.chunkServer = chunkServer;
        this.configData = configData;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String s, final String[] parameters) {
        if (!sender.hasPermission("command.viewdistance")) {
            return new ArrayList<String>();
        }
        final List<String> list = new ArrayList<String>();
        Label_0511: {
            if (parameters.length == 1) {
                list.add("start");
                list.add("stop");
                list.add("reload");
                list.add("report");
                list.add("permissionCheck");
                list.add("debug");
            }
            else if (parameters.length == 2) {
                final String s2 = parameters[0];
                switch (s2) {
                    case "report": {
                        list.add("server");
                        list.add("thread");
                        list.add("world");
                        list.add("player");
                        break;
                    }
                    case "permissionCheck": {
                        Bukkit.getOnlinePlayers().forEach(player -> list.add(player.getName()));
                        break;
                    }
                    case "debug": {
                        list.add("view");
                        break;
                    }
                }
            }
            else if (parameters.length == 3) {
                final String s3 = parameters[0];
                switch (s3) {
                    case "report": {}
                    case "debug": {
                        final String s4 = parameters[1];
                        switch (s4) {
                            case "view": {
                                Bukkit.getOnlinePlayers().forEach(player -> list.add(player.getName()));
                                break Label_0511;
                            }
                        }
                        break;
                    }
                }
            }
        }
        return list;
    }
}
