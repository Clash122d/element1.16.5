// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketListener;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.PacketType$Play$Client;
import com.comphenix.protocol.PacketType;
import dev.lone.itemsadder.Main;
import com.comphenix.protocol.ProtocolLibrary;

public class iC
{
    public static void init() {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new iD((Plugin)Main.iU(), new PacketType[] { PacketType$Play$Client.BLOCK_DIG }));
    }
}
