// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Colors;

import java.util.HashMap;
import java.util.Random;
import java.util.Collection;
import org.bukkit.Color;
import java.util.Collections;
import java.util.ArrayList;
import java.util.HashSet;
import org.bukkit.ChatColor;
import net.Zrips.CMILib.CMILibConfig;
import java.util.List;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import net.Zrips.CMILib.Version.Version;
import java.util.regex.Pattern;
import java.util.TreeMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CMIChatColor
{
    private static final Map<Character, CMIChatColor> BY_CHAR;
    private static final Map<String, CMIChatColor> BY_NAME;
    private static final LinkedHashMap<String, CMIChatColor> CUSTOM_BY_NAME;
    private static final Map<String, CMIChatColor> CUSTOM_BY_HEX;
    private static final TreeMap<String, CMIChatColor> CUSTOM_BY_RGB;
    public static final String colorReplacerPlaceholder = "\uff06";
    public static final String hexSymbol = "#";
    public static final String colorHexReplacerPlaceholder = "{\uff06#";
    public static final String colorFontPrefix = "{@";
    public static final String colorCodePrefix = "{#";
    public static final String colorCodeSuffix = "}";
    public static final String hexColorRegex = "(\\{#)([0-9A-Fa-f]{6}|[0-9A-Fa-f]{3})(\\})";
    public static final Pattern cleanOfficialColorRegexPattern;
    public static final Pattern cleanQuirkyHexColorRegexPattern;
    public static final Pattern hexColorRegexPattern;
    public static final Pattern hexColorRegexPatternLast;
    public static final Pattern hexDeColorNamePattern;
    public static final String ColorNameRegex = "(\\{#)([a-zA-Z_]{3,})(\\})";
    public static final Pattern hexColorNamePattern;
    public static final Pattern hexColorNamePatternLast;
    public static final String ColorFontRegex = "(\\{@)([a-zA-Z_]{3,})(\\})";
    public static final Pattern gradientPattern;
    public static final String hexColorDecolRegex = "(&x)(&[0-9A-Fa-f]){6}";
    public static final Pattern postGradientPattern;
    public static final Pattern post2GradientPattern;
    public static final Pattern fullPattern;
    public static final Pattern formatPattern;
    public static final CMIChatColor BLACK;
    public static final CMIChatColor DARK_BLUE;
    public static final CMIChatColor DARK_GREEN;
    public static final CMIChatColor DARK_AQUA;
    public static final CMIChatColor DARK_RED;
    public static final CMIChatColor DARK_PURPLE;
    public static final CMIChatColor GOLD;
    public static final CMIChatColor GRAY;
    public static final CMIChatColor DARK_GRAY;
    public static final CMIChatColor BLUE;
    public static final CMIChatColor GREEN;
    public static final CMIChatColor AQUA;
    public static final CMIChatColor RED;
    public static final CMIChatColor LIGHT_PURPLE;
    public static final CMIChatColor YELLOW;
    public static final CMIChatColor WHITE;
    public static final CMIChatColor OBFUSCATED;
    public static final CMIChatColor BOLD;
    public static final CMIChatColor STRIKETHROUGH;
    public static final CMIChatColor UNDERLINE;
    public static final CMIChatColor ITALIC;
    public static final CMIChatColor RESET;
    public static final CMIChatColor HEX;
    private char c;
    private boolean color;
    private boolean isReset;
    private Pattern pattern;
    private int redChannel;
    private int greenChannel;
    private int blueChannel;
    private String hexCode;
    private String name;
    
    private static String charEscape(final String s) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            final char ch = s.charAt(i);
            switch (ch) {
                case '\"': {
                    sb.append("\\\"");
                    break;
                }
                case '\n': {
                    sb.append("\\n");
                    break;
                }
                case '\\': {
                    sb.append("\\\\");
                    break;
                }
                case '\b': {
                    sb.append("\\b");
                    break;
                }
                case '\f': {
                    sb.append("\\f");
                    break;
                }
                case '\r': {
                    sb.append("\\r");
                    break;
                }
                case '\t': {
                    sb.append("\\t");
                    break;
                }
                case '/': {
                    sb.append("/");
                    break;
                }
                default: {
                    if ((ch >= '\0' && ch <= '\u001f') || (ch >= '\u007f' && ch <= '\u009f') || (ch >= '\u2000' && ch <= '\u20ff')) {
                        final String ss = Integer.toHexString(ch);
                        sb.append("\\u");
                        for (int k = 0; k < 4 - ss.length(); ++k) {
                            sb.append('0');
                        }
                        sb.append(ss.toUpperCase());
                        break;
                    }
                    sb.append(ch);
                    break;
                }
            }
        }
        return sb.toString();
    }
    
    private static String escape(final String text) {
        return text.replace("#", "\\#").replace("{", "\\{").replace("}", "\\}");
    }
    
    public CMIChatColor(final String name, final char c, final int red, final int green, final int blue) {
        this(name, c, true, false, red, green, blue);
    }
    
    public CMIChatColor(final String hex) {
        this(null, hex);
    }
    
    public CMIChatColor(final String name, String hex) {
        this.c = '\n';
        this.color = true;
        this.isReset = false;
        this.pattern = null;
        this.redChannel = -1;
        this.greenChannel = -1;
        this.blueChannel = -1;
        this.hexCode = null;
        if (hex == null) {
            return;
        }
        if (hex.startsWith("{#")) {
            hex = hex.substring("{#".length());
        }
        if (hex.endsWith("}")) {
            hex = hex.substring(0, hex.length() - "}".length());
        }
        if (hex.startsWith("#")) {
            hex = hex.substring(1);
        }
        if (hex.length() == 3 || hex.length() == 6) {
            this.hexCode = hex;
        }
        this.name = name;
        try {
            if (this.hexCode != null) {
                this.redChannel = Integer.valueOf(this.hexCode.substring(0, 2), 16);
                this.greenChannel = Integer.valueOf(this.hexCode.substring(2, 4), 16);
                this.blueChannel = Integer.parseInt(this.hexCode.substring(4, 6), 16);
            }
        }
        catch (final Throwable e) {
            this.redChannel = -1;
            this.greenChannel = -1;
            this.blueChannel = -1;
            this.hexCode = null;
        }
    }
    
    public CMIChatColor(final String name, final char c, final Boolean color) {
        this(name, c, color, false);
    }
    
    public CMIChatColor(final String name, final char c, final Boolean color, final Boolean reset) {
        this(name, c, color, reset, -1, -1, -1);
    }
    
    public CMIChatColor(final String name, final char c, final Boolean color, final Boolean reset, final int red, final int green, final int blue) {
        this.c = '\n';
        this.color = true;
        this.isReset = false;
        this.pattern = null;
        this.redChannel = -1;
        this.greenChannel = -1;
        this.blueChannel = -1;
        this.hexCode = null;
        this.name = name;
        this.c = c;
        this.color = color;
        this.isReset = reset;
        this.pattern = Pattern.compile("(?i)(&[" + c + "])");
        this.redChannel = red;
        this.greenChannel = green;
        this.blueChannel = blue;
        if (Version.isCurrentLower(Version.v1_16_R1) && name.equalsIgnoreCase("Hex")) {
            return;
        }
        CMIChatColor.BY_CHAR.put(c, this);
        CMIChatColor.BY_NAME.put(this.getName().toLowerCase().replace("_", ""), this);
    }
    
    public boolean isValid() {
        return this.c != '\n' || this.getHex() != null || this.name != null || (this.blueChannel > -1 && this.greenChannel > -1 && this.redChannel > -1);
    }
    
    public static String processGradient(String text) {
        final Matcher gradientMatch = CMIChatColor.gradientPattern.matcher(text);
        while (gradientMatch.find()) {
            final String fullmatch = gradientMatch.group();
            final CMIChatColor c1 = getColor("{#" + gradientMatch.group(2).replace("#", "") + "}");
            final CMIChatColor c2 = getColor("{#" + gradientMatch.group(5).replace("#", "") + "}");
            if (c1 != null) {
                if (c2 == null) {
                    continue;
                }
                String gtext = gradientMatch.group(3);
                final boolean continuous = !gradientMatch.group(6).isEmpty();
                final StringBuilder updated = new StringBuilder();
                final Set<CMIChatColor> formats = getFormats(gtext);
                gtext = stripColor(gtext);
                for (int i = 0; i < gtext.length(); ++i) {
                    final char ch = gtext.charAt(i);
                    int length = gtext.length();
                    length = ((length < 2) ? 2 : length);
                    final double percent = i * 100.0 / (length - 1);
                    final CMIChatColor mix = mixColors(c1, c2, percent);
                    updated.append("{#" + mix.getHex() + "}");
                    if (!formats.isEmpty()) {
                        for (final CMIChatColor one : formats) {
                            updated.append("&" + one.getChar());
                        }
                    }
                    final int codePoint = Character.codePointAt(gtext, i);
                    if (codePoint > 127) {
                        if (Character.isSurrogate(ch)) {
                            updated.append("" + ch + gtext.charAt(i + 1));
                            ++i;
                        }
                        else {
                            updated.append("" + ch);
                        }
                    }
                    else {
                        updated.append(String.valueOf(ch));
                    }
                }
                if (continuous) {
                    updated.append("{#" + gradientMatch.group(5).replace("#", "") + ">" + "}");
                }
                text = text.replace(fullmatch, updated.toString());
                if (!continuous) {
                    continue;
                }
                text = processGradient(text);
            }
        }
        return text;
    }
    
    public static List<String> translate(final List<String> lines) {
        for (int i = 0; i < lines.size(); ++i) {
            lines.set(i, translate(lines.get(i)));
        }
        return lines;
    }
    
    public static String translate(String text) {
        if (text == null) {
            return null;
        }
        text = processGradient(text);
        if (text.contains("{#")) {
            final Matcher match = CMIChatColor.hexColorRegexPattern.matcher(text);
            while (match.find()) {
                final String string = match.group();
                if (Version.isCurrentLower(Version.v1_16_R1)) {
                    String copy = string;
                    copy = copy.substring(2, copy.length() - 1);
                    if (copy.length() == 3) {
                        final StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < copy.length(); ++i) {
                            sb.append(copy.charAt(i) + "" + copy.charAt(i));
                        }
                        copy = sb.toString();
                    }
                    copy = getClosestVanilla(copy);
                    text = text.replace(string, copy);
                }
                else {
                    final StringBuilder magic = new StringBuilder("§x");
                    for (final char c : string.substring(2, string.length() - 1).toCharArray()) {
                        magic.append('§').append(c);
                        if (string.substring(2, string.length() - 1).length() == 3) {
                            magic.append('§').append(c);
                        }
                    }
                    text = text.replace(string, magic.toString());
                }
            }
            final Matcher nameMatch = CMIChatColor.hexColorNamePattern.matcher(text);
            while (nameMatch.find()) {
                final String string2 = nameMatch.group(2);
                final CMIChatColor cn = getByCustomName(string2.toLowerCase().replace("_", ""));
                if (cn == null) {
                    continue;
                }
                final String gex = cn.getHex();
                final StringBuilder magic2 = new StringBuilder("§x");
                for (final char c2 : gex.toCharArray()) {
                    magic2.append('§').append(c2);
                }
                text = text.replace(nameMatch.group(), magic2.toString());
            }
        }
        if (CMILibConfig.QuirkyHex && text.contains("&#")) {
            final Matcher match = CMIChatColor.cleanQuirkyHexColorRegexPattern.matcher(text);
            while (match.find()) {
                final String string = match.group();
                if (Version.isCurrentLower(Version.v1_16_R1)) {
                    String copy = string;
                    copy = copy.substring(2, copy.length());
                    if (copy.length() == 3) {
                        final StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < copy.length(); ++i) {
                            sb.append(copy.charAt(i) + "" + copy.charAt(i));
                        }
                        copy = sb.toString();
                    }
                    copy = getClosestVanilla(copy);
                    text = text.replace(string, copy);
                }
                else {
                    final StringBuilder magic = new StringBuilder("§x");
                    final String shorten = string.substring(2, string.length());
                    for (final char c3 : shorten.toCharArray()) {
                        magic.append('§').append(c3);
                        if (shorten.length() == 3) {
                            magic.append('§').append(c3);
                        }
                    }
                    text = text.replace(string, magic.toString());
                }
            }
        }
        if (CMILibConfig.OfficialHex && text.contains("#")) {
            final Matcher match = CMIChatColor.cleanOfficialColorRegexPattern.matcher(text);
            while (match.find()) {
                final String string = match.group();
                if (Version.isCurrentLower(Version.v1_16_R1)) {
                    String copy = string;
                    copy = copy.substring(1, copy.length());
                    if (copy.length() == 3) {
                        final StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < copy.length(); ++i) {
                            sb.append(copy.charAt(i) + "" + copy.charAt(i));
                        }
                        copy = sb.toString();
                    }
                    copy = getClosestVanilla(copy);
                    text = text.replace(string, copy);
                }
                else {
                    final StringBuilder magic = new StringBuilder("§x");
                    final String shorten = string.substring(1, string.length());
                    for (final char c3 : shorten.toCharArray()) {
                        magic.append('§').append(c3);
                        if (shorten.length() == 3) {
                            magic.append('§').append(c3);
                        }
                    }
                    text = text.replace(string, magic.toString());
                }
            }
        }
        return ChatColor.translateAlternateColorCodes('&', text);
    }
    
    public static String convertNamedHex(String text) {
        if (text == null) {
            return null;
        }
        text = processGradient(text);
        if (text.contains("{#")) {
            final Matcher nameMatch = CMIChatColor.hexColorNamePattern.matcher(text);
            while (nameMatch.find()) {
                final String string = nameMatch.group(2);
                final CMIChatColor cn = getByCustomName(string.toLowerCase().replace("_", ""));
                if (cn == null) {
                    continue;
                }
                final String gex = cn.getHex();
                final StringBuilder magic = new StringBuilder("{#");
                for (final char c : gex.toCharArray()) {
                    magic.append('&').append(c);
                }
                magic.append("}");
                text = text.replace(nameMatch.group(), magic.toString());
            }
        }
        return text;
    }
    
    public static String applyEqualGradient(String text, final List<CMIChatColor> gradients) {
        if (gradients == null || gradients.isEmpty()) {
            return text;
        }
        final int size = text.length() / gradients.size();
        final StringBuilder messageWithGradient = new StringBuilder();
        messageWithGradient.append(gradients.get(0).getFormatedHex(">"));
        for (int y = 0; y <= gradients.size() - 1; ++y) {
            if (y > 0 && size > 0) {
                messageWithGradient.append(gradients.get(y).getFormatedHex("<>"));
            }
            for (int i = 0; i < size; ++i) {
                messageWithGradient.append(text.charAt(0));
                text = text.substring(1);
            }
        }
        messageWithGradient.append(text + gradients.get(gradients.size() - 1).getFormatedHex("<"));
        return messageWithGradient.toString();
    }
    
    @Deprecated
    public static String translateAlternateColorCodes(final String text) {
        return translate(text);
    }
    
    public static String colorize(final String text) {
        if (text == null) {
            return null;
        }
        return translate(text);
    }
    
    public static String simpleFlaten(final String text) {
        return text.replace("&", "\uff06").replace("{#", "{\uff06#");
    }
    
    public static String flaten(final String text) {
        return deColorize(text, true).replace("&", "\uff06").replace("{#", "{\uff06#");
    }
    
    public static String deColorize(final String text) {
        return deColorize(text, true);
    }
    
    public static String deColorize(String text, final boolean colorizeBeforeDe) {
        if (text == null) {
            return null;
        }
        if (colorizeBeforeDe) {
            text = translate(text);
        }
        text = text.replace("§", "&");
        if (text.contains("&x")) {
            final Matcher match = CMIChatColor.hexDeColorNamePattern.matcher(text);
            while (match.find()) {
                final String reg = match.group(3).replace("&", "");
                final CMIChatColor custom = CMIChatColor.CUSTOM_BY_HEX.get(reg.toLowerCase());
                if (custom != null) {
                    text = text.replace(match.group(), "{#" + custom.getName().toLowerCase().replace("_", "") + "}");
                }
                else {
                    text = text.replace(match.group(), "{#" + reg + "}");
                }
            }
        }
        return text;
    }
    
    public static List<String> deColorize(final List<String> lore) {
        for (int i = 0; i < lore.size(); ++i) {
            lore.set(i, deColorize(lore.get(i)));
        }
        return lore;
    }
    
    public static String stripColor(String text) {
        if (text == null) {
            return null;
        }
        text = translate(text);
        return ChatColor.stripColor(text);
    }
    
    public static String stripHexColor(String message) {
        message = translate(message);
        Matcher match = CMIChatColor.hexColorRegexPattern.matcher(message);
        while (match.find()) {
            final String string = match.group();
            message = message.replace(string, "");
        }
        if (message.contains("&x") || message.contains("§x")) {
            match = CMIChatColor.hexDeColorNamePattern.matcher(message);
            while (match.find()) {
                final String string = match.group();
                message = message.replace(string, "");
            }
        }
        return message;
    }
    
    public static String getLastColors(String text) {
        if (text == null) {
            return null;
        }
        text = deColorize(text);
        Matcher match = CMIChatColor.hexColorRegexPatternLast.matcher(text);
        if (match.find()) {
            final String colorByHex = match.group(0);
            if (text.endsWith(colorByHex)) {
                return colorByHex;
            }
            final String[] split = text.split(escape(colorByHex), 2);
            if (split == null) {
                return colorByHex;
            }
            final String last = getLastColors(split[1]);
            return (last == null || last.isEmpty()) ? colorByHex : last;
        }
        else {
            match = CMIChatColor.hexColorNamePatternLast.matcher(text);
            if (!match.find()) {
                return ChatColor.getLastColors(translate(text));
            }
            final String colorByName = match.group();
            if (text.endsWith(colorByName)) {
                return colorByName;
            }
            final String[] split = text.split(escape(colorByName), 2);
            if (split == null) {
                return colorByName;
            }
            final String last = getLastColors(split[1]);
            return (last == null || last.isEmpty()) ? colorByName : last;
        }
    }
    
    public String getColorCode() {
        if (this.hexCode != null) {
            return "{#" + this.hexCode + "}";
        }
        return "&" + this.c;
    }
    
    public String getBukkitColorCode() {
        if (this.hexCode != null) {
            return translate("{#" + this.hexCode + "}");
        }
        return "§" + this.c;
    }
    
    @Override
    public String toString() {
        return this.getBukkitColorCode();
    }
    
    public char getChar() {
        return this.c;
    }
    
    public void setChar(final char c) {
        this.c = c;
    }
    
    public boolean isColor() {
        return this.color;
    }
    
    public boolean isFormat() {
        return !this.color && !this.isReset;
    }
    
    public boolean isReset() {
        return this.isReset;
    }
    
    public ChatColor getColor() {
        return ChatColor.getByChar(this.getChar());
    }
    
    public static Set<CMIChatColor> getFormats(String text) {
        text = text.replace("§", "&");
        final Set<CMIChatColor> formats = new HashSet<CMIChatColor>();
        final Matcher match = CMIChatColor.formatPattern.matcher(text);
        while (match.find()) {
            final String string = match.group();
            final CMIChatColor format = getFormat(string);
            if (format != null && format.isFormat()) {
                formats.add(format);
            }
        }
        return formats;
    }
    
    public static CMIChatColor getFormat(String text) {
        if (text == null) {
            return null;
        }
        final String or = deColorize(text);
        text = text.replace("§", "&");
        if (text.length() > 1) {
            final String formated = text.toLowerCase().replace("_", "");
            CMIChatColor got = CMIChatColor.BY_NAME.get(formated);
            if (got != null) {
                return got;
            }
            got = CMIChatColor.CUSTOM_BY_NAME.get(formated);
            if (got != null) {
                return got;
            }
        }
        if (or.length() > 1 && String.valueOf(or.charAt(or.length() - 2)).equalsIgnoreCase("&")) {
            text = text.substring(text.length() - 1, text.length());
            for (final Map.Entry<Character, CMIChatColor> one : CMIChatColor.BY_CHAR.entrySet()) {
                if (String.valueOf(one.getKey()).equalsIgnoreCase(text)) {
                    return one.getValue().isFormat() ? one.getValue() : null;
                }
            }
        }
        return null;
    }
    
    public static CMIChatColor getColor(String text) {
        if (text == null) {
            return null;
        }
        final String or = deColorize(text);
        if (or.contains("{#")) {
            Matcher match = CMIChatColor.hexColorRegexPatternLast.matcher(or);
            if (match.find()) {
                return new CMIChatColor(match.group(2));
            }
            match = CMIChatColor.hexColorNamePatternLast.matcher(or);
            if (match.find()) {
                return getByCustomName(match.group(2));
            }
        }
        text = deColorize(text).replace("&", "");
        if (text.length() > 1) {
            final String formated = text.toLowerCase().replace("_", "");
            CMIChatColor got = CMIChatColor.BY_NAME.get(formated);
            if (got != null) {
                return got;
            }
            got = CMIChatColor.CUSTOM_BY_NAME.get(formated);
            if (got != null) {
                return got;
            }
        }
        if (or.length() > 1 && String.valueOf(or.charAt(or.length() - 2)).equalsIgnoreCase("&")) {
            text = text.substring(text.length() - 1, text.length());
            for (final Map.Entry<Character, CMIChatColor> one : CMIChatColor.BY_CHAR.entrySet()) {
                if (String.valueOf(one.getKey()).equalsIgnoreCase(text)) {
                    return one.getValue();
                }
            }
        }
        final CMIChatColor hexColor = new CMIChatColor(text);
        if (hexColor.getHex() != null) {
            return hexColor;
        }
        return null;
    }
    
    public static CMIChatColor getRandomColor() {
        final List<CMIChatColor> ls = new ArrayList<CMIChatColor>();
        for (final Map.Entry<String, CMIChatColor> one : CMIChatColor.BY_NAME.entrySet()) {
            if (!one.getValue().isColor()) {
                continue;
            }
            ls.add(one.getValue());
        }
        Collections.shuffle(ls);
        return ls.get(0);
    }
    
    public Pattern getPattern() {
        return this.pattern;
    }
    
    public Color getRGBColor() {
        if (this.blueChannel < 0) {
            return null;
        }
        return Color.fromRGB(this.redChannel, this.greenChannel, this.blueChannel);
    }
    
    public java.awt.Color getJavaColor() {
        if (this.blueChannel < 0) {
            return null;
        }
        return new java.awt.Color(this.redChannel, this.greenChannel, this.blueChannel);
    }
    
    public String getHex() {
        return this.hexCode;
    }
    
    public String getFormatedHex() {
        return this.getFormatedHex(null);
    }
    
    public String getFormatedHex(final String subSuffix) {
        return "{#" + this.hexCode + ((subSuffix == null) ? "" : subSuffix) + "}";
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getCleanName() {
        return (this.name == null) ? this.getHex() : this.name.replace("_", "");
    }
    
    public static CMIChatColor getByCustomName(String name) {
        if (name.startsWith("{#")) {
            name = name.substring("{#".length());
        }
        if (name.endsWith("}")) {
            name = name.substring(0, name.length() - "}".length());
        }
        if (name.equalsIgnoreCase("random")) {
            final List<CMIChatColor> valuesList = new ArrayList<CMIChatColor>(CMIChatColor.CUSTOM_BY_NAME.values());
            final int randomIndex = new Random().nextInt(valuesList.size());
            return valuesList.get(randomIndex);
        }
        return CMIChatColor.CUSTOM_BY_NAME.get(name.toLowerCase().replace("_", ""));
    }
    
    public static CMIChatColor getByHex(String hex) {
        if (hex.startsWith("{#")) {
            hex = hex.substring("{#".length());
        }
        if (hex.endsWith("}")) {
            hex = hex.substring(0, hex.length() - "}".length());
        }
        return CMIChatColor.CUSTOM_BY_HEX.get(hex.toLowerCase().replace("_", ""));
    }
    
    public static Map<String, CMIChatColor> getByName() {
        return CMIChatColor.BY_NAME;
    }
    
    public static Map<String, CMIChatColor> getByCustomName() {
        return CMIChatColor.CUSTOM_BY_NAME;
    }
    
    public static String getHexFromCoord(int x, int y) {
        x = ((x < 0) ? 0 : ((x > 255) ? 255 : x));
        y = ((y < 0) ? 0 : ((y > 255) ? 255 : y));
        final int blue = (int)(255.0 - y * 255 * (1.0 + Math.sin(6.3 * x)) / 2.0);
        final int green = (int)(255.0 - y * 255 * (1.0 + Math.cos(6.3 * x)) / 2.0);
        final int red = (int)(255.0 - y * 255 * (1.0 - Math.sin(6.3 * x)) / 2.0);
        final StringBuilder hex = new StringBuilder().append(Integer.toHexString((red << 16) + (green << 8) + blue & 0xFFFFFF));
        while (hex.length() < 6) {
            hex.append("0" + (Object)hex);
        }
        return "#" + hex.toString();
    }
    
    public static String getHexRedGreenByPercent(final int percentage, final int parts) {
        final float percent = percentage * 33.0f / 100.0f / 100.0f;
        final java.awt.Color color = java.awt.Color.getHSBColor(percent, 1.0f, 1.0f);
        final StringBuilder hex = new StringBuilder().append(Integer.toHexString((color.getRed() << 16) + (color.getGreen() << 8) + color.getBlue() & 0xFFFFFF));
        while (hex.length() < 6) {
            hex.append("0" + (Object)hex);
        }
        return "#" + hex.toString();
    }
    
    public int getRed() {
        return this.redChannel;
    }
    
    public int getGreen() {
        return this.greenChannel;
    }
    
    public int getBlue() {
        return this.blueChannel;
    }
    
    public static CMIChatColor getClosest(String hex) {
        if (hex.startsWith("#")) {
            hex = hex.substring(1);
        }
        CMIChatColor closest = CMIChatColor.CUSTOM_BY_RGB.get(hex);
        if (closest != null) {
            return closest;
        }
        java.awt.Color c2 = null;
        try {
            c2 = new java.awt.Color(Integer.valueOf(hex.substring(0, 2), 16), Integer.valueOf(hex.substring(2, 4), 16), Integer.valueOf(hex.substring(4, 6), 16));
        }
        catch (final Throwable e) {
            return null;
        }
        double distance = Double.MAX_VALUE;
        for (final Map.Entry<String, CMIChatColor> one : CMIChatColor.CUSTOM_BY_HEX.entrySet()) {
            final java.awt.Color c3 = new java.awt.Color(Integer.valueOf(one.getValue().hexCode.substring(0, 2), 16), Integer.valueOf(one.getValue().hexCode.substring(2, 4), 16), Integer.valueOf(one.getValue().hexCode.substring(4, 6), 16));
            final int red1 = c3.getRed();
            final int red2 = c2.getRed();
            final int rmean = red1 + red2 >> 1;
            final int r = red1 - red2;
            final int g = c3.getGreen() - c2.getGreen();
            final int b = c3.getBlue() - c2.getBlue();
            final double dist = Math.sqrt(((512 + rmean) * r * r >> 8) + 4 * g * g + ((767 - rmean) * b * b >> 8));
            if (dist < distance) {
                closest = one.getValue();
                distance = dist;
            }
        }
        if (closest != null) {
            CMIChatColor.CUSTOM_BY_RGB.put(hex, closest);
            return closest;
        }
        CMIChatColor.CUSTOM_BY_RGB.put(hex, null);
        return null;
    }
    
    public static String getClosestVanilla(String hex) {
        try {
            if (hex.startsWith("#")) {
                hex = hex.substring(1);
            }
            final CMIChatColor old = CMIChatColor.CUSTOM_BY_HEX.get(hex);
            if (old != null && old.getChar() != '\n') {
                return "&" + old.getChar();
            }
            java.awt.Color c2 = null;
            try {
                c2 = new java.awt.Color(Integer.valueOf(hex.substring(0, 2), 16), Integer.valueOf(hex.substring(2, 4), 16), Integer.valueOf(hex.substring(4, 6), 16));
            }
            catch (final Throwable e) {
                return null;
            }
            double distance = Double.MAX_VALUE;
            CMIChatColor closest = null;
            for (final Map.Entry<Character, CMIChatColor> one : CMIChatColor.BY_CHAR.entrySet()) {
                if (!one.getValue().isColor()) {
                    continue;
                }
                final java.awt.Color c3 = new java.awt.Color(one.getValue().getRed(), one.getValue().getGreen(), one.getValue().getBlue());
                final int red1 = c3.getRed();
                final int red2 = c2.getRed();
                final int rmean = red1 + red2 >> 1;
                final int r = red1 - red2;
                final int g = c3.getGreen() - c2.getGreen();
                final int b = c3.getBlue() - c2.getBlue();
                final double dist = Math.sqrt(((512 + rmean) * r * r >> 8) + 4 * g * g + ((767 - rmean) * b * b >> 8));
                if (dist >= distance) {
                    continue;
                }
                closest = one.getValue();
                distance = dist;
            }
            if (closest != null) {
                if (old != null) {
                    old.setChar(closest.getChar());
                }
                else {
                    CMIChatColor.CUSTOM_BY_HEX.put(hex, closest);
                }
                return "&" + closest.getChar();
            }
        }
        catch (final Throwable ee) {
            ee.printStackTrace();
        }
        return null;
    }
    
    public CMIChatColor mixColors(final CMIChatColor color, final double percent) {
        return mixColors(this, color, percent);
    }
    
    public static CMIChatColor mixColors(final CMIChatColor color1, final CMIChatColor color2, double percent) {
        percent /= 100.0;
        final double inverse_percent = 1.0 - percent;
        final int redPart = (int)(color2.getRed() * percent + color1.getRed() * inverse_percent);
        final int greenPart = (int)(color2.getGreen() * percent + color1.getGreen() * inverse_percent);
        final int bluePart = (int)(color2.getBlue() * percent + color1.getBlue() * inverse_percent);
        final String hexCode = String.format("#%02x%02x%02x", redPart, greenPart, bluePart);
        return new CMIChatColor(hexCode);
    }
    
    static {
        BY_CHAR = new HashMap<Character, CMIChatColor>();
        BY_NAME = new HashMap<String, CMIChatColor>();
        CUSTOM_BY_NAME = new LinkedHashMap<String, CMIChatColor>();
        CUSTOM_BY_HEX = new HashMap<String, CMIChatColor>();
        CUSTOM_BY_RGB = new TreeMap<String, CMIChatColor>();
        for (final CMICustomColors one : CMICustomColors.values()) {
            CMIChatColor.CUSTOM_BY_NAME.put(one.name().toLowerCase().replace("_", ""), new CMIChatColor(one.toString(), one.getHex()));
            CMIChatColor.CUSTOM_BY_HEX.put(one.getHex().toLowerCase(), new CMIChatColor(one.toString(), one.getHex()));
        }
        for (float x = 0.0f; x <= 1.0f; x += (float)0.1) {
            for (float z = 0.1f; z <= 1.0f; z += (float)0.1) {
                for (float y = 0.0f; y <= 1.0f; y += (float)0.03) {
                    final java.awt.Color color = java.awt.Color.getHSBColor(y, x, z);
                    final StringBuilder hex = new StringBuilder().append(Integer.toHexString((color.getRed() << 16) + (color.getGreen() << 8) + color.getBlue() & 0xFFFFFF));
                    while (hex.length() < 6) {
                        hex.append("0" + (Object)hex);
                    }
                    getClosest(hex.toString());
                }
            }
        }
        cleanOfficialColorRegexPattern = Pattern.compile("(?<!\\{|:\"|\uff06)#([a-fA-F0-9]{6}|[a-fA-F0-9]{3})");
        cleanQuirkyHexColorRegexPattern = Pattern.compile("&#([a-fA-F0-9]{6}|[a-fA-F0-9]{3})");
        hexColorRegexPattern = Pattern.compile("(\\{#)([0-9A-Fa-f]{6}|[0-9A-Fa-f]{3})(\\})");
        hexColorRegexPatternLast = Pattern.compile("(\\{#)([0-9A-Fa-f]{6}|[0-9A-Fa-f]{3})(\\})(?!.*\\{#)");
        hexDeColorNamePattern = Pattern.compile("((&|§)x)(((&|§)[0-9A-Fa-f]){6})");
        hexColorNamePattern = Pattern.compile("(\\{#)([a-zA-Z_]{3,})(\\})");
        hexColorNamePatternLast = Pattern.compile("(\\{#)([a-zA-Z_]{3,})(\\})(?!.*\\{#)");
        gradientPattern = Pattern.compile("(\\{(#[^\\{]*?)>\\})(.*?)(\\{(#.*?)<(>?)\\})");
        postGradientPattern = Pattern.compile("((\\{#)([0-9A-Fa-f]{6}|[0-9A-Fa-f]{3})(\\})|(\\{#)([a-zA-Z_]{3,})(\\}))(.)((\\{#)([0-9A-Fa-f]{6}|[0-9A-Fa-f]{3})(\\})|(\\{#)([a-zA-Z_]{3,})(\\}))");
        post2GradientPattern = Pattern.compile("((\\{#)([0-9A-Fa-f]{6}|[0-9A-Fa-f]{3})(\\})|(\\{#)([a-zA-Z_]{3,})(\\}))(.)(((\\{#)([0-9A-Fa-f]{6}|[0-9A-Fa-f]{3})(\\})|(\\{#)([a-zA-Z_]{3,})(\\}))(.))+");
        fullPattern = Pattern.compile("(&[0123456789abcdefklmnorABCDEFKLMNOR])|(\\{#)([0-9A-Fa-f]{6}|[0-9A-Fa-f]{3})(\\})|(\\{#)([a-zA-Z_]{3,})(\\})|(\\{@)([a-zA-Z_]{3,})(\\})");
        formatPattern = Pattern.compile("(&[klmnorKLMNOR])");
        BLACK = new CMIChatColor("Black", '0', 0, 0, 0);
        DARK_BLUE = new CMIChatColor("Dark_Blue", '1', 0, 0, 170);
        DARK_GREEN = new CMIChatColor("Dark_Green", '2', 0, 170, 0);
        DARK_AQUA = new CMIChatColor("Dark_Aqua", '3', 0, 170, 170);
        DARK_RED = new CMIChatColor("Dark_Red", '4', 170, 0, 0);
        DARK_PURPLE = new CMIChatColor("Dark_Purple", '5', 170, 0, 170);
        GOLD = new CMIChatColor("Gold", '6', 255, 170, 0);
        GRAY = new CMIChatColor("Gray", '7', 170, 170, 170);
        DARK_GRAY = new CMIChatColor("Dark_Gray", '8', 85, 85, 85);
        BLUE = new CMIChatColor("Blue", '9', 85, 85, 255);
        GREEN = new CMIChatColor("Green", 'a', 85, 255, 85);
        AQUA = new CMIChatColor("Aqua", 'b', 85, 255, 255);
        RED = new CMIChatColor("Red", 'c', 255, 85, 85);
        LIGHT_PURPLE = new CMIChatColor("Light_Purple", 'd', 255, 85, 255);
        YELLOW = new CMIChatColor("Yellow", 'e', 255, 255, 85);
        WHITE = new CMIChatColor("White", 'f', 255, 255, 255);
        OBFUSCATED = new CMIChatColor("Obfuscated", 'k', false);
        BOLD = new CMIChatColor("Bold", 'l', false);
        STRIKETHROUGH = new CMIChatColor("Strikethrough", 'm', false);
        UNDERLINE = new CMIChatColor("Underline", 'n', false);
        ITALIC = new CMIChatColor("Italic", 'o', false);
        RESET = new CMIChatColor("Reset", 'r', false, true);
        HEX = new CMIChatColor("Hex", 'x', false, false);
    }
}
