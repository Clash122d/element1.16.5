// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.net.kyori.adventure.text.ComponentLike;
import lonelibs.net.kyori.adventure.text.TextComponent$Builder;
import java.util.regex.Matcher;
import dev.lone.itemsadder.Main;
import org.bukkit.entity.Player;
import lonelibs.net.kyori.adventure.text.TextReplacementConfig;
import java.util.regex.Pattern;
import lonelibs.net.kyori.adventure.text.format.TextColor;
import dev.lone.LoneLibs.p;
import lonelibs.net.kyori.adventure.text.Component;
import dev.lone.LoneLibs.chat.Comp;
import org.bukkit.permissions.Permissible;
import net.md_5.bungee.api.chat.BaseComponent;
import lonelibs.net.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer;
import com.comphenix.protocol.events.PacketContainer;

public class hL
{
    public static void a(final PacketContainer packetContainer) {
        packetContainer.getModifier().write(1, (Object)BungeeComponentSerializer.get().serialize(a(null, BungeeComponentSerializer.get().deserialize((BaseComponent[])packetContainer.getModifier().read(1)))));
    }
    
    public static void b(final PacketContainer packetContainer) {
        packetContainer.getModifier().write(0, Comp.componentToNms(a(null, Comp.nmsToComponent(packetContainer.getModifier().read(0)))));
    }
    
    public static Component g(final Component component) {
        return a(null, component);
    }
    
    public static boolean bF(final String s) {
        return s.contains("<") && s.contains(">");
    }
    
    public static Component a(final Permissible permissible, final Component component) {
        return a(permissible, component, (p<Boolean>)p.empty());
    }
    
    @Deprecated
    public static Component a(final Permissible permissible, Component component, final p<Boolean> p3) {
        component = a(permissible, "r", component, hK.Dq, 255, 255, 254, p3);
        component = a(permissible, "w", component, hK.Dr, 255, 255, 253, p3);
        component = a(permissible, "rw", component, hK.Ds, 255, 255, 252, p3);
        component = a(permissible, "j", component, hK.Dt, 255, 255, 251, p3);
        component = a(permissible, "rj", component, hK.Du, 255, 254, 254, p3);
        return component;
    }
    
    public static boolean i(final Component component) {
        final TextColor color = component.color();
        return color != null && color.red() == 255 && ((color.green() == 255 && color.blue() == 254) || (color.green() == 255 && color.blue() == 253) || (color.green() == 255 && color.blue() == 252) || (color.green() == 255 && color.blue() == 251) || (color.green() == 254 && color.blue() == 254));
    }
    
    private static Component a(final Permissible permissible, final String s, final Component component, final Pattern pattern, final int n, final int n2, final int n3, final p<Boolean> p8) {
        return component.replaceText((TextReplacementConfig)TextReplacementConfig.builder().match(pattern).replacement(textComponent$Builder -> {
            pattern2.matcher(textComponent$Builder.content());
            final Matcher matcher;
            if (matcher.matches()) {
                p9.v = true;
                if (permissible2 != null && s2 != null && !permissible2.hasPermission("ia.user.text_effect.use." + s2)) {
                    if (permissible2 instanceof Player) {
                        ru.n((Player)permissible2, Main.Ax.dR("no-permission-detail").replace((CharSequence)"{permission}", "ia.user.text_effect.use." + s2));
                    }
                    return textComponent$Builder.content(matcher.group(1));
                }
                else {
                    return (TextComponent$Builder)textComponent$Builder.content(matcher.group(1)).color(TextColor.color(n4, n5, n6));
                }
            }
            else {
                return textComponent$Builder;
            }
        }).build());
    }
}
