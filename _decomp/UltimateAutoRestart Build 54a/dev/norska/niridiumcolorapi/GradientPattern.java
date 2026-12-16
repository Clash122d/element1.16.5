// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.niridiumcolorapi;

import java.util.regex.Matcher;
import java.awt.Color;

public class GradientPattern implements Pattern
{
    java.util.regex.Pattern pattern;
    
    public GradientPattern() {
        this.pattern = java.util.regex.Pattern.compile("<GRADIENT:([0-9A-Fa-f]{6})>(.*?)</GRADIENT:([0-9A-Fa-f]{6})>");
    }
    
    @Override
    public String process(String string) {
        final Matcher matcher = this.pattern.matcher(string);
        while (matcher.find()) {
            final String start = matcher.group(1);
            final String end = matcher.group(3);
            final String content = matcher.group(2);
            string = string.replace(matcher.group(), IridiumColorAPI.color(content, new Color(Integer.parseInt(start, 16)), new Color(Integer.parseInt(end, 16))));
        }
        return string;
    }
}
