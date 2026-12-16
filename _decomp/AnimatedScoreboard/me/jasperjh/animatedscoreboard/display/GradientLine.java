// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display;

import java.util.regex.Matcher;
import me.jasperjh.animatedscoreboard.enums.PatternType;
import java.util.logging.Level;
import java.util.Map;
import me.jasperjh.animatedscoreboard.util.Strings;
import net.md_5.bungee.api.ChatColor;
import java.util.HashMap;
import me.jasperjh.animatedscoreboard.enums.MinecraftVersion;
import me.jasperjh.animatedscoreboard.objects.ServerVersion;
import org.bukkit.plugin.java.JavaPlugin;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.enums.LineType;
import java.awt.Color;
import me.jasperjh.animatedscoreboard.display.attribute.TagAttributes;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.core.PlaceholderHandler;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardDisplayLine;

public class GradientLine extends PlayerScoreboardDisplayLine
{
    private final PlaceholderHandler placeholderHandler;
    private Player player;
    private TagAttributes attributes;
    private final String plainText;
    private String lastPlainText;
    private String lastColoredText;
    private final Color startColor;
    private final Color endColor;
    
    public GradientLine(final Player player, final TagAttributes attributes, final String text, final boolean placeholders) {
        super(placeholders, LineType.GRADIENT);
        this.placeholderHandler = ((AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class)).getPlaceholderHandler();
        this.player = player;
        this.attributes = attributes;
        this.startColor = this.parseColor("start");
        this.endColor = this.parseColor("end");
        this.plainText = text;
    }
    
    @Override
    public boolean shouldStay() {
        return false;
    }
    
    @Override
    public boolean shouldUpdate() {
        return false;
    }
    
    @Override
    public String update() {
        if (this.lastPlainText == null || this.lastColoredText == null) {
            this.lastPlainText = this.placeholderHandler.replacePlaceholders(this.player, this.plainText);
            return this.lastColoredText = this.parseText(this.lastPlainText);
        }
        if (!this.hasPlaceholders()) {
            return this.lastColoredText;
        }
        final String newPlainText = this.placeholderHandler.replacePlaceholders(this.player, this.plainText);
        if (!this.lastPlainText.equals(newPlainText)) {
            this.lastPlainText = newPlainText;
            this.lastColoredText = this.parseText(this.lastPlainText);
        }
        return this.lastColoredText;
    }
    
    @Override
    public void removeAll() {
        this.player = null;
        this.lastPlainText = null;
        this.lastColoredText = null;
    }
    
    private String parseText(final String text) {
        if (!ServerVersion.current().isNewerThanOrEqualTo(MinecraftVersion.v1_16)) {
            return text;
        }
        if (this.startColor == null || this.endColor == null) {
            return text;
        }
        final StringBuilder stringBuilder = new StringBuilder();
        final Map<Integer, String> formatting = new HashMap<Integer, String>();
        final StringBuilder currentColors = new StringBuilder();
        int colors = 0;
        for (int i = 0; i < text.length(); ++i) {
            if (text.charAt(i) == '§' && i < text.length() - 1 && ChatColor.getByChar(text.charAt(i + 1)) != null) {
                final ChatColor color = ChatColor.getByChar(text.charAt(i + 1));
                if (color.equals((Object)ChatColor.RESET)) {
                    currentColors.setLength();
                }
                else if (Strings.isColor(color)) {
                    currentColors.setLength();
                    currentColors.append(color.toString());
                }
                else {
                    currentColors.append(color.toString());
                }
                formatting.put(i - colors, currentColors.toString());
                ++i;
                colors += 2;
            }
            else {
                stringBuilder.append(text.charAt(i));
            }
        }
        final double textLength = stringBuilder.length();
        final double redDiff = (this.endColor.getRed() - this.startColor.getRed()) / textLength;
        final double greenDiff = (this.endColor.getGreen() - this.startColor.getGreen()) / textLength;
        final double blueDiff = (this.endColor.getBlue() - this.startColor.getBlue()) / textLength;
        final char[] textArray = stringBuilder.toString().toCharArray();
        final StringBuilder lineText = new StringBuilder();
        int last = 0;
        for (int j = 0; j < textLength; ++j) {
            final double red = this.startColor.getRed() + redDiff * j;
            final double green = this.startColor.getGreen() + greenDiff * j;
            final double blue = this.startColor.getBlue() + blueDiff * j;
            lineText.append(this.chatColor(red, green, blue));
            if (formatting.containsKey(j)) {
                last = j;
            }
            final String format = formatting.get(last);
            if (format != null) {
                lineText.append(formatting.get(last));
            }
            lineText.append(textArray[j]);
        }
        return lineText.toString();
    }
    
    private ChatColor chatColor(final double red, final double green, final double blue) {
        return ChatColor.of(new Color((int)Math.round(red), (int)Math.round(green), (int)Math.round(blue)));
    }
    
    private Color parseColor(final String attributeName) {
        if (!ServerVersion.current().isNewerThanOrEqualTo(MinecraftVersion.v1_16)) {
            ((AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class)).log(Level.SEVERE, "The gradient tag is only supported on server version 1.16+", new Object[0]);
            return null;
        }
        final String color = this.attributes.getParsedValue(this.player, attributeName);
        if (color == null || color.length() < 8) {
            ((AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class)).log(Level.SEVERE, "{0} color {1} is not a valid color for a gradient tag!", attributeName, color);
            return null;
        }
        final Matcher matcher = PatternType.HEX_COLOR.getMatcher(color);
        if (!matcher.matches()) {
            ((AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class)).log(Level.SEVERE, "{0} color {1} is not a valid color for a gradient tag!", attributeName, color);
            return null;
        }
        return Color.decode(color.substring(1));
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
}
