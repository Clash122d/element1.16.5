// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.enums;

import org.bukkit.ChatColor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum PatternType
{
    TAG("<(\\S+?)(.*?)>(.*?)</\\1>", 2), 
    ATTRIBUTE("([\\w:\\-]+)(\\s*=\\s*(\"(.*?)\"|'(.*?)'|([^ ]*))|(\\s+|\\z))", 2), 
    PLACEHOLDER("[%]([^%]+)[%]", 2), 
    HEX_COLOR("&(#[A-F0-9]{6})", 2), 
    TEAM_NAME("(§[0-9A-FK-ORX]" + ChatColor.RESET + ")", 2);
    
    private Pattern pattern;
    
    private PatternType(final String regex, final int flags) {
        this.pattern = Pattern.compile(regex, flags);
    }
    
    public Matcher getMatcher(final String text) {
        return this.pattern.matcher(text);
    }
}
