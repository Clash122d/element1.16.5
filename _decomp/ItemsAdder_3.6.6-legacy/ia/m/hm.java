// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TextComponent$Builder;
import java.util.regex.Matcher;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.TextReplacementConfig;
import java.util.regex.Pattern;
import net.kyori.adventure.text.Component;
import com.comphenix.protocol.events.PacketContainer;

public class hM
{
    public static void c(final PacketContainer packetContainer) {
        final Object safely = packetContainer.getModifier().readSafely(1);
        if (safely instanceof Component) {
            packetContainer.getModifier().write(1, (Object)a((Component)safely));
        }
    }
    
    public static void d(final PacketContainer packetContainer) {
        final Object safely = packetContainer.getModifier().readSafely(0);
        if (safely instanceof Component) {
            packetContainer.getModifier().write(0, (Object)a((Component)safely));
        }
    }
    
    public static Component a(Component component) {
        component = a(component, hK.Dq, 255, 255, 254);
        component = a(component, hK.Dr, 255, 255, 253);
        component = a(component, hK.Ds, 255, 255, 252);
        component = a(component, hK.Dt, 255, 255, 251);
        component = a(component, hK.Du, 255, 254, 254);
        return component;
    }
    
    public static Component a(final Component component, final Pattern pattern, final int n, final int n2, final int n3) {
        return component.replaceText((TextReplacementConfig)TextReplacementConfig.builder().match(pattern).replacement(textComponent$Builder -> {
            pattern2.matcher(textComponent$Builder.content());
            final Matcher matcher;
            if (matcher.matches()) {
                return textComponent$Builder.content(matcher.group(1)).color(TextColor.color(n4, n5, n6));
            }
            else {
                return textComponent$Builder;
            }
        }).build());
    }
}
