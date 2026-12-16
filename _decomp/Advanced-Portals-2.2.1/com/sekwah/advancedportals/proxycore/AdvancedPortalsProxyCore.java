// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.proxycore;

import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataInput;
import com.sekwah.advancedportals.core.network.ProxyTransferDestiPacket;
import com.sekwah.advancedportals.core.network.ProxyCommandPacket;
import com.sekwah.advancedportals.core.network.ProxyTransferPacket;
import com.sekwah.advancedportals.shadowed.guava.io.ByteStreams;
import com.sekwah.advancedportals.core.network.ServerDestiPacket;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyPlayerContainer;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyServerContainer;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyJoinData;
import java.util.HashMap;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyContainer;
import com.sekwah.advancedportals.core.util.InfoLogger;

public class AdvancedPortalsProxyCore
{
    private final InfoLogger logger;
    private final ProxyContainer proxyContainer;
    public HashMap<String, ProxyJoinData> playerJoinMap;
    
    public AdvancedPortalsProxyCore(final InfoLogger logger, final ProxyContainer proxyContainer) {
        this.playerJoinMap = new HashMap<String, ProxyJoinData>();
        this.logger = logger;
        this.proxyContainer = proxyContainer;
    }
    
    public void onEnable() {
        this.logger.info(Lang.convertColors("&aSuccessfully enabled!"));
    }
    
    public void onDisable() {
        this.logger.info(Lang.convertColors("&cDisabling plugin!"));
    }
    
    public void onServerConnect(final ProxyServerContainer server, final ProxyPlayerContainer player) {
        if (this.playerJoinMap.containsKey(player.getUUID())) {
            final ProxyJoinData joinData = this.playerJoinMap.get(player.getUUID());
            if (joinData.isExpired()) {
                return;
            }
            player.sendServerPluginMessage(new ServerDestiPacket(joinData.destination).encode());
            this.playerJoinMap.remove(player.getUUID());
        }
    }
    
    public void onPlayerDisconnect(final ProxyPlayerContainer player) {
        this.playerJoinMap.remove(player.getUUID());
    }
    
    public void incomingMessage(final ProxyPlayerContainer player, final byte[] message) {
        final ByteArrayDataInput buffer = ByteStreams.newDataInput(message);
        final String utf;
        final String messageType = utf = buffer.readUTF();
        switch (utf) {
            case "proxy:transfer": {
                final ProxyTransferPacket transferPacket = ProxyTransferPacket.decode(buffer);
                this.logger.info("Transfer request for " + player.getName() + " to " + transferPacket.getServerName());
                this.proxyContainer.transferPlayer(player, transferPacket.getServerName());
                break;
            }
            case "proxy:command": {
                final ProxyCommandPacket commandPacket = ProxyCommandPacket.decode(buffer);
                this.logger.info("Command request for " + player.getName() + " to run /" + commandPacket.getCommand());
                this.proxyContainer.invokeCommand(player, commandPacket.getCommand());
                break;
            }
            case "proxy:transfer_desti": {
                final ProxyTransferDestiPacket transferDestiPacket = ProxyTransferDestiPacket.decode(buffer);
                this.proxyContainer.transferPlayer(player, transferDestiPacket.getServerName());
                this.playerJoinMap.put(player.getUUID(), new ProxyJoinData(transferDestiPacket.getDestination(), transferDestiPacket.getServerName()));
                break;
            }
            default: {
                this.logger.info("Unknown message type: " + messageType);
                break;
            }
        }
    }
}
