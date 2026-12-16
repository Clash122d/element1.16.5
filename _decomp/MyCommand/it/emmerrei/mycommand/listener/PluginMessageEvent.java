// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.EOFException;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.logging.Logger;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class PluginMessageEvent implements PluginMessageListener
{
    public static PluginMessageEvent instance;
    Logger log;
    public static HashMap<String, Integer> LatestPlayerCount;
    public static HashMap<String, String[]> LatestPlayerList;
    public static HashMap<String, HashMap<String, String>> ServerRequestedPlaceHolders;
    
    static {
        PluginMessageEvent.LatestPlayerCount = new HashMap<String, Integer>();
        PluginMessageEvent.LatestPlayerList = new HashMap<String, String[]>();
        PluginMessageEvent.ServerRequestedPlaceHolders = new HashMap<String, HashMap<String, String>>();
    }
    
    public PluginMessageEvent() {
        this.log = Logger.getLogger("Minecraft");
    }
    
    public static void access() {
        final PluginMessageEvent pme = new PluginMessageEvent();
        pme.Register();
    }
    
    public void Register() {
        PluginMessageEvent.instance = this;
    }
    
    public void onPluginMessageReceived(final String channel, final Player player, final byte[] message) {
        if (!channel.equals("BungeeCord")) {
            return;
        }
        final DataInputStream in = new DataInputStream(new ByteArrayInputStream(message));
        try {
            final String subchannel = in.readUTF();
            if (subchannel.equals("PlayerCount")) {
                final String server = in.readUTF();
                final int playercount = in.readInt();
                PluginMessageEvent.LatestPlayerCount.put(server, playercount);
            }
            else if (subchannel.equals("PlayerList")) {
                final String server = in.readUTF();
                final String[] playerList = in.readUTF().split(", ");
                PluginMessageEvent.LatestPlayerList.put(server, playerList);
            }
            else if (subchannel.equals("MyCommandChannel")) {
                final String bungeedata = in.readUTF();
                final String server_name = bungeedata.split("<split>")[0];
                final String placeholder_name = bungeedata.split("<split>")[1];
                final String content = bungeedata.split("<split>")[2];
                if (PluginMessageEvent.ServerRequestedPlaceHolders.containsKey(server_name)) {
                    PluginMessageEvent.ServerRequestedPlaceHolders.get(server_name).put(placeholder_name, content);
                }
                else {
                    final HashMap<String, String> data = new HashMap<String, String>();
                    data.put(placeholder_name, content);
                    PluginMessageEvent.ServerRequestedPlaceHolders.put(server_name, data);
                }
            }
        }
        catch (final EOFException ex) {}
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void send(final Player p, final String command_to_send) {
        this.sendToBungeeCord(p, "mycommand", command_to_send);
    }
    
    public void sendToBungeeCord(final Player p, final String channel, final String sub) {
        final ByteArrayOutputStream b = new ByteArrayOutputStream();
        final DataOutputStream out = new DataOutputStream(b);
        try {
            out.writeUTF(channel);
            out.writeUTF(sub);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        if (!Main.instance.getServer().getListeningPluginChannels().contains("BungeeCord")) {
            Main.instance.getServer().getListeningPluginChannels().add("BungeeCord");
        }
        if (p == null) {
            Main.instance.getServer().sendPluginMessage((Plugin)Main.instance, "BungeeCord", b.toByteArray());
        }
        else {
            p.sendPluginMessage((Plugin)Main.instance, "BungeeCord", b.toByteArray());
        }
    }
}
