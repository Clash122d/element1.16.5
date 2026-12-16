// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.player;

import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.entity.Player;
import java.util.WeakHashMap;

public class WindowIdCatcher
{
    static WeakHashMap<Player, Integer> windowIDs;
    static boolean loaded;
    
    public static void load() {
        if (WindowIdCatcher.loaded) {
            return;
        }
        WindowIdCatcher.loaded = true;
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(ProtocolLibrary.getPlugin(), new PacketType[] { PacketType.Play.Server.OPEN_WINDOW }) {
            public void onPacketSending(final PacketEvent event) {
                WindowIdCatcher.windowIDs.put(event.getPlayer(), (Integer)event.getPacket().getIntegers().read(0));
            }
        });
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(ProtocolLibrary.getPlugin(), new PacketType[] { PacketType.Play.Client.CLOSE_WINDOW }) {
            public void onPacketReceiving(final PacketEvent event) {
                WindowIdCatcher.windowIDs.put(event.getPlayer(), 0);
            }
        });
    }
    
    public static int getWindowID(final Player player) {
        return WindowIdCatcher.windowIDs.getOrDefault(player, 0);
    }
    
    static {
        WindowIdCatcher.windowIDs = new WeakHashMap<Player, Integer>();
        WindowIdCatcher.loaded = false;
    }
}
