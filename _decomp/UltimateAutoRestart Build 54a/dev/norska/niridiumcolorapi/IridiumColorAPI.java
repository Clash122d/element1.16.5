// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.niridiumcolorapi;

import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Iterator;
import javax.annotation.Nonnull;
import net.md_5.bungee.api.ChatColor;
import java.awt.Color;
import java.util.Map;
import java.util.List;

public class IridiumColorAPI
{
    private static final int VERSION;
    private static final boolean SUPPORTS_RGB;
    private static final List<String> SPECIAL_COLORS;
    private static final Map<Color, ChatColor> COLORS;
    private static final List<Pattern> PATTERNS;
    
    @Nonnull
    public static String process(@Nonnull String string) {
        for (final Pattern pattern : IridiumColorAPI.PATTERNS) {
            string = pattern.process(string);
        }
        string = ChatColor.translateAlternateColorCodes('&', string);
        return string;
    }
    
    @Nonnull
    public static List<String> process(@Nonnull final List<String> strings) {
        return strings.stream().map((Function<? super Object, ?>)IridiumColorAPI::process).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    @Nonnull
    public static String color(@Nonnull final String string, @Nonnull final Color color) {
        return (IridiumColorAPI.SUPPORTS_RGB ? ChatColor.of(color) : getClosestColor(color)) + string;
    }
    
    @Nonnull
    public static String color(@Nonnull final String string, @Nonnull final Color start, @Nonnull final Color end) {
        final String originalString = string;
        final ChatColor[] colors = createGradient(start, end, withoutSpecialChar(string).length());
        return apply(originalString, colors);
    }
    
    @Nonnull
    public static String rainbow(@Nonnull final String string, final float saturation) {
        final String originalString = string;
        final ChatColor[] colors = createRainbow(withoutSpecialChar(string).length(), saturation);
        return apply(originalString, colors);
    }
    
    @Nonnull
    public static ChatColor getColor(@Nonnull final String string) {
        return IridiumColorAPI.SUPPORTS_RGB ? ChatColor.of(new Color(Integer.parseInt(string, 16))) : getClosestColor(new Color(Integer.parseInt(string, 16)));
    }
    
    @Nonnull
    public static String stripColorFormatting(@Nonnull final String string) {
        return string.replaceAll("<#[0-9A-F]{6}>|[&§][a-f0-9lnokm]|<[/]?[A-Z]{5,8}(:[0-9A-F]{6})?[0-9]*>", "");
    }
    
    @Nonnull
    private static String apply(@Nonnull final String source, final ChatColor[] colors) {
        final StringBuilder specialColors = new StringBuilder();
        final StringBuilder stringBuilder = new StringBuilder();
        final String[] characters = source.split("");
        int outIndex = 0;
        for (int i = 0; i < characters.length; ++i) {
            if (characters[i].equals("&") || characters[i].equals("§")) {
                if (i + 1 < characters.length) {
                    if (characters[i + 1].equals("r")) {
                        specialColors.setLength();
                    }
                    else {
                        specialColors.append(characters[i]);
                        specialColors.append(characters[i + 1]);
                    }
                    ++i;
                }
                else {
                    stringBuilder.append(colors[outIndex++]).append((CharSequence)specialColors).append(characters[i]);
                }
            }
            else {
                stringBuilder.append(colors[outIndex++]).append((CharSequence)specialColors).append(characters[i]);
            }
        }
        return stringBuilder.toString();
    }
    
    @Nonnull
    private static String withoutSpecialChar(@Nonnull final String source) {
        String workingString = source;
        for (final String color : IridiumColorAPI.SPECIAL_COLORS) {
            if (workingString.contains(color)) {
                workingString = workingString.replace(color, "");
            }
        }
        return workingString;
    }
    
    @Nonnull
    private static ChatColor[] createRainbow(final int step, final float saturation) {
        final ChatColor[] colors = new ChatColor[step];
        final double colorStep = 1.0 / step;
        for (int i = 0; i < step; ++i) {
            final Color color = Color.getHSBColor((float)(colorStep * i), saturation, saturation);
            if (IridiumColorAPI.SUPPORTS_RGB) {
                colors[i] = ChatColor.of(color);
            }
            else {
                colors[i] = getClosestColor(color);
            }
        }
        return colors;
    }
    
    @Nonnull
    private static ChatColor[] createGradient(@Nonnull final Color start, @Nonnull final Color end, final int step) {
        final ChatColor[] colors = new ChatColor[step];
        final int stepR = Math.abs(start.getRed() - end.getRed()) / (step - 1);
        final int stepG = Math.abs(start.getGreen() - end.getGreen()) / (step - 1);
        final int stepB = Math.abs(start.getBlue() - end.getBlue()) / (step - 1);
        final int[] direction = { (start.getRed() < end.getRed()) ? 1 : -1, (start.getGreen() < end.getGreen()) ? 1 : -1, (start.getBlue() < end.getBlue()) ? 1 : -1 };
        for (int i = 0; i < step; ++i) {
            final Color color = new Color(start.getRed() + stepR * i * direction[0], start.getGreen() + stepG * i * direction[1], start.getBlue() + stepB * i * direction[2]);
            if (IridiumColorAPI.SUPPORTS_RGB) {
                colors[i] = ChatColor.of(color);
            }
            else {
                colors[i] = getClosestColor(color);
            }
        }
        return colors;
    }
    
    @Nonnull
    private static ChatColor getClosestColor(final Color color) {
        Color nearestColor = null;
        double nearestDistance = 2.147483647E9;
        for (final Color constantColor : IridiumColorAPI.COLORS.keySet()) {
            final double distance = Math.pow(color.getRed() - constantColor.getRed(), 2.0) + Math.pow(color.getGreen() - constantColor.getGreen(), 2.0) + Math.pow(color.getBlue() - constantColor.getBlue(), 2.0);
            if (nearestDistance > distance) {
                nearestColor = constantColor;
                nearestDistance = distance;
            }
        }
        return IridiumColorAPI.COLORS.get(nearestColor);
    }
    
    private static int getVersion() {
        String version = Bukkit.getVersion();
        Validate.notEmpty(version, "Cannot get major Minecraft version from null or empty string");
        int index = version.lastIndexOf("MC:");
        if (index != -1) {
            version = version.substring(index + 4, version.length() - 1);
        }
        else if (version.endsWith("SNAPSHOT")) {
            index = version.indexOf(45);
            version = version.substring(0, index);
        }
        final int lastDot = version.lastIndexOf(46);
        if (version.indexOf(46) != lastDot) {
            version = version.substring(0, lastDot);
        }
        return Integer.parseInt(version.substring(2));
    }
    
    static {
        VERSION = getVersion();
        SUPPORTS_RGB = (IridiumColorAPI.VERSION >= 16);
        SPECIAL_COLORS = Arrays.asList("&l", "&n", "&o", "&k", "&m", "§l", "§n", "§o", "§k", "§m");
        COLORS = (Map)ImmutableMap.builder().put((Object)new Color(0), (Object)ChatColor.getByChar('0')).put((Object)new Color(170), (Object)ChatColor.getByChar('1')).put((Object)new Color(43520), (Object)ChatColor.getByChar('2')).put((Object)new Color(43690), (Object)ChatColor.getByChar('3')).put((Object)new Color(11141120), (Object)ChatColor.getByChar('4')).put((Object)new Color(11141290), (Object)ChatColor.getByChar('5')).put((Object)new Color(16755200), (Object)ChatColor.getByChar('6')).put((Object)new Color(11184810), (Object)ChatColor.getByChar('7')).put((Object)new Color(5592405), (Object)ChatColor.getByChar('8')).put((Object)new Color(5592575), (Object)ChatColor.getByChar('9')).put((Object)new Color(5635925), (Object)ChatColor.getByChar('a')).put((Object)new Color(5636095), (Object)ChatColor.getByChar('b')).put((Object)new Color(16733525), (Object)ChatColor.getByChar('c')).put((Object)new Color(16733695), (Object)ChatColor.getByChar('d')).put((Object)new Color(16777045), (Object)ChatColor.getByChar('e')).put((Object)new Color(16777215), (Object)ChatColor.getByChar('f')).build();
        PATTERNS = Arrays.asList(new GradientPattern(), new SolidPattern(), new RainbowPattern());
    }
}
