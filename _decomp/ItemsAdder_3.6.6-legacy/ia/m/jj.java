// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.craftbukkit.v1_17_R1.util.CraftChatMessage;
import net.minecraft.network.chat.ChatModifier;
import net.minecraft.network.chat.ChatComponentText;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import net.minecraft.network.chat.IChatBaseComponent;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = jg.class, version = Version.v1_17_R1)
public class jj implements jg
{
    private static final IChatBaseComponent GC;
    
    @Override
    public void k(final Player player, final String s) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.b == null) {
            return;
        }
        handle.b.sendPacket((Packet)new ClientboundSetActionBarTextPacket((IChatBaseComponent)this.bP(s)));
    }
    
    @Override
    public void a(final Player player, final Object o) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.b == null) {
            return;
        }
        handle.b.sendPacket((Packet)new ClientboundSetActionBarTextPacket((IChatBaseComponent)o));
    }
    
    @Override
    public void aR(final Player player) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.b == null) {
            return;
        }
        handle.b.sendPacket((Packet)new ClientboundSetActionBarTextPacket(jj.GC));
    }
    
    @Override
    public Object bP(final String s) {
        return new ChatComponentText(s);
    }
    
    @Override
    public Object k(final String s, final int n) {
        return new ChatComponentText(s).c(ChatModifier.a.a(n));
    }
    
    @Override
    public boolean a(final Object o, final String s) {
        return o instanceof IChatBaseComponent && ((IChatBaseComponent)o).getString().contains(s);
    }
    
    static {
        GC = CraftChatMessage.fromStringOrNull(" ");
    }
}
