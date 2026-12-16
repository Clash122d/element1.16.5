// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale;

import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.Map;
import java.util.regex.Pattern;

public class LegacyToMiniMessageReplacer
{
    public static final Pattern LEGACY_RGB;
    public static final Pattern LEGACY_STYLE;
    public static final Map<String, String> replacements;
    
    public static String replace(final String message) {
        return replaceLegacyStyle(replaceLegacyRgb(message));
    }
    
    public static String replaceLegacyRgb(final String message) {
        final Matcher matcher = LegacyToMiniMessageReplacer.LEGACY_RGB.matcher(message);
        final StringBuilder result = new StringBuilder();
        while (matcher.find()) {
            final String color = "<#" + matcher.group(1) + matcher.group(2) + matcher.group(3) + matcher.group(4) + matcher.group(5) + matcher.group(6);
            matcher.appendReplacement(result, color);
        }
        matcher.appendTail(result);
        return result.toString();
    }
    
    public static String replaceLegacyStyle(final String message) {
        final Matcher matcher = LegacyToMiniMessageReplacer.LEGACY_STYLE.matcher(message);
        final StringBuilder result = new StringBuilder();
        while (matcher.find()) {
            matcher.appendReplacement(result, LegacyToMiniMessageReplacer.replacements.getOrDefault(matcher.group(1), ""));
        }
        matcher.appendTail(result);
        return result.toString();
    }
    
    static {
        LEGACY_RGB = Pattern.compile("§x§([0-9A-Fa-f])§([0-9A-Fa-f])§([0-9A-Fa-f])§([0-9A-Fa-f])§([0-9A-Fa-f])§([0-9A-Fa-f])");
        LEGACY_STYLE = Pattern.compile("[§&]([0-9A-Fa-fklnmorKLMNOR])");
        replacements = new HashMap<String, String>() {
            {
                this.put("0", "<black>");
                this.put("1", "<dark_blue>");
                this.put("2", "<dark_green>");
                this.put("3", "<dark_aqua>");
                this.put("4", "<dark_red>");
                this.put("5", "<dark_purple>");
                this.put("6", "<gold>");
                this.put("7", "<gray>");
                this.put("8", "<dark_gray>");
                this.put("9", "<blue>");
                this.put("a", "<green>");
                this.put("b", "<aqua>");
                this.put("c", "<red>");
                this.put("d", "<light_purple>");
                this.put("e", "<yellow>");
                this.put("f", "<white>");
                this.put("k", "<o>");
                this.put("l", "<b>");
                this.put("m", "<st>");
                this.put("n", "<u>");
                this.put("o", "<i>");
                this.put("r", "<reset>");
            }
        };
    }
}
