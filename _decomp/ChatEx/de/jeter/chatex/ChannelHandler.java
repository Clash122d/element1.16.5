// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex;

import ru.elementcraft.commons.__libraries__.com.google.common.io.ByteArrayDataOutput;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.__libraries__.com.google.common.io.ByteArrayDataInput;
import de.jeter.chatex.utils.Config;
import java.util.concurrent.TimeUnit;
import java.io.IOException;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.com.google.common.io.ByteStreams;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class ChannelHandler implements PluginMessageListener
{
    private static ChannelHandler INSTANCE;
    
    public void onPluginMessageReceived(final String channel, final Player player, final byte[] message) {
        if (!channel.equals("BungeeCord")) {
            return;
        }
        final ByteArrayDataInput in = ByteStreams.newDataInput(message);
        final String subChannel = in.readUTF();
        if (subChannel.equals("ChatEx")) {
            final short len = in.readShort();
            final byte[] msgbytes = new byte[len];
            in.readFully(msgbytes);
            final DataInputStream msgin = new DataInputStream(new ByteArrayInputStream(msgbytes));
            long millis = 0L;
            String msg;
            try {
                millis = msgin.readLong();
                msg = msgin.readUTF();
            }
            catch (final IOException ex) {
                ex.printStackTrace();
                msg = "null";
            }
            if (System.currentTimeMillis() - millis < TimeUnit.SECONDS.toMillis(Config.CROSS_SERVER_TIMEOUT.getInt())) {
                ChatEx.getInstance().getServer().broadcastMessage(msg);
            }
        }
    }
    
    public static ChannelHandler getInstance() {
        return ChannelHandler.INSTANCE;
    }
    
    public static void load() {
        if (Config.BUNGEECORD.getBoolean()) {
            ChannelHandler.INSTANCE = new ChannelHandler();
            ChatEx.getInstance().getServer().getMessenger().registerOutgoingPluginChannel((Plugin)ChatEx.getInstance(), "BungeeCord");
            ChatEx.getInstance().getServer().getMessenger().registerIncomingPluginChannel((Plugin)ChatEx.getInstance(), "BungeeCord", (PluginMessageListener)ChannelHandler.INSTANCE);
        }
    }
    
    public void sendMessage(final Player p, final String message) {
        if (Config.BUNGEECORD.getBoolean()) {
            final ByteArrayDataOutput out = ByteStreams.newDataOutput();
            out.writeUTF("Forward");
            out.writeUTF("ALL");
            out.writeUTF("ChatEx");
            final ByteArrayOutputStream msgbytes = new ByteArrayOutputStream();
            final DataOutputStream msgout = new DataOutputStream(msgbytes);
            try {
                msgout.writeLong(System.currentTimeMillis());
                msgout.writeUTF(message);
            }
            catch (final IOException exception) {
                exception.printStackTrace();
            }
            out.writeShort(msgbytes.toByteArray().length);
            out.write(msgbytes.toByteArray());
            p.sendPluginMessage((Plugin)ChatEx.getInstance(), "BungeeCord", out.toByteArray());
        }
    }
}
