// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import net.md_5.bungee.api.ChatColor;

public class ReplaceHexColours
{
    public static String Replace(final String text) {
        if (text == null) {
            return "";
        }
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); ++i) {
            if (i < text.length() - 13) {
                final String temp = text.substring(i, i + 13);
                if (temp.startsWith("$hex%#") && temp.endsWith("%")) {
                    sb.append(ChatColor.of(temp.substring(5, 12)));
                    i += 12;
                }
                else {
                    sb.append(text.charAt(i));
                }
            }
            else {
                sb.append(text.charAt(i));
            }
        }
        return sb.toString();
    }
}
