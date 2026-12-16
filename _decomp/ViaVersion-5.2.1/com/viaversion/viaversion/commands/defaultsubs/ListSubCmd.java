// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.commands.defaultsubs;

import java.util.Iterator;
import java.util.Map;
import java.util.HashSet;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.Via;
import java.util.Set;
import java.util.TreeMap;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.command.ViaSubCommand;

public class ListSubCmd implements ViaSubCommand
{
    @Override
    public String name() {
        return "list";
    }
    
    @Override
    public String description() {
        return "Shows lists of the versions from logged in players.";
    }
    
    @Override
    public String usage() {
        return "list";
    }
    
    @Override
    public boolean execute(final ViaCommandSender sender, final String[] args) {
        final Map<ProtocolVersion, Set<String>> playerVersions = new TreeMap<ProtocolVersion, Set<String>>(ProtocolVersion::compareTo);
        for (final UserConnection p : Via.getManager().getConnectionManager().getConnections()) {
            final ProtocolVersion version = p.getProtocolInfo().protocolVersion();
            playerVersions.computeIfAbsent(version, s -> new HashSet()).add(p.getProtocolInfo().getUsername());
        }
        for (final Map.Entry<ProtocolVersion, Set<String>> entry : playerVersions.entrySet()) {
            this.sendMessage(sender, "&8[&6%s&8] (&7%d&8): &b%s", entry.getKey().getName(), entry.getValue().size(), entry.getValue());
        }
        playerVersions.clear();
        return true;
    }
}
