// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.rgb;

import me.neznamy.tab.shared.TAB;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RGBUtils
{
    private final Pattern fix2;
    private final Pattern fix3;
    private final Pattern fix4;
    private final Pattern gradient1;
    private final Pattern gradient2;
    private final Pattern gradient3;
    
    public RGBUtils() {
        this.fix2 = Pattern.compile("\\{#[0-9a-fA-F]{6}\\}");
        this.fix3 = Pattern.compile("\\§x[\\§0-9a-fA-F]{12}");
        this.fix4 = Pattern.compile("#<[0-9a-fA-F]{6}>");
        this.gradient1 = Pattern.compile("<#[0-9a-fA-F]{6}>[^<]*</#[0-9a-fA-F]{6}>");
        this.gradient2 = Pattern.compile("\\{#[0-9a-fA-F]{6}>\\}[^\\{]*\\{#[0-9a-fA-F]{6}<\\}");
        this.gradient3 = Pattern.compile("<\\$#[0-9a-fA-F]{6}>[^<]*<\\$#[0-9a-fA-F]{6}>");
    }
    
    public String applyFormats(final String text) {
        String replaced = this.fixFormat1(text);
        replaced = this.fixFormat2(replaced);
        replaced = this.fixFormat3(replaced);
        replaced = this.fixFormat4(replaced);
        replaced = this.setGradient1(replaced);
        replaced = this.setGradient2(replaced);
        replaced = this.setGradient3(replaced);
        return replaced;
    }
    
    private String fixFormat1(final String text) {
        return text.replace("&#", "#");
    }
    
    private String fixFormat2(final String text) {
        final Matcher m = this.fix2.matcher(text);
        String replaced = text;
        while (m.find()) {
            final String hexcode = m.group();
            final String fixed = hexcode.substring(2, 8);
            replaced = replaced.replace(hexcode, "#" + fixed);
        }
        return replaced;
    }
    
    private String fixFormat3(final String text) {
        String replaced = text;
        final Matcher m = this.fix3.matcher(replaced);
        while (m.find()) {
            final String hexcode = m.group();
            final String fixed = new String(new char[] { hexcode.charAt(3), hexcode.charAt(5), hexcode.charAt(7), hexcode.charAt(9), hexcode.charAt(11), hexcode.charAt(13) });
            replaced = replaced.replace(hexcode, "#" + fixed);
        }
        return replaced;
    }
    
    private String fixFormat4(final String text) {
        final Matcher m = this.fix4.matcher(text);
        String replaced = text;
        while (m.find()) {
            final String hexcode = m.group();
            final String fixed = hexcode.substring(2, 8);
            replaced = replaced.replace(hexcode, "#" + fixed);
        }
        return replaced;
    }
    
    private String setGradient1(final String text) {
        final Matcher m = this.gradient1.matcher(text);
        String replaced = text;
        while (m.find()) {
            final String format = m.group();
            final TextColor start = new TextColor(format.substring(2, 8));
            final String message = format.substring(9, format.length() - 10);
            final TextColor end = new TextColor(format.substring(format.length() - 7, format.length() - 1));
            final String applied = this.asGradient(start, message, end);
            replaced = replaced.replace(format, applied);
        }
        return replaced;
    }
    
    private String setGradient2(final String text) {
        final Matcher m = this.gradient2.matcher(text);
        String replaced = text;
        while (m.find()) {
            final String format = m.group();
            final TextColor start = new TextColor(format.substring(2, 8));
            final String message = format.substring(10, format.length() - 10);
            final TextColor end = new TextColor(format.substring(format.length() - 8, format.length() - 2));
            final String applied = this.asGradient(start, message, end);
            replaced = replaced.replace(format, applied);
        }
        return replaced;
    }
    
    private String setGradient3(final String text) {
        final Matcher m = this.gradient3.matcher(text);
        String replaced = text;
        while (m.find()) {
            final String format = m.group();
            final TextColor start = new TextColor(format.substring(3, 9));
            final String message = format.substring(10, format.length() - 10);
            final TextColor end = new TextColor(format.substring(format.length() - 7, format.length() - 1));
            final String applied = this.asGradient(start, message, end);
            replaced = replaced.replace(format, applied);
        }
        return replaced;
    }
    
    private String asGradient(final TextColor start, final String text, final TextColor end) {
        final String magicCodes = TAB.getInstance().getPlaceholderManager().getLastColors(text);
        final String decolorized = text.substring(magicCodes.length());
        final StringBuilder sb = new StringBuilder();
        for (int length = decolorized.length(), i = 0; i < length; ++i) {
            final int red = (int)(start.getRed() + (end.getRed() - start.getRed()) / (float)(length - 1) * i);
            final int green = (int)(start.getGreen() + (end.getGreen() - start.getGreen()) / (float)(length - 1) * i);
            final int blue = (int)(start.getBlue() + (end.getBlue() - start.getBlue()) / (float)(length - 1) * i);
            sb.append("#" + new TextColor(red, green, blue).toHexString() + magicCodes + decolorized.charAt(i));
        }
        return sb.toString();
    }
}
