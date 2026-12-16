// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.color.patterns;

import java.util.regex.Matcher;
import eu.decentsoftware.holograms.api.utils.color.IridiumColorAPI;
import java.awt.Color;

public class GradientPattern implements Pattern
{
    private static final java.util.regex.Pattern PATTERN;
    
    @Override
    public String process(String string) {
        final Matcher matcher = GradientPattern.PATTERN.matcher(string);
        while (matcher.find()) {
            final String start = matcher.group(1);
            final String content = matcher.group(2);
            final String end = matcher.group(4);
            string = string.replace(matcher.group(), IridiumColorAPI.color(content, new Color(Integer.parseInt(start, 16)), new Color(Integer.parseInt(end, 16))));
        }
        return string;
    }
    
    static {
        PATTERN = java.util.regex.Pattern.compile("[<{]#([A-Fa-f0-9]{6})[}>](((?![<{]#[A-Fa-f0-9]{6}[}>]).)*)[<{]/#([A-Fa-f0-9]{6})[}>]");
    }
}
