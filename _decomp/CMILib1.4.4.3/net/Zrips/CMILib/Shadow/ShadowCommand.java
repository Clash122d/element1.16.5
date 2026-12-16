// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Shadow;

import net.Zrips.CMILib.commands.CommandsHandler;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.HashMap;

public class ShadowCommand
{
    public static String prefix;
    private static HashMap<UUID, ShadowCommand> shadowCommand;
    HashMap<String, ShadowCommandInfo> map;
    
    public static String addShadowCmd(final Player player, final String cmd, final Boolean infinite, final ShadowCommandType type) {
        String id = String.valueOf(new Random().nextInt(Integer.MAX_VALUE)) + (infinite ? "i" : "");
        final ShadowCommand shadow = ShadowCommand.shadowCommand.getOrDefault(player.getUniqueId(), new ShadowCommand());
        id = shadow.add(id, cmd, type);
        ShadowCommand.shadowCommand.put(player.getUniqueId(), shadow);
        return id;
    }
    
    public static ShadowCommandInfo getShadowCommand(final Player player, final String id) {
        final ShadowCommand shadow = ShadowCommand.shadowCommand.get(player.getUniqueId());
        if (shadow == null) {
            return null;
        }
        return shadow.get(id);
    }
    
    public ShadowCommand() {
        this.map = new HashMap<String, ShadowCommandInfo>();
    }
    
    public String add(String id, final String consoleCommand, final ShadowCommandType type) {
        final ShadowCommandInfo cmd = new ShadowCommandInfo(type, consoleCommand);
        if (!id.contains("!")) {
            for (final Map.Entry<String, ShadowCommandInfo> one : this.map.entrySet()) {
                if (!one.getValue().getCmd().equals(consoleCommand)) {
                    continue;
                }
                id = one.getKey();
            }
        }
        this.map.put(id, cmd);
        return id;
    }
    
    public ShadowCommandInfo get(final String id) {
        final ShadowCommandInfo cmd = this.map.get(id);
        if (cmd != null && !id.endsWith("i")) {
            return this.map.remove(id);
        }
        return cmd;
    }
    
    static {
        ShadowCommand.prefix = CommandsHandler.getLabel();
        ShadowCommand.shadowCommand = new HashMap<UUID, ShadowCommand>();
    }
}
