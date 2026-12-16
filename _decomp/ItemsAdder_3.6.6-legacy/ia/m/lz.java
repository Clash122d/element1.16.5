// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.craftbukkit.v1_17_R1.util.CraftMagicNumbers;
import org.bukkit.Material;
import dev.lone.LoneLibs.chat.Comp;
import lonelibs.net.kyori.adventure.text.Component;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import net.minecraft.network.chat.ChatMessage;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = lV.class, version = Version.v1_17_R1)
public class lZ implements lV
{
    @Override
    public void l(final Player player, final String s) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        handle.b.sendPacket((Packet)new PacketPlayOutOpenWindow(handle.bV.j, handle.bV.getType(), (IChatBaseComponent)new ChatMessage(s)));
        player.updateInventory();
    }
    
    @Override
    public void b(final Player player, final Component component) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        handle.b.sendPacket((Packet)new PacketPlayOutOpenWindow(handle.bV.j, handle.bV.getType(), (IChatBaseComponent)Comp.componentToNms(component)));
        player.updateInventory();
    }
    
    @Override
    public int aX(final Player player) {
        return ((CraftPlayer)player).getHandle().bV.j;
    }
    
    @Override
    public String E(final Material material) {
        return CraftMagicNumbers.getItem(material).getName();
    }
}
