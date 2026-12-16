// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import net.minecraft.server.v1_15_R1.MinecraftKey;
import java.util.ArrayList;
import java.util.List;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;

class nO extends PacketAdapter
{
    final /* synthetic */ nM MY;
    
    nO(final nM my, final Plugin plugin, final ListenerPriority listenerPriority, final PacketType... array) {
        this.MY = my;
        super(plugin, listenerPriority, array);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        final List list = (List)packetEvent.getPacket().getModifier().readSafely(1);
        final List list2 = (List)packetEvent.getPacket().getModifier().readSafely(2);
        final ArrayList list3 = new ArrayList();
        final ArrayList list4 = new ArrayList();
        for (final MinecraftKey minecraftKey : list) {
            if (!minecraftKey.getNamespace().startsWith(nH.Mx)) {
                list3.add(minecraftKey);
            }
        }
        for (final MinecraftKey minecraftKey2 : list2) {
            if (!minecraftKey2.getNamespace().startsWith(nH.Mx)) {
                list4.add(minecraftKey2);
            }
        }
        packetEvent.getPacket().getModifier().write(1, (Object)list3);
        packetEvent.getPacket().getModifier().write(2, (Object)list4);
    }
}
