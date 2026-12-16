// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.commands.defaultsubs;

import java.util.ArrayList;
import java.util.List;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import java.util.Iterator;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.command.ViaSubCommand;

public class PlayerSubCmd implements ViaSubCommand
{
    @Override
    public String name() {
        return "player";
    }
    
    @Override
    public String description() {
        return "Shows connection information about one or all players.";
    }
    
    @Override
    public String usage() {
        return "player <name|*>";
    }
    
    @Override
    public boolean execute(final ViaCommandSender sender, final String[] args) {
        if (args.length == 0) {
            return false;
        }
        for (UserConnection connection : Via.getManager().getConnectionManager().getConnections()) {
            final ProtocolInfo info = connection.getProtocolInfo();
            if (args[0].equalsIgnoreCase(info.getUsername()) || args[0].equals("*")) {
                this.sendMessage(sender, "&7[&6" + info.getUsername() + "&7] UUID: &2" + info.getUuid() + " &7Client-Protocol: &2" + info.protocolVersion().getName() + " &7Server-Protocol: &2" + info.serverProtocolVersion().getName(), new Object[0]);
            }
        }
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final ViaCommandSender sender, final String[] args) {
        if (args.length == 1) {
            final String input = args[0].toLowerCase();
            final List<String> matches = new ArrayList<String>();
            for (final UserConnection connection : Via.getManager().getConnectionManager().getConnections()) {
                final String name = connection.getProtocolInfo().getUsername();
                if (input.isEmpty() || name.toLowerCase().startsWith(input)) {
                    matches.add(name);
                }
            }
            matches.add("*");
            return matches;
        }
        return super.onTabComplete(sender, args);
    }
}
