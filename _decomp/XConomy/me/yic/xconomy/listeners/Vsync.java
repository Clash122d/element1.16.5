// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.listeners;

import com.velocitypowered.api.event.Subscribe;
import java.util.Iterator;
import java.util.Optional;
import java.io.IOException;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import me.yic.xconomy.info.SyncType;
import me.yic.xconomy.data.syncdata.SyncMessage;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import com.velocitypowered.api.proxy.ServerConnection;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;
import me.yic.xconomy.XConomyVelocity;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.event.connection.PluginMessageEvent;

public class Vsync
{
    @Subscribe
    public void on(final PluginMessageEvent event) {
        if (event.getSource() instanceof Player) {
            return;
        }
        if (!event.getIdentifier().getId().equals(XConomyVelocity.acb.getId())) {
            return;
        }
        final ByteArrayInputStream input = new ByteArrayInputStream(event.getData());
        try {
            final ObjectInputStream ios = new ObjectInputStream(input);
            final ServerConnection senderServer = (ServerConnection)event.getSource();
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
            if (!sv.equals(XConomyVelocity.syncversion)) {
                XConomyVelocity.getInstance().logger.warn("§cReceived data from " + svv + ", §cunable to synchronize, Current plugin version §f" + XConomyVelocity.syncversion);
                return;
            }
            final Object ob = ios.readObject();
            if (ob instanceof SyncMessage) {
                final SyncMessage sd = (SyncMessage)ob;
                if (sd.getSyncType().equals(SyncType.MESSAGE)) {
                    final Optional<Player> p = XConomyVelocity.getInstance().server.getPlayer(sd.getUniqueId());
                    if (!p.isPresent()) {
                        return;
                    }
                }
                else if (sd.getSyncType().equals(SyncType.MESSAGE_SEMI)) {
                    final Optional<Player> p = XConomyVelocity.getInstance().server.getPlayer(sd.getName());
                    if (!p.isPresent()) {
                        return;
                    }
                    sd.setRUniqueId(p.get().getUniqueId());
                }
            }
            oos.writeObject(ob);
            oos.flush();
            for (final RegisteredServer s : XConomyVelocity.getInstance().server.getAllServers()) {
                if (!s.equals((Object)senderServer.getServer()) && s.getPlayersConnected().size() > 0) {
                    XConomyVelocity.getInstance().server.getScheduler().buildTask((Object)XConomyVelocity.getInstance(), () -> SendMessTaskB(s, output)).schedule();
                }
            }
        }
        catch (final IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    public static void SendMessTaskB(final RegisteredServer s, final ByteArrayOutputStream stream) {
        s.sendPluginMessage(XConomyVelocity.aca, stream.toByteArray());
    }
}
