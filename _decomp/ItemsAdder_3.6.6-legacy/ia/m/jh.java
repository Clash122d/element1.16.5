// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.craftbukkit.v1_15_R1.util.CraftChatMessage;
import net.minecraft.server.v1_15_R1.ChatComponentText;
import net.minecraft.server.v1_15_R1.EntityPlayer;
import net.minecraft.server.v1_15_R1.Packet;
import net.minecraft.server.v1_15_R1.PacketPlayOutTitle;
import net.minecraft.server.v1_15_R1.PacketPlayOutTitle$EnumTitleAction;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_15_R1.IChatBaseComponent;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = jg.class, version = Version.v1_15_R1)
public class jh implements jg
{
    private static final IChatBaseComponent GA;
    
    @Override
    public void k(final Player player, final String s) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.playerConnection == null) {
            return;
        }
        handle.playerConnection.sendPacket((Packet)new PacketPlayOutTitle(PacketPlayOutTitle$EnumTitleAction.ACTIONBAR, (IChatBaseComponent)this.bP(s), -1, -1, -1));
    }
    
    @Override
    public void a(final Player player, final Object o) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.playerConnection == null) {
            return;
        }
        handle.playerConnection.sendPacket((Packet)new PacketPlayOutTitle(PacketPlayOutTitle$EnumTitleAction.ACTIONBAR, (IChatBaseComponent)o, -1, -1, -1));
    }
    
    @Override
    public void aR(final Player player) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.playerConnection == null) {
            return;
        }
        handle.playerConnection.sendPacket((Packet)new PacketPlayOutTitle(PacketPlayOutTitle$EnumTitleAction.ACTIONBAR, jh.GA, -1, -1, -1));
    }
    
    @Override
    public Object bP(final String s) {
        return new ChatComponentText(s);
    }
    
    @Override
    public Object k(final String s, final int n) {
        return new ChatComponentText(s);
    }
    
    static {
        GA = CraftChatMessage.fromStringOrNull(" ");
    }
}
