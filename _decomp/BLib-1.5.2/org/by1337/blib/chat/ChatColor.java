// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat;

import org.jetbrains.annotations.NotNull;
import java.awt.Color;

public class ChatColor
{
    private Color color;
    
    public ChatColor(@NotNull final Color color) {
        this.color = color;
    }
    
    public ChatColor(String hex) {
        if (hex.startsWith("#")) {
            hex = hex.substring(1);
        }
        final int red = Integer.parseInt(hex.substring(0, 2), 16);
        final int green = Integer.parseInt(hex.substring(2, 4), 16);
        final int blue = Integer.parseInt(hex.substring(4, 6), 16);
        this.color = new Color(red, green, blue);
    }
    
    public String toHex() {
        final int red = this.color.getRed();
        final int green = this.color.getGreen();
        final int blue = this.color.getBlue();
        return String.format("#%02X%02X%02X", red, green, blue).toLowerCase();
    }
    
    @NotNull
    public Color getColor() {
        return this.color;
    }
    
    public org.bukkit.Color toBukkitColor() {
        return org.bukkit.Color.fromRGB(this.color.getRed(), this.color.getGreen(), this.color.getBlue());
    }
    
    public static String toHex(final Color color) {
        final int red = color.getRed();
        final int green = color.getGreen();
        final int blue = color.getBlue();
        return String.format("#%02X%02X%02X", red, green, blue).toLowerCase();
    }
    
    public static String toHex(final org.bukkit.Color color) {
        return toHex(new Color(color.getRed(), color.getGreen(), color.getBlue()));
    }
    
    public static ChatColor fromHex(final String hex) {
        return switch (hex) {
            case "black" -> new ChatColor("#000000");
            case "red" -> new ChatColor("#FF5555");
            case "dark_blue" -> new ChatColor("#0000AA");
            case "light_purple" -> new ChatColor("#FF55FF");
            case "dark_green" -> new ChatColor("#00AA00");
            case "yellow" -> new ChatColor("#FFFF55");
            case "dark_aqua" -> new ChatColor("#00AAAA");
            case "white" -> new ChatColor("#FFFFFF");
            case "dark_red" -> new ChatColor("#AA0000");
            case "dark_purple" -> new ChatColor("#AA00AA");
            case "gold" -> new ChatColor("#FFAA00");
            case "gray" -> new ChatColor("#AAAAAA");
            case "dark_gray" -> new ChatColor("#555555");
            case "blue" -> new ChatColor("#5555FF");
            case "green" -> new ChatColor("#55FF55");
            case "aqua" -> new ChatColor("#55FFFF");
            default -> new ChatColor(hex);
        };
    }
}
