// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.net.kyori.adventure.text.ComponentLike;
import lonelibs.net.kyori.adventure.text.TextComponent$Builder;
import org.bukkit.ChatColor;
import lonelibs.net.kyori.adventure.text.event.HoverEventSource;
import lonelibs.net.kyori.adventure.text.event.HoverEvent;
import lonelibs.net.kyori.adventure.text.TextReplacementConfig;
import org.apache.commons.lang.StringUtils;
import dev.lone.LoneLibs.p;
import lonelibs.net.kyori.adventure.text.Component;
import net.md_5.bungee.api.chat.BaseComponent;
import lonelibs.net.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer;
import dev.lone.LoneLibs.chat.Comp;
import com.comphenix.protocol.events.PacketContainer;

public class hH
{
    public static void a(final PacketContainer packetContainer, final boolean b, final String s) {
        packetContainer.getModifier().write(0, Comp.componentToNms(a(Comp.nmsToComponent(packetContainer.getModifier().read(0)), b, s)));
    }
    
    public static void b(final PacketContainer packetContainer, final boolean b, final String s) {
        packetContainer.getModifier().write(1, (Object)BungeeComponentSerializer.get().serialize(a(BungeeComponentSerializer.get().deserialize((BaseComponent[])packetContainer.getModifier().read(1)), b, s)));
    }
    
    public static Component g(final Component component) {
        return a(component, false, null);
    }
    
    public static Component a(final Component component, final p<Boolean> p2) {
        return a(component, false, null, p2);
    }
    
    public static boolean bF(final String s) {
        return StringUtils.countMatches(s, ":") > 1;
    }
    
    public static Component a(final Component component, final boolean b, final String s) {
        return a(component, b, s, (p<Boolean>)p.empty());
    }
    
    public static Component a(final Component component, final boolean b, final String s, final p<Boolean> p4) {
        return component.replaceText((TextReplacementConfig)TextReplacementConfig.builder().match(hF.Di).replacement(textComponent$Builder -> {
            p5.v = true;
            G.k().aT.am(textComponent$Builder.content());
            final aS as;
            if (as == null) {
                G.k().aT.ao(textComponent$Builder.content());
                final String s3;
                if (s3 != null) {
                    return textComponent$Builder.content(s3);
                }
                else {
                    return textComponent$Builder;
                }
            }
            else {
                if (b2 && s2 != null) {
                    textComponent$Builder.hoverEvent((HoverEventSource)HoverEvent.showText(Comp.text(s2.replace("{id}", as.cc).replace("{placeholder}", as.dl())).replaceText((TextReplacementConfig)TextReplacementConfig.builder().match("\\{font_image\\}").replacement(textComponent$Builder2 -> textComponent$Builder2.content(as2.r(false))).build())));
                }
                if (R.ey && hL.i(component2)) {
                    return textComponent$Builder.content(as.r(false));
                }
                else {
                    return textComponent$Builder.content(ChatColor.WHITE + as.r(false) + ChatColor.RESET);
                }
            }
        }).build());
    }
}
