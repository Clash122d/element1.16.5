// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.niridiumcolorapi;

import java.util.regex.Matcher;

public class SolidPattern implements Pattern
{
    java.util.regex.Pattern pattern;
    
    public SolidPattern() {
        this.pattern = java.util.regex.Pattern.compile("<SOLID:([0-9A-Fa-f]{6})>|#\\{([0-9A-Fa-f]{6})}");
    }
    
    @Override
    public String process(String string) {
        final Matcher matcher = this.pattern.matcher(string);
        while (matcher.find()) {
            String color = matcher.group(1);
            if (color == null) {
                color = matcher.group(2);
            }
            string = string.replace(matcher.group(), IridiumColorAPI.getColor(color) + "");
        }
        return string;
    }
}
