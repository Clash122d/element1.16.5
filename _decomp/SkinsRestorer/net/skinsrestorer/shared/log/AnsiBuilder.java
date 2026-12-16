// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.log;

import java.io.IOException;
import java.util.ArrayList;

public class AnsiBuilder implements Appendable
{
    static final char FIRST_ESC_CHAR = '\u001b';
    static final char SECOND_ESC_CHAR = '[';
    final StringBuilder builder;
    final ArrayList<Integer> attributeOptions;
    
    public AnsiBuilder() {
        this(new StringBuilder(80));
    }
    
    public AnsiBuilder(final StringBuilder builder) {
        this.attributeOptions = new ArrayList<Integer>(5);
        this.builder = builder;
    }
    
    public static AnsiBuilder ansi() {
        return new AnsiBuilder();
    }
    
    public AnsiBuilder fg(final Color color) {
        this.attributeOptions.add(color.fg());
        return this;
    }
    
    public AnsiBuilder a(final Attribute attribute) {
        this.attributeOptions.add(attribute.value());
        return this;
    }
    
    public AnsiBuilder bold() {
        return this.a(Attribute.INTENSITY_BOLD);
    }
    
    public AnsiBuilder boldOff() {
        return this.a(Attribute.INTENSITY_BOLD_OFF);
    }
    
    @Override
    public String toString() {
        this.flushAttributes();
        return this.builder.toString();
    }
    
    void flushAttributes() {
        if (this.attributeOptions.isEmpty()) {
            return;
        }
        if (this.attributeOptions.size() == 1 && this.attributeOptions.get(0) == 0) {
            this.builder.append('\u001b');
            this.builder.append('[');
            this.builder.append('m');
        }
        else {
            this._appendEscapeSequence(this.attributeOptions.toArray());
        }
        this.attributeOptions.clear();
    }
    
    void _appendEscapeSequence(final Object... options) {
        this.builder.append('\u001b');
        this.builder.append('[');
        for (int size = options.length, i = 0; i < size; ++i) {
            if (i != 0) {
                this.builder.append(';');
            }
            if (options[i] != null) {
                this.builder.append(options[i]);
            }
        }
        this.builder.append('m');
    }
    
    @Override
    public AnsiBuilder append(final CharSequence csq) {
        this.builder.append(csq);
        return this;
    }
    
    @Override
    public AnsiBuilder append(final CharSequence csq, final int start, final int end) {
        this.builder.append(csq, start, end);
        return this;
    }
    
    @Override
    public AnsiBuilder append(final char c) {
        this.builder.append(c);
        return this;
    }
    
    public enum Color
    {
        BLACK(0, "BLACK"), 
        RED(1, "RED"), 
        GREEN(2, "GREEN"), 
        YELLOW(3, "YELLOW"), 
        BLUE(4, "BLUE"), 
        MAGENTA(5, "MAGENTA"), 
        CYAN(6, "CYAN"), 
        WHITE(7, "WHITE"), 
        DEFAULT(9, "DEFAULT");
        
        final int value;
        final String name;
        
        @Override
        public String toString() {
            return this.name;
        }
        
        public int value() {
            return this.value;
        }
        
        public int fg() {
            return this.value + 30;
        }
        
        Color(final int value, final String name) {
            this.value = value;
            this.name = name;
        }
        
        static {
            $VALUES = new Color[] { Color.BLACK, Color.RED, Color.GREEN, Color.YELLOW, Color.BLUE, Color.MAGENTA, Color.CYAN, Color.WHITE, Color.DEFAULT };
        }
    }
    
    public enum Attribute
    {
        RESET(0, "RESET"), 
        INTENSITY_BOLD(1, "INTENSITY_BOLD"), 
        INTENSITY_FAINT(2, "INTENSITY_FAINT"), 
        ITALIC(3, "ITALIC_ON"), 
        UNDERLINE(4, "UNDERLINE_ON"), 
        BLINK_SLOW(5, "BLINK_SLOW"), 
        BLINK_FAST(6, "BLINK_FAST"), 
        NEGATIVE_ON(7, "NEGATIVE_ON"), 
        CONCEAL_ON(8, "CONCEAL_ON"), 
        STRIKETHROUGH_ON(9, "STRIKETHROUGH_ON"), 
        UNDERLINE_DOUBLE(21, "UNDERLINE_DOUBLE"), 
        INTENSITY_BOLD_OFF(22, "INTENSITY_BOLD_OFF"), 
        ITALIC_OFF(23, "ITALIC_OFF"), 
        UNDERLINE_OFF(24, "UNDERLINE_OFF"), 
        BLINK_OFF(25, "BLINK_OFF"), 
        NEGATIVE_OFF(27, "NEGATIVE_OFF"), 
        CONCEAL_OFF(28, "CONCEAL_OFF"), 
        STRIKETHROUGH_OFF(29, "STRIKETHROUGH_OFF");
        
        final int value;
        final String name;
        
        @Override
        public String toString() {
            return this.name;
        }
        
        public int value() {
            return this.value;
        }
        
        Attribute(final int value, final String name) {
            this.value = value;
            this.name = name;
        }
        
        static {
            $VALUES = new Attribute[] { Attribute.RESET, Attribute.INTENSITY_BOLD, Attribute.INTENSITY_FAINT, Attribute.ITALIC, Attribute.UNDERLINE, Attribute.BLINK_SLOW, Attribute.BLINK_FAST, Attribute.NEGATIVE_ON, Attribute.CONCEAL_ON, Attribute.STRIKETHROUGH_ON, Attribute.UNDERLINE_DOUBLE, Attribute.INTENSITY_BOLD_OFF, Attribute.ITALIC_OFF, Attribute.UNDERLINE_OFF, Attribute.BLINK_OFF, Attribute.NEGATIVE_OFF, Attribute.CONCEAL_OFF, Attribute.STRIKETHROUGH_OFF };
        }
    }
}
