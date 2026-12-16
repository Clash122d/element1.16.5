// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import net.md_5.bungee.api.ChatColor;

public class ChatColorUtils
{
    public static String translateAlternateColorCodes(final char code, String text) {
        if (text == null) {
            return null;
        }
        if (text.length() < 2) {
            return text;
        }
        for (int i = 0; i < text.length() - 1; ++i) {
            if (text.charAt(i) == code) {
                if (text.charAt(i + 1) == 'x' && text.length() > i + 14) {
                    final String section = text.substring(i, i + 14);
                    final String translated = section.replace(code, '§');
                    text = text.replace(section, translated);
                }
                else if (ChatColor.getByChar(text.charAt(i + 1)) != null) {
                    text = text.substring(0, i) + "§" + text.substring(i + 1);
                }
            }
        }
        return text;
    }
}
