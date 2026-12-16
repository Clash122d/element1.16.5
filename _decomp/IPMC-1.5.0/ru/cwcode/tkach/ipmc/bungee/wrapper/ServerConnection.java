// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.bungee.wrapper;

import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;

public final class ServerConnection
{
    private final Server server;
    private final ProxiedPlayer player;
    
    public Server getServer() {
        return this.server;
    }
    
    public ProxiedPlayer getPlayer() {
        return this.player;
    }
    
    public ServerConnection(final Server server, final ProxiedPlayer player) {
        this.server = server;
        this.player = player;
    }
}
