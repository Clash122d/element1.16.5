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

public class PPSSubCmd implements ViaSubCommand
{
    @Override
    public String name() {
        return "pps";
    }
    
    @Override
    public String description() {
        return "Shows the packets per second of online players.";
    }
    
    @Override
    public String usage() {
        return "pps";
    }
    
    @Override
    public boolean execute(final ViaCommandSender sender, final String[] args) {
        final Map<ProtocolVersion, Set<String>> playerVersions = new TreeMap<ProtocolVersion, Set<String>>(ProtocolVersion::compareTo);
        int totalPackets = 0;
        int clients = 0;
        long max = 0L;
        for (UserConnection p : Via.getManager().getConnectionManager().getConnections()) {
            final ProtocolVersion playerVersion = p.getProtocolInfo().protocolVersion();
            if (!playerVersions.containsKey(playerVersion)) {
                playerVersions.put(playerVersion, new HashSet<String>());
            }
            if (p.getPacketTracker().getPacketsPerSecond() > -1L) {
                playerVersions.get(playerVersion).add(p.getProtocolInfo().getUsername() + " (" + p.getPacketTracker().getPacketsPerSecond() + " PPS)");
                totalPackets += (int)p.getPacketTracker().getPacketsPerSecond();
                if (p.getPacketTracker().getPacketsPerSecond() > max) {
                    max = p.getPacketTracker().getPacketsPerSecond();
                }
                ++clients;
            }
        }
        this.sendMessage(sender, "&4Live Packets Per Second", new Object[0]);
        if (clients > 1) {
            this.sendMessage(sender, "&cAverage: &f" + totalPackets / clients, new Object[0]);
            this.sendMessage(sender, "&cHighest: &f" + max, new Object[0]);
        }
        if (clients == 0) {
            this.sendMessage(sender, "&cNo clients to display.", new Object[0]);
        }
        for (final Map.Entry<ProtocolVersion, Set<String>> entry : playerVersions.entrySet()) {
            this.sendMessage(sender, "&8[&6%s&8]: &b%s", entry.getKey().getName(), entry.getValue());
        }
        playerVersions.clear();
        return true;
    }
}
