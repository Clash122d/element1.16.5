// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.Map;
import org.bukkit.entity.Player;

public final class MiniMessageUtil
{
    private MiniMessageUtil() {
    }
    
    public static String miniMessageToLegacy(final String message) {
        return miniMessageToLegacy(message, false);
    }
    
    public static String miniMessageToLegacy(final String message, final boolean disableItalics) {
        final LegacyComponentSerializer serializer = ComponentUtil.legacySerializer();
        final Component comp = ((ComponentSerializer<I, Component, String>)PluginBase.instance().miniMessage()).deserialize(PluginBase.instance().chat().parse(null, message, null));
        return serializer.serialize(disableItalics ? ItemBuilder.removeItalics(comp) : comp);
    }
    
    public static List<String> miniMessageToLegacy(final List<String> messages) {
        return miniMessageToLegacy(messages, false);
    }
    
    public static List<String> miniMessageToLegacy(final List<String> messages, final boolean disableItalics) {
        final List<String> result = new ArrayList<String>();
        for (final String message : messages) {
            result.add(miniMessageToLegacy(message));
        }
        return result;
    }
}
