// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.List;

public class TextUtil
{
    public static boolean containsCaseInsensitive(final String string, final List<String> list) {
        return list.stream().anyMatch(x -> x.equalsIgnoreCase(string));
    }
    
    public static String replacePlaceholders(final String message, final Map<String, String> placeholders) {
        return replacePlaceholders(message, placeholders, true);
    }
    
    public static String replacePlaceholders(final String message, final Map<String, String> placeholders, final boolean curlyBrackets) {
        if (placeholders == null) {
            return message;
        }
        String finalMessage = message;
        for (final Map.Entry<String, String> placeholder : placeholders.entrySet()) {
            String key = placeholder.getKey();
            if (curlyBrackets) {
                key = "{" + key + "}";
            }
            finalMessage = finalMessage.replace(key, placeholder.getValue());
        }
        return finalMessage;
    }
    
    public static List<String> replacePlaceholders(final List<String> messages, final Map<String, String> placeholders) {
        final List<String> l = new ArrayList<String>();
        for (final String message : messages) {
            l.add(replacePlaceholders(message, placeholders));
        }
        return l;
    }
}
