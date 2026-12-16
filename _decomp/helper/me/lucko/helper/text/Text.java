// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text;

import me.lucko.helper.text.adapter.bukkit.TextAdapter;
import org.bukkit.command.CommandSender;
import me.lucko.helper.text.serializer.ComponentSerializers;
import java.util.stream.Stream;

@Deprecated
public final class Text
{
    public static final char SECTION_CHAR = '§';
    public static final char AMPERSAND_CHAR = '&';
    
    public static String joinNewline(final String... strings) {
        return me.lucko.helper.text3.Text.joinNewline(strings);
    }
    
    public static String joinNewline(final Stream<String> strings) {
        return me.lucko.helper.text3.Text.joinNewline(strings);
    }
    
    public static TextComponent fromLegacy(final String input, final char character) {
        return ComponentSerializers.LEGACY.deserialize(input, character);
    }
    
    public static TextComponent fromLegacy(final String input) {
        return ComponentSerializers.LEGACY.deserialize(input);
    }
    
    public static String toLegacy(final Component component, final char character) {
        return ComponentSerializers.LEGACY.serialize(component, character);
    }
    
    public static String toLegacy(final Component component) {
        return ComponentSerializers.LEGACY.serialize(component);
    }
    
    public static void sendMessage(final CommandSender sender, final Component message) {
        TextAdapter.sendComponent(sender, message);
    }
    
    public static void sendMessage(final Iterable<CommandSender> senders, final Component message) {
        TextAdapter.sendComponent(senders, message);
    }
    
    public static String colorize(final String s) {
        return me.lucko.helper.text3.Text.colorize(s);
    }
    
    public static String decolorize(final String s) {
        return me.lucko.helper.text3.Text.decolorize(s);
    }
    
    public static String translateAlternateColorCodes(final char from, final char to, final String textToTranslate) {
        return me.lucko.helper.text3.Text.translateAlternateColorCodes(from, to, textToTranslate);
    }
    
    private Text() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
