// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.listeners;

import net.md_5.bungee.event.EventHandler;
import java.util.Iterator;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import java.io.IOException;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.ProxyServer;
import me.yic.xconomy.info.SyncType;
import me.yic.xconomy.data.syncdata.SyncMessage;
import me.yic.xconomy.XConomyBungee;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.plugin.Listener;

public class BCsync implements Listener
{
    @EventHandler
    public void on(final PluginMessageEvent event) {
        if (!(event.getSender() instanceof Server)) {
            return;
        }
        if (!event.getTag().equalsIgnoreCase("xconomy:acb")) {
            return;
        }
        final ByteArrayInputStream input = new ByteArrayInputStream(event.getData());
        try {
            final ObjectInputStream ios = new ObjectInputStream(input);
            final Server senderServer = (Server)event.getSender();
            final ByteArrayOutputStream output = new ByteArrayOutputStream();
            final ObjectOutputStream oos = new ObjectOutputStream(output);
            final String sv = ios.readUTF();
            oos.writeUTF(sv);
            String svv = sv;
            if (svv.contains(".")) {
                svv = "versions §f" + svv;
            }
            else {
                svv = "§fold versions";
            }
            if (!sv.equals(XConomyBungee.syncversion)) {
                XConomyBungee.getInstance().getLogger().warning("§cReceived data from " + svv + ", §cunable to synchronize, Current plugin version §f" + XConomyBungee.syncversion);
                return;
            }
            final Object ob = ios.readObject();
            if (ob instanceof SyncMessage) {
                final SyncMessage sd = (SyncMessage)ob;
                if (sd.getSyncType().equals(SyncType.MESSAGE)) {
                    final ProxiedPlayer p = ProxyServer.getInstance().getPlayer(sd.getUniqueId());
                    if (p == null) {
                        return;
                    }
                }
                else if (sd.getSyncType().equals(SyncType.MESSAGE_SEMI)) {
                    final ProxiedPlayer p = ProxyServer.getInstance().getPlayer(sd.getName());
                    if (p == null) {
                        return;
                    }
                    sd.setRUniqueId(p.getUniqueId());
                }
            }
            oos.writeObject(ob);
            oos.flush();
            for (final ServerInfo s : ProxyServer.getInstance().getServers().values()) {
                if (!s.getName().equals(senderServer.getInfo().getName()) && s.getPlayers().size() > 0) {
                    ProxyServer.getInstance().getScheduler().runAsync((Plugin)XConomyBungee.getInstance(), () -> SendMessTaskB(s, output));
                }
            }
        }
        catch (final IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    public static void SendMessTaskB(final ServerInfo s, final ByteArrayOutputStream stream) {
        s.sendData("xconomy:aca", stream.toByteArray());
    }
}
