// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.color.patterns;

import java.util.regex.Matcher;
import eu.decentsoftware.holograms.api.utils.color.IridiumColorAPI;

public class SolidPattern implements Pattern
{
    public static final java.util.regex.Pattern PATTERN;
    
    @Override
    public String process(String string) {
        final Matcher matcher = SolidPattern.PATTERN.matcher(string);
        while (matcher.find()) {
            String color = matcher.group(1);
            if (color == null) {
                color = matcher.group(2);
            }
            string = string.replace(matcher.group(), IridiumColorAPI.getColor(color) + "");
        }
        return string;
    }
    
    static {
        PATTERN = java.util.regex.Pattern.compile("[<{]#([A-Fa-f0-9]{6})[}>]|[&]?#([A-Fa-f0-9]{6})");
    }
}
