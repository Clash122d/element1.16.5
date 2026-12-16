// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TextComponent$Builder;
import org.bukkit.ChatColor;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.TextReplacementConfig;
import org.bukkit.permissions.Permissible;
import net.kyori.adventure.text.Component;
import com.comphenix.protocol.events.PacketEvent;

public class hI
{
    public static void a(final int n, final PacketEvent packetEvent, final boolean b, final String s) {
        final Object safely = packetEvent.getPacket().getModifier().readSafely(n);
        if (safely == null) {
            return;
        }
        packetEvent.getPacket().getModifier().write(n, (Object)a((Component)safely, b, s));
    }
    
    public static Component a(final Component component) {
        return a(component, false, null);
    }
    
    public static Component a(final Component component, final boolean b, final String s) {
        return a(null, component, b, s);
    }
    
    public static Component a(final Permissible permissible, final Component component, final boolean b, final String s) {
        return component.replaceText((TextReplacementConfig)TextReplacementConfig.builder().match(hF.Di).replacement(textComponent$Builder -> {
            G.k().aT.am(textComponent$Builder.content());
            final aS as;
            if (as != null && permissible2 != null && !permissible2.hasPermission(as.dk())) {
                return textComponent$Builder;
            }
            else if (as == null) {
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
                    textComponent$Builder.hoverEvent((HoverEventSource)HoverEvent.showText(Component.text(s2.replace("{id}", as.cc).replace("{placeholder}", as.dl())).replaceText((TextReplacementConfig)TextReplacementConfig.builder().match("\\{font_image\\}").replacement(textComponent$Builder2 -> textComponent$Builder2.content(as2.r(false))).build())));
                }
                return textComponent$Builder.content(ChatColor.WHITE + as.r(false) + ChatColor.RESET);
            }
        }).build());
    }
}
