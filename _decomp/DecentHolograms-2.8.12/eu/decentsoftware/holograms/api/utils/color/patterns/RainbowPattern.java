// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.color.patterns;

import java.util.regex.Matcher;
import eu.decentsoftware.holograms.api.utils.color.IridiumColorAPI;

public class RainbowPattern implements Pattern
{
    java.util.regex.Pattern pattern;
    
    public RainbowPattern() {
        this.pattern = java.util.regex.Pattern.compile("<RAINBOW([0-9]{1,3})>(.*?)</RAINBOW>");
    }
    
    @Override
    public String process(String string) {
        final Matcher matcher = this.pattern.matcher(string);
        while (matcher.find()) {
            final String saturation = matcher.group(1);
            final String content = matcher.group(2);
            string = string.replace(matcher.group(), IridiumColorAPI.rainbow(content, Float.parseFloat(saturation)));
        }
        return string;
    }
}
