// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.markdown;

import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.examination.Examinable;
import java.util.Iterator;
import java.util.List;
import java.util.Comparator;
import java.util.ArrayList;

public final class MiniMarkdownParser
{
    private MiniMarkdownParser() {
    }
    
    public static String stripMarkdown(final String input, final MarkdownFlavor markdownFlavor) {
        return handle(input, true, markdownFlavor);
    }
    
    public static String parse(final String input, final MarkdownFlavor markdownFlavor) {
        return handle(input, false, markdownFlavor);
    }
    
    private static String handle(final String input, final boolean strip, final MarkdownFlavor markdownFlavor) {
        final StringBuilder sb = new StringBuilder();
        int bold = -1;
        Insert boldSkip = null;
        int italic = -1;
        Insert italicSkip = null;
        int underline = -1;
        Insert underlineSkip = null;
        int strikeThrough = -1;
        Insert strikeThroughSkip = null;
        int obfuscate = -1;
        Insert obfuscateSkip = null;
        final List<Insert> inserts = new ArrayList<Insert>();
        for (int skip = 0, i = 0; i + skip < input.length(); ++i) {
            final int currIndex = i + skip;
            final char c = input.charAt(currIndex);
            final char n = next(currIndex, input);
            boolean shouldSkip = false;
            if (markdownFlavor.isBold(c, n)) {
                if (bold == -1) {
                    bold = sb.length();
                    boldSkip = new Insert(sb.length(), c + "");
                }
                else {
                    inserts.add(new Insert(bold, "<bold>"));
                    inserts.add(new Insert(sb.length(), "</bold>"));
                    bold = -1;
                }
                skip += ((c == n) ? 1 : 0);
                shouldSkip = true;
            }
            else if (markdownFlavor.isItalic(c, n)) {
                if (italic == -1) {
                    italic = sb.length();
                    italicSkip = new Insert(sb.length(), c + "");
                }
                else {
                    inserts.add(new Insert(italic, "<italic>"));
                    inserts.add(new Insert(sb.length(), "</italic>"));
                    italic = -1;
                }
                skip += ((c == n) ? 1 : 0);
                shouldSkip = true;
            }
            else if (markdownFlavor.isUnderline(c, n)) {
                if (underline == -1) {
                    underline = sb.length();
                    underlineSkip = new Insert(sb.length(), c + "");
                }
                else {
                    inserts.add(new Insert(underline, "<underlined>"));
                    inserts.add(new Insert(sb.length(), "</underlined>"));
                    underline = -1;
                }
                skip += ((c == n) ? 1 : 0);
                shouldSkip = true;
            }
            else if (markdownFlavor.isStrikeThrough(c, n)) {
                if (strikeThrough == -1) {
                    strikeThrough = sb.length();
                    strikeThroughSkip = new Insert(sb.length(), c + "");
                }
                else {
                    inserts.add(new Insert(strikeThrough, "<strikethrough>"));
                    inserts.add(new Insert(sb.length(), "</strikethrough>"));
                    strikeThrough = -1;
                }
                skip += ((c == n) ? 1 : 0);
                shouldSkip = true;
            }
            else if (markdownFlavor.isObfuscate(c, n)) {
                if (obfuscate == -1) {
                    obfuscate = sb.length();
                    obfuscateSkip = new Insert(sb.length(), c + "");
                }
                else {
                    inserts.add(new Insert(obfuscate, "<obfuscated>"));
                    inserts.add(new Insert(sb.length(), "</obfuscated>"));
                    obfuscate = -1;
                }
                skip += ((c == n) ? 1 : 0);
                shouldSkip = true;
            }
            if (!shouldSkip) {
                sb.append(c);
            }
        }
        if (strip) {
            inserts.clear();
        }
        else {
            inserts.sort(Comparator.comparing(rec$ -> ((Insert)rec$).pos()).thenComparing(rec$ -> ((Insert)rec$).value()).reversed());
        }
        if (underline != -1) {
            inserts.add(underlineSkip);
        }
        if (bold != -1) {
            inserts.add(boldSkip);
        }
        if (italic != -1) {
            inserts.add(italicSkip);
        }
        if (strikeThrough != -1) {
            inserts.add(strikeThroughSkip);
        }
        if (obfuscate != -1) {
            inserts.add(obfuscateSkip);
        }
        for (final Insert el : inserts) {
            sb.insert(el.pos(), el.value());
        }
        return sb.toString();
    }
    
    private static char next(final int index, final String input) {
        if (index < input.length() - 1) {
            return input.charAt(index + 1);
        }
        return ' ';
    }
    
    static final class Insert implements Examinable
    {
        private final int pos;
        private final String value;
        
        Insert(final int pos, final String value) {
            this.pos = pos;
            this.value = value;
        }
        
        private int pos() {
            return this.pos;
        }
        
        private String value() {
            return this.value;
        }
        
        @Override
        public Stream<? extends ExaminableProperty> examinableProperties() {
            return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("pos", this.pos), ExaminableProperty.of("value", this.value) });
        }
        
        @Override
        public String toString() {
            return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
        }
    }
}
