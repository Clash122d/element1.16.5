// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3;

import me.lucko.helper.text3.adapter.bukkit.TextAdapter;
import org.bukkit.command.CommandSender;
import me.lucko.helper.text3.serializer.legacy.LegacyComponentSerializer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Arrays;

public final class Text
{
    public static final char SECTION_CHAR = '§';
    public static final char AMPERSAND_CHAR = '&';
    
    public static String joinNewline(final String... strings) {
        return joinNewline(Arrays.stream(strings));
    }
    
    public static String joinNewline(final Stream<String> strings) {
        return strings.collect(Collectors.joining("\n"));
    }
    
    public static TextComponent fromLegacy(final String input, final char character) {
        return LegacyComponentSerializer.legacy().deserialize(input, character);
    }
    
    public static TextComponent fromLegacy(final String input) {
        return LegacyComponentSerializer.legacy().deserialize(input);
    }
    
    public static String toLegacy(final Component component, final char character) {
        return LegacyComponentSerializer.legacy().serialize(component, character);
    }
    
    public static String toLegacy(final Component component) {
        return LegacyComponentSerializer.legacy().serialize(component);
    }
    
    public static void sendMessage(final CommandSender sender, final Component message) {
        TextAdapter.sendComponent(sender, message);
    }
    
    public static void sendMessage(final Iterable<CommandSender> senders, final Component message) {
        TextAdapter.sendComponent(senders, message);
    }
    
    public static String colorize(final String s) {
        return (s == null) ? null : translateAlternateColorCodes('&', '§', s);
    }
    
    public static String decolorize(final String s) {
        return (s == null) ? null : translateAlternateColorCodes('§', '&', s);
    }
    
    public static String translateAlternateColorCodes(final char from, final char to, final String textToTranslate) {
        final char[] b = textToTranslate.toCharArray();
        for (int i = 0; i < b.length - 1; ++i) {
            if (b[i] == from && "0123456789AaBbCcDdEeFfKkLlMmNnOoRrXx".indexOf(b[i + 1]) > -1) {
                b[i] = to;
                b[i + 1] = Character.toLowerCase(b[i + 1]);
            }
        }
        return new String(b);
    }
    
    private Text() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
