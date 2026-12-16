// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.color;

import eu.decentsoftware.holograms.api.utils.color.patterns.RainbowPattern;
import eu.decentsoftware.holograms.api.utils.color.patterns.SolidPattern;
import eu.decentsoftware.holograms.api.utils.color.patterns.GradientPattern;
import com.google.common.collect.ImmutableMap;
import eu.decentsoftware.holograms.api.Settings;
import java.util.Arrays;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import java.util.Iterator;
import javax.annotation.Nonnull;
import eu.decentsoftware.holograms.api.utils.color.patterns.Pattern;
import net.md_5.bungee.api.ChatColor;
import java.awt.Color;
import java.util.Map;
import eu.decentsoftware.holograms.api.utils.color.caching.LruCache;
import java.util.List;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectMethod;

public class IridiumColorAPI
{
    private static final ReflectMethod METHOD_OF;
    public static final List<String> SPECIAL_COLORS;
    private static final LruCache LRU_CACHE;
    private static final Map<Color, ChatColor> COLORS;
    private static final List<Pattern> PATTERNS;
    
    @Nonnull
    public static String process(@Nonnull String string) {
        final String result = IridiumColorAPI.LRU_CACHE.getResult(string);
        if (result != null) {
            return result;
        }
        final String input = string;
        for (final Pattern pattern : IridiumColorAPI.PATTERNS) {
            string = pattern.process(string);
        }
        string = ChatColor.translateAlternateColorCodes('&', string);
        IridiumColorAPI.LRU_CACHE.put(input, string);
        return string;
    }
    
    @Nonnull
    public static List<String> process(@Nonnull final List<String> strings) {
        strings.replaceAll(IridiumColorAPI::process);
        return strings;
    }
    
    @Nonnull
    public static String color(@Nonnull final String string, @Nonnull final Color color) {
        return (Version.supportsHex() ? IridiumColorAPI.METHOD_OF.invokeStatic(color) : getClosestColor(color)) + string;
    }
    
    @Nonnull
    public static String color(@Nonnull String string, @Nonnull final Color start, @Nonnull final Color end) {
        final StringBuilder specialColors = new StringBuilder();
        for (final String color : IridiumColorAPI.SPECIAL_COLORS) {
            if (string.contains(color)) {
                specialColors.append(color);
                string = string.replace(color, "");
            }
        }
        final StringBuilder stringBuilder = new StringBuilder();
        final ChatColor[] colors = createGradient(start, end, string.length());
        final String[] characters = string.split("");
        for (int i = 0; i < string.length(); ++i) {
            stringBuilder.append(colors[i]).append((CharSequence)specialColors).append(characters[i]);
        }
        return stringBuilder.toString();
    }
    
    @Nonnull
    public static String rainbow(@Nonnull String string, final float saturation) {
        final StringBuilder specialColors = new StringBuilder();
        for (final String color : IridiumColorAPI.SPECIAL_COLORS) {
            if (string.contains(color)) {
                specialColors.append(color);
                string = string.replace(color, "");
            }
        }
        final StringBuilder stringBuilder = new StringBuilder();
        final ChatColor[] colors = createRainbow(string.length(), saturation);
        final String[] characters = string.split("");
        for (int i = 0; i < string.length(); ++i) {
            stringBuilder.append(colors[i]).append((CharSequence)specialColors).append(characters[i]);
        }
        return stringBuilder.toString();
    }
    
    @Nonnull
    public static ChatColor getColor(@Nonnull final String string) {
        return Version.supportsHex() ? IridiumColorAPI.METHOD_OF.invokeStatic(new Color(Integer.parseInt(string, 16))) : getClosestColor(new Color(Integer.parseInt(string, 16)));
    }
    
    @Nonnull
    public static String stripColorFormatting(@Nonnull final String string) {
        return string.replaceAll("[&§][a-f0-9lnokm]|<[/]?\\w{5,8}(:[0-9A-F]{6})?>", "");
    }
    
    @Nonnull
    private static ChatColor[] createRainbow(final int step, final float saturation) {
        final ChatColor[] colors = new ChatColor[step];
        final double colorStep = 1.0 / step;
        for (int i = 0; i < step; ++i) {
            final Color color = Color.getHSBColor((float)(colorStep * i), saturation, saturation);
            if (Version.supportsHex()) {
                colors[i] = IridiumColorAPI.METHOD_OF.invokeStatic(color);
            }
            else {
                colors[i] = getClosestColor(color);
            }
        }
        return colors;
    }
    
    @Nonnull
    private static ChatColor[] createGradient(@Nonnull final Color start, @Nonnull final Color end, final int step) {
        if (step <= 1) {
            return new ChatColor[] { ChatColor.WHITE, ChatColor.WHITE, ChatColor.WHITE };
        }
        final ChatColor[] colors = new ChatColor[step];
        final int stepR = Math.abs(start.getRed() - end.getRed()) / (step - 1);
        final int stepG = Math.abs(start.getGreen() - end.getGreen()) / (step - 1);
        final int stepB = Math.abs(start.getBlue() - end.getBlue()) / (step - 1);
        final int[] direction = { (start.getRed() < end.getRed()) ? 1 : -1, (start.getGreen() < end.getGreen()) ? 1 : -1, (start.getBlue() < end.getBlue()) ? 1 : -1 };
        for (int i = 0; i < step; ++i) {
            final Color color = new Color(start.getRed() + stepR * i * direction[0], start.getGreen() + stepG * i * direction[1], start.getBlue() + stepB * i * direction[2]);
            if (Version.supportsHex()) {
                colors[i] = IridiumColorAPI.METHOD_OF.invokeStatic(color);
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
    
    static {
        METHOD_OF = new ReflectMethod(ChatColor.class, "of", (Class<?>[])new Class[] { Color.class });
        SPECIAL_COLORS = Arrays.asList("&l", "&n", "&o", "&k", "&m");
        LRU_CACHE = new LruCache(Settings.DEFAULT_LRU_CACHE_SIZE);
        COLORS = (Map)ImmutableMap.builder().put((Object)new Color(0), (Object)ChatColor.getByChar('0')).put((Object)new Color(170), (Object)ChatColor.getByChar('1')).put((Object)new Color(43520), (Object)ChatColor.getByChar('2')).put((Object)new Color(43690), (Object)ChatColor.getByChar('3')).put((Object)new Color(11141120), (Object)ChatColor.getByChar('4')).put((Object)new Color(11141290), (Object)ChatColor.getByChar('5')).put((Object)new Color(16755200), (Object)ChatColor.getByChar('6')).put((Object)new Color(11184810), (Object)ChatColor.getByChar('7')).put((Object)new Color(5592405), (Object)ChatColor.getByChar('8')).put((Object)new Color(5592575), (Object)ChatColor.getByChar('9')).put((Object)new Color(5635925), (Object)ChatColor.getByChar('a')).put((Object)new Color(5636095), (Object)ChatColor.getByChar('b')).put((Object)new Color(16733525), (Object)ChatColor.getByChar('c')).put((Object)new Color(16733695), (Object)ChatColor.getByChar('d')).put((Object)new Color(16777045), (Object)ChatColor.getByChar('e')).put((Object)new Color(16777215), (Object)ChatColor.getByChar('f')).build();
        PATTERNS = Arrays.asList(new GradientPattern(), new SolidPattern(), new RainbowPattern());
    }
}
