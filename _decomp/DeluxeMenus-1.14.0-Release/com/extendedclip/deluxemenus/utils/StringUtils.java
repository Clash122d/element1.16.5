// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.utils;

import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;
import org.jetbrains.annotations.NotNull;
import java.util.regex.Pattern;

public class StringUtils
{
    private static final Pattern HEX_PATTERN;
    
    @NotNull
    public static String color(@NotNull String input) {
        final Matcher m = StringUtils.HEX_PATTERN.matcher(input);
        if (VersionHelper.IS_HEX_VERSION) {
            while (m.find()) {
                input = input.replace(m.group(), ChatColor.of(m.group(1)).toString());
            }
        }
        return ChatColor.translateAlternateColorCodes('&', input);
    }
    
    static {
        HEX_PATTERN = Pattern.compile("&(#[a-f0-9]{6})", 2);
    }
}
