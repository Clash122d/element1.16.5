// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import net.ess3.provider.AbstractChatEvent;
import java.util.Collection;
import org.bukkit.Color;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.Locale;
import java.util.EnumSet;
import net.ess3.api.IUser;
import org.bukkit.ChatColor;
import java.util.Set;
import java.util.regex.Pattern;

public final class FormatUtil
{
    public static final Pattern IPPATTERN;
    private static final Set<ChatColor> COLORS;
    private static final Set<ChatColor> FORMATS;
    private static final Set<ChatColor> MAGIC;
    private static final Pattern STRIP_ALL_PATTERN;
    private static final Pattern STRIP_RGB_PATTERN;
    private static final Pattern REPLACE_ALL_PATTERN;
    private static final Pattern REPLACE_ALL_RGB_PATTERN;
    private static final Pattern LOGCOLOR_PATTERN;
    private static final Pattern ANSI_CONTROL_PATTERN;
    private static final Pattern PAPER_CONTROL_PATTERN;
    
    private FormatUtil() {
    }
    
    public static String stripFormat(final String input) {
        if (input == null) {
            return null;
        }
        return ChatColor.stripColor(input);
    }
    
    public static String stripMiniFormat(final String input) {
        if (input == null) {
            return null;
        }
        return AdventureUtil.miniMessage().stripTags(input);
    }
    
    public static String stripEssentialsFormat(final String input) {
        if (input == null) {
            return null;
        }
        return stripColor(stripColor(input, FormatUtil.REPLACE_ALL_PATTERN), FormatUtil.REPLACE_ALL_RGB_PATTERN);
    }
    
    public static String stripAnsi(final String input) {
        if (input == null) {
            return null;
        }
        return stripColor(input, FormatUtil.ANSI_CONTROL_PATTERN);
    }
    
    public static String stripPaper(final String input) {
        if (input == null) {
            return null;
        }
        return stripColor(input, FormatUtil.PAPER_CONTROL_PATTERN);
    }
    
    public static String formatMessage(final IUser user, final String permBase, final String input) {
        if (input == null) {
            return null;
        }
        String message = formatString(user, permBase, input);
        if (!user.isAuthorized(permBase + ".url")) {
            message = blockURL(message);
        }
        return message;
    }
    
    public static String replaceFormat(final String input) {
        if (input == null) {
            return null;
        }
        return replaceColor(input, EnumSet.allOf(ChatColor.class), true);
    }
    
    static String replaceColor(final String input, final Set<ChatColor> supported, final boolean rgb) {
        final StringBuffer legacyBuilder = new StringBuffer();
        final Matcher legacyMatcher = FormatUtil.REPLACE_ALL_PATTERN.matcher(input);
    Label_0017:
        while (legacyMatcher.find()) {
            final boolean isEscaped = legacyMatcher.group(1) != null;
            if (!isEscaped) {
                final char code = legacyMatcher.group(2).toLowerCase(Locale.ROOT).charAt(0);
                for (final ChatColor color : supported) {
                    if (color.getChar() == code) {
                        legacyMatcher.appendReplacement(legacyBuilder, "§$2");
                        continue Label_0017;
                    }
                }
            }
            legacyMatcher.appendReplacement(legacyBuilder, "&$2");
        }
        legacyMatcher.appendTail(legacyBuilder);
        if (rgb) {
            final StringBuffer rgbBuilder = new StringBuffer();
            final Matcher rgbMatcher = FormatUtil.REPLACE_ALL_RGB_PATTERN.matcher(legacyBuilder.toString());
            while (rgbMatcher.find()) {
                final boolean isEscaped2 = rgbMatcher.group(1) != null;
                if (!isEscaped2) {
                    try {
                        final String hexCode = rgbMatcher.group(2);
                        rgbMatcher.appendReplacement(rgbBuilder, parseHexColor(hexCode));
                        continue;
                    }
                    catch (final NumberFormatException ex) {}
                }
                rgbMatcher.appendReplacement(rgbBuilder, "&#$2");
            }
            rgbMatcher.appendTail(rgbBuilder);
            return rgbBuilder.toString();
        }
        return legacyBuilder.toString();
    }
    
    public static String parseHexColor(String hexColor) throws NumberFormatException {
        if (VersionUtil.getServerBukkitVersion().isLowerThan(VersionUtil.v1_16_1_R01)) {
            throw new NumberFormatException("Cannot use RGB colors in versions < 1.16");
        }
        if (hexColor.startsWith("#")) {
            hexColor = hexColor.substring(1);
        }
        if (hexColor.length() != 6) {
            throw new NumberFormatException("Invalid hex length");
        }
        Color.fromRGB((int)Integer.decode("#" + hexColor));
        final StringBuilder assembledColorCode = new StringBuilder();
        assembledColorCode.append("§x");
        for (final char curChar : hexColor.toCharArray()) {
            assembledColorCode.append('§').append(curChar);
        }
        return assembledColorCode.toString();
    }
    
    static String stripColor(final String input, final Set<ChatColor> strip) {
        final StringBuffer builder = new StringBuffer();
        final Matcher matcher = FormatUtil.STRIP_ALL_PATTERN.matcher(input);
    Label_0016:
        while (matcher.find()) {
            final char code = matcher.group(1).toLowerCase(Locale.ROOT).charAt(0);
            for (final ChatColor color : strip) {
                if (color.getChar() == code) {
                    matcher.appendReplacement(builder, "");
                    continue Label_0016;
                }
            }
            matcher.appendReplacement(builder, "$0");
        }
        matcher.appendTail(builder);
        return builder.toString();
    }
    
    public static String unformatString(final String message) {
        if (message == null) {
            return null;
        }
        return unformatString(message, EnumSet.allOf(ChatColor.class), true);
    }
    
    public static String unformatString(final IUser user, final String permBase, final String message) {
        if (message == null) {
            return null;
        }
        return unformatString(message, getSupported(user, permBase), user.isAuthorized(permBase + ".rgb"));
    }
    
    public static String unformatString(String message, final EnumSet<ChatColor> supported, final boolean rgb) {
        if (message == null) {
            return null;
        }
        final StringBuffer rgbBuilder = new StringBuffer();
        final Matcher rgbMatcher = FormatUtil.STRIP_RGB_PATTERN.matcher(message);
        while (rgbMatcher.find()) {
            final String code = rgbMatcher.group(1).replace(String.valueOf('§'), "");
            if (rgb) {
                rgbMatcher.appendReplacement(rgbBuilder, "&#" + code);
            }
            else {
                rgbMatcher.appendReplacement(rgbBuilder, "");
            }
        }
        rgbMatcher.appendTail(rgbBuilder);
        message = rgbBuilder.toString();
        final StringBuffer builder = new StringBuffer();
        final Matcher matcher = FormatUtil.STRIP_ALL_PATTERN.matcher(message);
    Label_0129:
        while (matcher.find()) {
            final char code2 = matcher.group(1).toLowerCase(Locale.ROOT).charAt(0);
            for (final ChatColor color : supported) {
                if (color.getChar() == code2) {
                    matcher.appendReplacement(builder, "&" + code2);
                    continue Label_0129;
                }
            }
            matcher.appendReplacement(builder, "");
        }
        matcher.appendTail(builder);
        return builder.toString();
    }
    
    public static String formatString(final IUser user, final String permBase, String message) {
        if (message == null) {
            return null;
        }
        final EnumSet<ChatColor> supported = getSupported(user, permBase);
        final EnumSet<ChatColor> strip = EnumSet.complementOf(supported);
        final boolean rgb = user.isAuthorized(permBase + ".rgb");
        if (!strip.isEmpty()) {
            message = stripColor(message, strip);
        }
        if (!supported.isEmpty() || rgb) {
            message = replaceColor(message, supported, rgb);
        }
        return message;
    }
    
    private static EnumSet<ChatColor> getSupported(final IUser user, final String permBase) {
        final EnumSet<ChatColor> supported = EnumSet.noneOf(ChatColor.class);
        if (user.isAuthorized(permBase + ".color")) {
            supported.addAll((Collection<?>)FormatUtil.COLORS);
        }
        if (user.isAuthorized(permBase + ".format")) {
            supported.addAll((Collection<?>)FormatUtil.FORMATS);
        }
        if (user.isAuthorized(permBase + ".magic")) {
            supported.addAll((Collection<?>)FormatUtil.MAGIC);
        }
        for (final ChatColor chatColor : ChatColor.values()) {
            String colorName = chatColor.name();
            if (chatColor == ChatColor.MAGIC) {
                colorName = "obfuscated";
            }
            final String node = permBase + "." + colorName.toLowerCase(Locale.ROOT);
            if (user.isPermissionSet(node)) {
                if (user.isAuthorized(node)) {
                    supported.add(chatColor);
                }
                else {
                    supported.remove(chatColor);
                }
            }
        }
        return supported;
    }
    
    public static String stripLogColorFormat(final String input) {
        if (input == null) {
            return null;
        }
        return stripColor(input, FormatUtil.LOGCOLOR_PATTERN);
    }
    
    static String stripColor(final String input, final Pattern pattern) {
        return pattern.matcher(input).replaceAll("");
    }
    
    public static String lastCode(final String input) {
        final int pos = input.lastIndexOf(167);
        if (pos == -1 || pos + 1 == input.length()) {
            return "";
        }
        return input.substring(pos, pos + 2);
    }
    
    static String blockURL(final String input) {
        if (input == null) {
            return null;
        }
        String text;
        for (text = AbstractChatEvent.URL_PATTERN.matcher(input).replaceAll("$1 $2"); AbstractChatEvent.URL_PATTERN.matcher(text).find(); text = AbstractChatEvent.URL_PATTERN.matcher(text).replaceAll("$1 $2")) {}
        return text;
    }
    
    public static boolean validIP(final String ipAddress) {
        return FormatUtil.IPPATTERN.matcher(ipAddress).matches();
    }
    
    static {
        IPPATTERN = Pattern.compile("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$");
        COLORS = EnumSet.of(ChatColor.BLACK, ChatColor.DARK_BLUE, ChatColor.DARK_GREEN, ChatColor.DARK_AQUA, ChatColor.DARK_RED, ChatColor.DARK_PURPLE, ChatColor.GOLD, ChatColor.GRAY, ChatColor.DARK_GRAY, ChatColor.BLUE, ChatColor.GREEN, ChatColor.AQUA, ChatColor.RED, ChatColor.LIGHT_PURPLE, ChatColor.YELLOW, ChatColor.WHITE);
        FORMATS = EnumSet.of(ChatColor.BOLD, ChatColor.STRIKETHROUGH, ChatColor.UNDERLINE, ChatColor.ITALIC, ChatColor.RESET);
        MAGIC = EnumSet.of(ChatColor.MAGIC);
        STRIP_ALL_PATTERN = Pattern.compile("§+([0-9a-fk-orA-FK-OR])");
        STRIP_RGB_PATTERN = Pattern.compile("§x((?:§[0-9a-fA-F]){6})");
        REPLACE_ALL_PATTERN = Pattern.compile("(&)?&([0-9a-fk-orA-FK-OR])");
        REPLACE_ALL_RGB_PATTERN = Pattern.compile("(&)?&#([0-9a-fA-F]{6})");
        LOGCOLOR_PATTERN = Pattern.compile("\\x1B\\[([0-9]{1,2}(;[0-9]{1,2})?)?[m|K]");
        ANSI_CONTROL_PATTERN = Pattern.compile("[\\x1B\\x9B][\\[\\]()#;?]*(?:(?:(?:;[-a-zA-Z\\d/#&.:=?%@~_]+)*|[a-zA-Z\\d]+(?:;[-a-zA-Z\\d/#&.:=?%@~_]*)*)?\\x07|(?:\\d{1,4}(?:;\\d{0,4})*)?[\\dA-PR-TZcf-nq-uy=><~])");
        PAPER_CONTROL_PATTERN = Pattern.compile("(?i)\u007f[0-9A-FK-ORX]");
    }
}
