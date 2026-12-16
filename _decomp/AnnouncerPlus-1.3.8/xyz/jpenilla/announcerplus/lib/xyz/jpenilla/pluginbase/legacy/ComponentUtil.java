// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextDecoration;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public final class ComponentUtil
{
    private static final LegacyComponentSerializer SERIALIZER;
    private static final LegacyComponentSerializer DOWNSAMPLING_SERIALIZER;
    
    private ComponentUtil() {
    }
    
    public static Component disableItalics(final Component component) {
        if (component.decoration(TextDecoration.ITALIC) == TextDecoration.State.NOT_SET) {
            return component.decoration(TextDecoration.ITALIC, false);
        }
        return component;
    }
    
    public static LegacyComponentSerializer legacySerializer() {
        return (Environment.majorMinecraftVersion() >= 16) ? ComponentUtil.SERIALIZER : ComponentUtil.DOWNSAMPLING_SERIALIZER;
    }
    
    static {
        SERIALIZER = LegacyComponentSerializer.builder().hexColors().useUnusualXRepeatedCharacterHexFormat().build();
        DOWNSAMPLING_SERIALIZER = LegacyComponentSerializer.legacySection();
    }
}
