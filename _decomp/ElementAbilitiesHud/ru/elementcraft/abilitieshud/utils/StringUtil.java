// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.utils;

import java.util.regex.MatchResult;
import lombok.Generated;
import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import org.bukkit.ChatColor;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.Component;
import java.util.regex.Pattern;

public final class StringUtil
{
    private static final Pattern STRIP_COLOR_PATTERN;
    static Pattern GRADIENT_PATTERN;
    
    public static String componentToString(final Component component) {
        return LegacyComponentSerializer.legacySection().serialize(component);
    }
    
    public static boolean startsWithIgnoreCase(final String string, final String prefix) {
        return string != null && string.length() >= prefix.length() && string.regionMatches(true, 0, prefix, 0, prefix.length());
    }
    
    public static String colorize(final String source) {
        return setGradients(ChatColor.translateAlternateColorCodes('&', source).replaceAll("(?i)&#([\\dA-F])([\\dA-F])([\\dA-F])([\\dA-F])([\\dA-F])([\\dA-F])", "§x§$1§$2§$3§$4§$5§$6"));
    }
    
    public static String setGradients(final String message) {
        final Matcher gm = StringUtil.GRADIENT_PATTERN.matcher(message);
        return gm.replaceAll(mr -> makeGradient(mr.group(1), mr.group(3), mr.group(2)));
    }
    
    public static String string(final Object o) {
        return String.valueOf(o);
    }
    
    public static String getNumberFormat(final int amount) {
        return NumberFormat.getNumberInstance(Locale.US).format(amount);
    }
    
    public static String getNumberFormat(final double amount) {
        return NumberFormat.getNumberInstance(Locale.US).format(amount);
    }
    
    public static String makeGradient(final String from, final String to, String subject) {
        final int[] RGBfrom = { Integer.parseInt(from.substring(0, 2), 16), Integer.parseInt(from.substring(2, 4), 16), Integer.parseInt(from.substring(4, 6), 16) };
        final int[] RGBto = { Integer.parseInt(to.substring(0, 2), 16), Integer.parseInt(to.substring(2, 4), 16), Integer.parseInt(to.substring(4, 6), 16) };
        final String pure = StringUtil.STRIP_COLOR_PATTERN.matcher(subject).replaceAll("");
        final int rStep = (RGBto[0] - RGBfrom[0]) / (pure.length() - 1);
        final int gStep = (RGBto[1] - RGBfrom[1]) / (pure.length() - 1);
        final int bStep = (RGBto[2] - RGBfrom[2]) / (pure.length() - 1);
        final RGBCode rgb = new RGBCode(RGBfrom[0], RGBfrom[1], RGBfrom[2]);
        int offset = 0;
        final Map<Integer, List<ChatColor>> formats = new HashMap<Integer, List<ChatColor>>();
        subject = subject.replaceAll("(?i)[&§][a-f\\d]", "");
        final Matcher fm = Pattern.compile("[&§]([k-or])").matcher(subject.toLowerCase());
        while (fm.find()) {
            final int pos = fm.start() - offset;
            formats.putIfAbsent(pos, new ArrayList<ChatColor>());
            formats.get(pos).add(ChatColor.getByChar(fm.group(1)));
            offset += 2;
        }
        final StringBuilder result = new StringBuilder();
        final StringBuilder formatPrefix = new StringBuilder();
        for (int i = 0; i < pure.length(); ++i) {
            final List<ChatColor> ffs = formats.getOrDefault(i, new ArrayList<ChatColor>());
            for (final ChatColor cc : ffs) {
                if (cc == ChatColor.RESET) {
                    formatPrefix.setLength();
                }
                else {
                    formatPrefix.append(cc);
                }
            }
            if (i > 0) {
                rgb.add(rStep, gStep, bStep);
            }
            result.append(rgb.getHex('§')).append((CharSequence)formatPrefix).append(pure.charAt(i));
        }
        return result.toString();
    }
    
    @Generated
    private StringUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        STRIP_COLOR_PATTERN = Pattern.compile("(?i)[§&][\\dA-FK-ORX]");
        StringUtil.GRADIENT_PATTERN = Pattern.compile("(?i)\\{#([\\dA-F]{6})->}(.+?)\\{<-#([\\dA-F]{6})}");
    }
}
