// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.image;

import java.util.Arrays;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.Collection;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Colors;
import org.bukkit.ChatColor;
import me.filoghost.holographicdisplays.plugin.config.Settings;
import java.util.ArrayList;
import java.awt.image.BufferedImage;
import java.util.List;

public class ImageMessage
{
    private static final List<ColorMapping> COLORS;
    private static final List<ColorMapping> GRAYS;
    private final List<String> lines;
    
    public ImageMessage(final BufferedImage image, final int width) {
        this.lines = this.toChatLines(this.resizeImage(image, width));
    }
    
    private List<String> toChatLines(final BufferedImage image) {
        final List<String> lines = new ArrayList<String>(image.getHeight());
        final String transparencySymbol = Settings.transparencySymbol;
        final String imageSymbol = Settings.imageSymbol;
        for (int y = 0; y < image.getHeight(); ++y) {
            final StringBuilder line = new StringBuilder();
            for (int x = 0; x < image.getWidth(); ++x) {
                final ChatColor pixelColor = this.getClosestChatColor(image, x, y);
                if (pixelColor == null) {
                    line.append(ChatColor.RESET);
                    line.append(transparencySymbol);
                }
                else {
                    line.append(pixelColor);
                    line.append(imageSymbol);
                }
            }
            lines.add(Colors.optimize(line.toString()));
        }
        return lines;
    }
    
    private BufferedImage resizeImage(final BufferedImage image, final int width) {
        final double ratio = image.getHeight() / (double)image.getWidth();
        int height = (int)(width * ratio);
        if (height == 0) {
            height = 1;
        }
        return this.toBufferedImage(image.getScaledInstance(width, height, 1));
    }
    
    private BufferedImage toBufferedImage(final Image img) {
        final BufferedImage bufferedImage = new BufferedImage(img.getWidth(null), img.getHeight(null), 2);
        final Graphics2D graphics = bufferedImage.createGraphics();
        graphics.drawImage(img, 0, 0, null);
        graphics.dispose();
        return bufferedImage;
    }
    
    @Nullable
    private ChatColor getClosestChatColor(final BufferedImage image, final int x, final int y) {
        final Color color = new Color(image.getRGB(x, y), true);
        if (color.getAlpha() < 80) {
            return null;
        }
        for (final ColorMapping colorMapping : ImageMessage.COLORS) {
            if (colorMapping.isIdenticalTo(color)) {
                return colorMapping.chatColor;
            }
        }
        final ColorMapping bestGrayMatch = this.getClosestColorMapping(ImageMessage.GRAYS, color);
        if (bestGrayMatch.getDistance(color) < 17500.0) {
            return bestGrayMatch.chatColor;
        }
        return this.getClosestColorMapping(ImageMessage.COLORS, color).chatColor;
    }
    
    private ColorMapping getClosestColorMapping(final Collection<ColorMapping> colorMappings, final Color color) {
        double bestDistance = 0.0;
        ColorMapping bestMatch = null;
        for (final ColorMapping colorMapping : colorMappings) {
            final double distance = colorMapping.getDistance(color);
            if (bestMatch == null || distance < bestDistance) {
                bestMatch = colorMapping;
                bestDistance = distance;
            }
        }
        return bestMatch;
    }
    
    public List<String> getLines() {
        return this.lines;
    }
    
    static {
        COLORS = Arrays.asList(new ColorMapping(new Color(0, 0, 170), ChatColor.DARK_BLUE), new ColorMapping(new Color(0, 170, 0), ChatColor.DARK_GREEN), new ColorMapping(new Color(0, 170, 170), ChatColor.DARK_AQUA), new ColorMapping(new Color(170, 0, 0), ChatColor.DARK_RED), new ColorMapping(new Color(170, 0, 170), ChatColor.DARK_PURPLE), new ColorMapping(new Color(255, 170, 0), ChatColor.GOLD), new ColorMapping(new Color(85, 85, 255), ChatColor.BLUE), new ColorMapping(new Color(85, 255, 85), ChatColor.GREEN), new ColorMapping(new Color(85, 255, 255), ChatColor.AQUA), new ColorMapping(new Color(255, 85, 85), ChatColor.RED), new ColorMapping(new Color(255, 85, 255), ChatColor.LIGHT_PURPLE), new ColorMapping(new Color(255, 255, 85), ChatColor.YELLOW));
        GRAYS = Arrays.asList(new ColorMapping(new Color(0, 0, 0), ChatColor.BLACK), new ColorMapping(new Color(85, 85, 85), ChatColor.DARK_GRAY), new ColorMapping(new Color(170, 170, 170), ChatColor.GRAY), new ColorMapping(new Color(255, 255, 255), ChatColor.WHITE));
    }
    
    private static class ColorMapping
    {
        private final Color color;
        private final ChatColor chatColor;
        
        ColorMapping(final Color color, final ChatColor chatColor) {
            this.chatColor = chatColor;
            this.color = color;
        }
        
        boolean isIdenticalTo(final Color otherColor) {
            return Math.abs(this.color.getRed() - otherColor.getRed()) <= 5 && Math.abs(this.color.getGreen() - otherColor.getGreen()) <= 5 && Math.abs(this.color.getBlue() - otherColor.getBlue()) <= 5;
        }
        
        double getDistance(final Color otherColor) {
            final int redDiff = this.color.getRed() - otherColor.getRed();
            final int greenDiff = this.color.getGreen() - otherColor.getGreen();
            final int blueDiff = this.color.getBlue() - otherColor.getBlue();
            final double redMean = (this.color.getRed() + otherColor.getRed()) / 2.0;
            final double redWeight = 2.0 + redMean / 256.0;
            final double greenWeight = 4.0;
            final double blueWeight = 2.0 + (255.0 - redMean) / 256.0;
            return redWeight * redDiff * redDiff + greenWeight * greenDiff * greenDiff + blueWeight * blueDiff * blueDiff;
        }
    }
}
