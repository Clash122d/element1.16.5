// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.craftbukkit.v1_15_R1.util.CraftMagicNumbers;
import org.bukkit.Material;
import dev.lone.LoneLibs.chat.Comp;
import lonelibs.net.kyori.adventure.text.Component;
import net.minecraft.server.v1_15_R1.EntityPlayer;
import net.minecraft.server.v1_15_R1.Packet;
import net.minecraft.server.v1_15_R1.IChatBaseComponent;
import net.minecraft.server.v1_15_R1.PacketPlayOutOpenWindow;
import net.minecraft.server.v1_15_R1.ChatMessage;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = lV.class, version = Version.v1_15_R1)
public class lX implements lV
{
    @Override
    public void l(final Player player, final String s) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        handle.playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(handle.activeContainer.windowId, handle.activeContainer.getType(), (IChatBaseComponent)new ChatMessage(s, new Object[0])));
        player.updateInventory();
    }
    
    @Override
    public void b(final Player player, final Component component) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        handle.playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(handle.activeContainer.windowId, handle.activeContainer.getType(), (IChatBaseComponent)Comp.componentToNms(component)));
        player.updateInventory();
    }
    
    @Override
    public int aX(final Player player) {
        return ((CraftPlayer)player).getHandle().activeContainer.windowId;
    }
    
    @Override
    public String E(final Material material) {
        return CraftMagicNumbers.getItem(material).getName();
    }
}
