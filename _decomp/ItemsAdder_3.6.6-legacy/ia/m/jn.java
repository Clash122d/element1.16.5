// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.craftbukkit.v1_19_R3.util.CraftChatMessage;
import net.minecraft.network.chat.SignedMessageBody$a;
import net.minecraft.network.chat.FilterMask;
import net.minecraft.network.chat.SignedMessageBody;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.network.chat.SignedMessageLink;
import dev.lone.LoneLibs.chat.Comp;
import net.minecraft.network.chat.PlayerChatMessage;
import lonelibs.net.kyori.adventure.text.Component;
import java.util.Optional;
import net.minecraft.network.chat.ChatModifier;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.IChatMutableComponent;
import net.minecraft.network.chat.contents.LiteralContents;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import net.minecraft.network.chat.IChatBaseComponent;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = jg.class, version = Version.v1_19_R3)
public class jn implements jg
{
    private static final IChatBaseComponent GG;
    
    @Override
    public void k(final Player player, final String s) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.b == null) {
            return;
        }
        handle.b.a((Packet)new ClientboundSetActionBarTextPacket((IChatBaseComponent)this.bP(s)));
    }
    
    @Override
    public void a(final Player player, final Object o) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.b == null) {
            return;
        }
        handle.b.a((Packet)new ClientboundSetActionBarTextPacket((IChatBaseComponent)o));
    }
    
    @Override
    public void aR(final Player player) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.b == null) {
            return;
        }
        handle.b.a((Packet)new ClientboundSetActionBarTextPacket(jn.GG));
    }
    
    @Override
    public Object bP(final String s) {
        return IChatMutableComponent.a((ComponentContents)new LiteralContents(s));
    }
    
    @Override
    public Object k(final String s, final int n) {
        return IChatMutableComponent.a((ComponentContents)new LiteralContents(s)).c(ChatModifier.a.a(n));
    }
    
    @Override
    public Optional e(final Object o) {
        throw new RuntimeException("1.19.2 only!");
    }
    
    @Override
    public Object a(final Object o, final Component component) {
        return ((PlayerChatMessage)o).a((IChatBaseComponent)Comp.componentToNms(component));
    }
    
    @Deprecated
    @Override
    public void a(final String s, final Component component, final Player player) {
        final EntityPlayer handle = ((CraftPlayer)player).getHandle();
        if (handle.b == null) {
            return;
        }
        handle.b.chat(s, new PlayerChatMessage(SignedMessageLink.a(player.getUniqueId()), (MessageSignature)null, SignedMessageBody.a(s), (IChatBaseComponent)null, FilterMask.c), false);
    }
    
    @Override
    public boolean a(final Object o, final String s) {
        return o instanceof IChatBaseComponent && ((IChatBaseComponent)o).getString().contains(s);
    }
    
    @Override
    public String f(final Object o) {
        return ((SignedMessageBody$a)o).a();
    }
    
    static {
        GG = CraftChatMessage.fromStringOrNull(" ");
    }
}
