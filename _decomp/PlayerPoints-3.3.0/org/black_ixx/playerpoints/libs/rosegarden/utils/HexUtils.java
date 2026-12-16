// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.awt.Color;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import java.util.regex.Matcher;
import java.util.List;
import java.util.regex.Pattern;

public final class HexUtils
{
    private static final int CHARS_UNTIL_LOOP = 30;
    private static final Pattern RAINBOW_PATTERN;
    private static final Pattern GRADIENT_PATTERN;
    private static final List<Pattern> HEX_PATTERNS;
    private static final Pattern STOP;
    
    private HexUtils() {
    }
    
    private static String getCaptureGroup(final Matcher matcher, final String group) {
        try {
            return matcher.group(group);
        }
        catch (final IllegalStateException | IllegalArgumentException e) {
            return null;
        }
    }
    
    public static void sendMessage(final CommandSender sender, final String message) {
        sender.sendMessage(colorify(message));
    }
    
    public static String colorify(final String message) {
        String parsed = message;
        parsed = parseRainbow(parsed);
        parsed = parseGradients(parsed);
        parsed = parseHex(parsed);
        parsed = parseLegacy(parsed);
        return parsed;
    }
    
    public static String parseRainbow(final String message) {
        String parsed = message;
        for (Matcher matcher = HexUtils.RAINBOW_PATTERN.matcher(parsed); matcher.find(); matcher = HexUtils.RAINBOW_PATTERN.matcher(parsed)) {
            final StringBuilder parsedRainbow = new StringBuilder();
            int speed = -1;
            float saturation = 1.0f;
            float brightness = 1.0f;
            final boolean looping = getCaptureGroup(matcher, "looping") != null;
            final String speedGroup = getCaptureGroup(matcher, "speed");
            if (speedGroup != null) {
                try {
                    speed = Integer.parseInt(speedGroup);
                }
                catch (final NumberFormatException ex) {}
            }
            final String saturationGroup = getCaptureGroup(matcher, "saturation");
            if (saturationGroup != null) {
                try {
                    saturation = Float.parseFloat(saturationGroup);
                }
                catch (final NumberFormatException ex2) {}
            }
            final String brightnessGroup = getCaptureGroup(matcher, "brightness");
            if (brightnessGroup != null) {
                try {
                    brightness = Float.parseFloat(brightnessGroup);
                }
                catch (final NumberFormatException ex3) {}
            }
            final int stop = findStop(parsed, matcher.end());
            final String content = parsed.substring(matcher.end(), stop);
            int contentLength = content.length();
            final char[] chars = content.toCharArray();
            for (int i = 0; i < chars.length - 1; ++i) {
                if (chars[i] == '&' && "KkLlMmNnOoRr".indexOf(chars[i + 1]) > -1) {
                    contentLength -= 2;
                }
            }
            final int length = looping ? Math.min(contentLength, 30) : contentLength;
            ColorGenerator rainbow;
            if (speed == -1) {
                rainbow = new Rainbow(length, saturation, brightness);
            }
            else {
                rainbow = new AnimatedRainbow(length, saturation, brightness, speed);
            }
            String compoundedFormat = "";
            for (int j = 0; j < chars.length; ++j) {
                final char c = chars[j];
                if (c == '&' && j + 1 < chars.length) {
                    final char next = chars[j + 1];
                    final ChatColor color = ChatColor.getByChar(next);
                    if (color != null && color.isFormat()) {
                        compoundedFormat = compoundedFormat + String.valueOf('§') + next;
                        ++j;
                        continue;
                    }
                }
                parsedRainbow.append(rainbow.nextChatColor()).append(compoundedFormat).append(c);
            }
            final String before = parsed.substring(0, matcher.start());
            final String after = parsed.substring(stop);
            parsed = before + (Object)parsedRainbow + after;
        }
        return parsed;
    }
    
    public static String parseGradients(final String message) {
        String parsed = message;
        for (Matcher matcher = HexUtils.GRADIENT_PATTERN.matcher(parsed); matcher.find(); matcher = HexUtils.GRADIENT_PATTERN.matcher(parsed)) {
            final StringBuilder parsedGradient = new StringBuilder();
            int speed = -1;
            final boolean looping = getCaptureGroup(matcher, "loop") != null;
            final List<Color> hexSteps = Arrays.stream(getCaptureGroup(matcher, "hex").substring(1).split(":")).map(x -> {
                String format;
                if (x.length() != 4) {
                    format = x;
                }
                else {
                    format = String.format("#%s%s%s%s%s%s", x.charAt(1), x.charAt(1), x.charAt(2), x.charAt(2), x.charAt(3), x.charAt(3));
                }
                return format;
            }).map((Function<? super Object, ?>)Color::decode).collect((Collector<? super Object, ?, List<Color>>)Collectors.toList());
            final String speedGroup = getCaptureGroup(matcher, "speed");
            if (speedGroup != null) {
                try {
                    speed = Integer.parseInt(speedGroup);
                }
                catch (final NumberFormatException ex) {}
            }
            final int stop = findStop(parsed, matcher.end());
            final String content = parsed.substring(matcher.end(), stop);
            int contentLength = content.length();
            final char[] chars = content.toCharArray();
            for (int i = 0; i < chars.length - 1; ++i) {
                if (chars[i] == '&' && "KkLlMmNnOoRr".indexOf(chars[i + 1]) > -1) {
                    contentLength -= 2;
                }
            }
            final int length = looping ? Math.min(contentLength, 30) : contentLength;
            ColorGenerator gradient;
            if (speed == -1) {
                gradient = new Gradient(hexSteps, length);
            }
            else {
                gradient = new AnimatedGradient(hexSteps, length, speed);
            }
            String compoundedFormat = "";
            for (int j = 0; j < chars.length; ++j) {
                final char c = chars[j];
                if (c == '&' && j + 1 < chars.length) {
                    final char next = chars[j + 1];
                    final ChatColor color = ChatColor.getByChar(next);
                    if (color != null && color.isFormat()) {
                        compoundedFormat = compoundedFormat + String.valueOf('§') + next;
                        ++j;
                        continue;
                    }
                }
                parsedGradient.append(gradient.nextChatColor()).append(compoundedFormat).append(c);
            }
            final String before = parsed.substring(0, matcher.start());
            final String after = parsed.substring(stop);
            parsed = before + (Object)parsedGradient + after;
        }
        return parsed;
    }
    
    public static String parseHex(final String message) {
        String parsed = message;
        for (final Pattern pattern : HexUtils.HEX_PATTERNS) {
            for (Matcher matcher = pattern.matcher(parsed); matcher.find(); matcher = pattern.matcher(parsed)) {
                final String color = translateHex(cleanHex(matcher.group())).toString();
                final String before = parsed.substring(0, matcher.start());
                final String after = parsed.substring(matcher.end());
                parsed = before + color + after;
            }
        }
        return parsed;
    }
    
    public static String parseLegacy(final String message) {
        return net.md_5.bungee.api.ChatColor.translateAlternateColorCodes('&', message);
    }
    
    private static int findStop(final String content, final int searchAfter) {
        final Matcher matcher = HexUtils.STOP.matcher(content);
        while (matcher.find()) {
            if (matcher.start() > searchAfter) {
                return matcher.start();
            }
        }
        return content.length();
    }
    
    private static String cleanHex(final String hex) {
        if (hex.startsWith("<") || hex.startsWith("{")) {
            return hex.substring(1, hex.length() - 1);
        }
        if (hex.startsWith("&")) {
            return hex.substring(1);
        }
        return hex;
    }
    
    public static net.md_5.bungee.api.ChatColor translateHex(final String hex) {
        if (NMSUtil.getVersionNumber() >= 16) {
            return net.md_5.bungee.api.ChatColor.of(hex);
        }
        return translateHex(Color.decode(hex));
    }
    
    public static net.md_5.bungee.api.ChatColor translateHex(final Color color) {
        if (NMSUtil.getVersionNumber() >= 16) {
            return net.md_5.bungee.api.ChatColor.of(color);
        }
        int minDist = Integer.MAX_VALUE;
        net.md_5.bungee.api.ChatColor legacy = net.md_5.bungee.api.ChatColor.WHITE;
        for (final ChatColorHexMapping mapping : ChatColorHexMapping.values()) {
            final int r = mapping.getRed() - color.getRed();
            final int g = mapping.getGreen() - color.getGreen();
            final int b = mapping.getBlue() - color.getBlue();
            final int dist = r * r + g * g + b * b;
            if (dist < minDist) {
                minDist = dist;
                legacy = mapping.getChatColor();
            }
        }
        return legacy;
    }
    
    static {
        RAINBOW_PATTERN = Pattern.compile("<(?<type>rainbow|r)(#(?<speed>\\d+))?(:(?<saturation>\\d*\\.?\\d+))?(:(?<brightness>\\d*\\.?\\d+))?(:(?<loop>l|L|loop))?>");
        GRADIENT_PATTERN = Pattern.compile("<(?<type>gradient|g)(#(?<speed>\\d+))?(?<hex>(:#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})){2,})(:(?<loop>l|L|loop))?>");
        HEX_PATTERNS = Arrays.asList(Pattern.compile("<#([A-Fa-f0-9]){6}>"), Pattern.compile("\\{#([A-Fa-f0-9]){6}}"), Pattern.compile("&#([A-Fa-f0-9]){6}"), Pattern.compile("#([A-Fa-f0-9]){6}"));
        STOP = Pattern.compile("<(rainbow|r)(#(\\d+))?(:(\\d*\\.?\\d+))?(:(\\d*\\.?\\d+))?(:(l|L|loop))?>|<(gradient|g)(#(\\d+))?((:#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})){2,})(:(l|L|loop))?>|(&[a-f0-9r])|<#([A-Fa-f0-9]){6}>|\\{#([A-Fa-f0-9]){6}}|&#([A-Fa-f0-9]){6}|#([A-Fa-f0-9]){6}|§");
    }
    
    public enum ChatColorHexMapping
    {
        BLACK(0, net.md_5.bungee.api.ChatColor.BLACK), 
        DARK_BLUE(170, net.md_5.bungee.api.ChatColor.DARK_BLUE), 
        DARK_GREEN(43520, net.md_5.bungee.api.ChatColor.DARK_GREEN), 
        DARK_AQUA(43690, net.md_5.bungee.api.ChatColor.DARK_AQUA), 
        DARK_RED(11141120, net.md_5.bungee.api.ChatColor.DARK_RED), 
        DARK_PURPLE(11141290, net.md_5.bungee.api.ChatColor.DARK_PURPLE), 
        GOLD(16755200, net.md_5.bungee.api.ChatColor.GOLD), 
        GRAY(11184810, net.md_5.bungee.api.ChatColor.GRAY), 
        DARK_GRAY(5592405, net.md_5.bungee.api.ChatColor.DARK_GRAY), 
        BLUE(5592575, net.md_5.bungee.api.ChatColor.BLUE), 
        GREEN(5635925, net.md_5.bungee.api.ChatColor.GREEN), 
        AQUA(5636095, net.md_5.bungee.api.ChatColor.AQUA), 
        RED(16733525, net.md_5.bungee.api.ChatColor.RED), 
        LIGHT_PURPLE(16733695, net.md_5.bungee.api.ChatColor.LIGHT_PURPLE), 
        YELLOW(16777045, net.md_5.bungee.api.ChatColor.YELLOW), 
        WHITE(16777215, net.md_5.bungee.api.ChatColor.WHITE);
        
        private final int r;
        private final int g;
        private final int b;
        private final net.md_5.bungee.api.ChatColor chatColor;
        
        private ChatColorHexMapping(final int hex, final net.md_5.bungee.api.ChatColor chatColor) {
            this.r = (hex >> 16 & 0xFF);
            this.g = (hex >> 8 & 0xFF);
            this.b = (hex & 0xFF);
            this.chatColor = chatColor;
        }
        
        public int getRed() {
            return this.r;
        }
        
        public int getGreen() {
            return this.g;
        }
        
        public int getBlue() {
            return this.b;
        }
        
        public net.md_5.bungee.api.ChatColor getChatColor() {
            return this.chatColor;
        }
    }
    
    public static class Gradient implements ColorGenerator
    {
        private final List<TwoStopGradient> gradients;
        private final int steps;
        protected long step;
        
        public Gradient(final List<Color> colors, final int steps) {
            if (colors.size() < 2) {
                throw new IllegalArgumentException("Must provide at least 2 colors");
            }
            this.gradients = new ArrayList<TwoStopGradient>();
            this.steps = steps;
            this.step = 0L;
            final float increment = (this.steps - 1) / (float)(colors.size() - 1);
            for (int i = 0; i < colors.size() - 1; ++i) {
                this.gradients.add(new TwoStopGradient((Color)colors.get(i), (Color)colors.get(i + 1), increment * i, increment * (i + 1)));
            }
        }
        
        @Override
        public net.md_5.bungee.api.ChatColor nextChatColor() {
            if (NMSUtil.getVersionNumber() < 16 || this.steps <= 1) {
                return HexUtils.translateHex(this.gradients.get(0).colorAt(0));
            }
            return HexUtils.translateHex(this.nextColor());
        }
        
        @Override
        public Color nextColor() {
            final int adjustedStep = this.adjustStep(this.step, this.steps);
            Color color;
            if (this.gradients.size() < 2) {
                color = this.gradients.get(0).colorAt(adjustedStep);
            }
            else {
                final float segment = this.steps / (float)this.gradients.size();
                final int index = (int)Math.min(Math.floor(adjustedStep / segment), this.gradients.size() - 1);
                color = this.gradients.get(index).colorAt(adjustedStep);
            }
            ++this.step;
            return color;
        }
        
        private int adjustStep(final long t, final int steps) {
            final int period = steps * 2;
            final int modT = (int)(t % period);
            if (modT <= steps) {
                return modT;
            }
            return period - modT;
        }
        
        public static class TwoStopGradient
        {
            private final Color startColor;
            private final Color endColor;
            private final float lowerRange;
            private final float upperRange;
            
            private TwoStopGradient(final Color startColor, final Color endColor, final float lowerRange, final float upperRange) {
                this.startColor = startColor;
                this.endColor = endColor;
                this.lowerRange = lowerRange;
                this.upperRange = upperRange;
            }
            
            public Color colorAt(final int step) {
                return new Color(this.calculateHexPiece(step, this.startColor.getRed(), this.endColor.getRed()), this.calculateHexPiece(step, this.startColor.getGreen(), this.endColor.getGreen()), this.calculateHexPiece(step, this.startColor.getBlue(), this.endColor.getBlue()));
            }
            
            private int calculateHexPiece(final int step, final int channelStart, final int channelEnd) {
                final float range = this.upperRange - this.lowerRange;
                if (range == 0.0f) {
                    return channelStart;
                }
                final float interval = (channelEnd - channelStart) / range;
                return Math.min(Math.max(Math.round(interval * (step - this.lowerRange) + channelStart), 0), 255);
            }
        }
    }
    
    public static class AnimatedGradient extends Gradient
    {
        public AnimatedGradient(final List<Color> colors, final int steps, final int speed) {
            super(colors, steps);
            this.step = System.currentTimeMillis() / speed;
        }
    }
    
    public static class Rainbow implements ColorGenerator
    {
        protected final float hueStep;
        protected final float saturation;
        protected final float brightness;
        protected float hue;
        
        public Rainbow(int totalColors, final float saturation, final float brightness) {
            if (totalColors < 1) {
                totalColors = 1;
            }
            this.hueStep = 1.0f / totalColors;
            this.saturation = Math.max(0.0f, Math.min(1.0f, saturation));
            this.brightness = Math.max(0.0f, Math.min(1.0f, brightness));
            this.hue = 0.0f;
        }
        
        @Override
        public net.md_5.bungee.api.ChatColor nextChatColor() {
            return HexUtils.translateHex(this.nextColor());
        }
        
        @Override
        public Color nextColor() {
            final Color color = Color.getHSBColor(this.hue, this.saturation, this.brightness);
            this.hue += this.hueStep;
            return color;
        }
    }
    
    public static class AnimatedRainbow extends Rainbow
    {
        public AnimatedRainbow(final int totalColors, final float saturation, final float brightness, final int speed) {
            super(totalColors, saturation, brightness);
            this.hue = (float)(Math.floor(System.currentTimeMillis() / 50.0) / 360.0 * speed % 1.0);
        }
    }
    
    public interface ColorGenerator
    {
        net.md_5.bungee.api.ChatColor nextChatColor();
        
        Color nextColor();
    }
}
