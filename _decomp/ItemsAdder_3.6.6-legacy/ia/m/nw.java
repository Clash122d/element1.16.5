// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import net.minecraft.resources.MinecraftKey;
import java.util.ArrayList;
import net.minecraft.network.protocol.game.PacketPlayOutRecipes;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;

class nW extends PacketAdapter
{
    final /* synthetic */ nU Nj;
    
    nW(final nU nj, final Plugin plugin, final ListenerPriority listenerPriority, final PacketType... array) {
        this.Nj = nj;
        super(plugin, listenerPriority, array);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        final PacketPlayOutRecipes packetPlayOutRecipes = (PacketPlayOutRecipes)packetEvent.getPacket().getHandle();
        final ArrayList list = new ArrayList();
        final ArrayList list2 = new ArrayList();
        for (final MinecraftKey minecraftKey : packetPlayOutRecipes.b()) {
            if (!minecraftKey.getNamespace().startsWith(nH.Mx)) {
                list.add(minecraftKey);
            }
        }
        for (final MinecraftKey minecraftKey2 : packetPlayOutRecipes.c()) {
            if (!minecraftKey2.getNamespace().startsWith(nH.Mx)) {
                list2.add(minecraftKey2);
            }
        }
        packetEvent.getPacket().getModifier().write(1, (Object)list);
        packetEvent.getPacket().getModifier().write(2, (Object)list2);
    }
}
