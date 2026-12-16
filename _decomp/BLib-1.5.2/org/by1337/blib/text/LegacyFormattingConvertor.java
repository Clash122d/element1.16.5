// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.text;

import java.util.Collection;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.List;
import java.util.regex.Pattern;

public class LegacyFormattingConvertor
{
    private static final Pattern hexPattern;
    
    public static String convert(final String str) {
        final LexemeBuffer buffer = new LexemeBuffer(parseExp(str.replace("&", "§")));
        return convert(buffer).replace("§", "&");
    }
    
    private static String convert(final LexemeBuffer buffer) {
        final StringBuilder sb = new StringBuilder();
        while (buffer.hasNext()) {
            sb.append(parseText(buffer));
        }
        return sb.toString();
    }
    
    private static String parseText(final LexemeBuffer buffer) {
        if (!buffer.hasNext()) {
            return "";
        }
        final Lexeme lexeme = buffer.next();
        switch (lexeme.type.ordinal()) {
            case 16: {
                return "<color:#" + lexeme.value + ">" + parseText(buffer) + "</color>";
            }
            case 23: {
                final Lexeme next = buffer.next();
                if (next.type.isColor) {
                    buffer.back();
                    return lexeme.value;
                }
                buffer.back();
                return lexeme.value + parseText(buffer);
            }
            case 24: {
                return "";
            }
            default: {
                return "<" + lexeme.type.miniMessagesSyntax + ">" + parseText(buffer) + "</" + lexeme.type.miniMessagesSyntax;
            }
        }
    }
    
    private static List<Lexeme> parseExp(final String expText) {
        final BufferedLexemeAdder buffer = new BufferedLexemeAdder();
        int pos = 0;
        StringBuilder text = new StringBuilder();
        while (pos < expText.length()) {
            final char c = expText.charAt(pos);
            if (c == '§') {
                if (++pos >= expText.length()) {
                    text.append(c);
                }
                else {
                    final char code = expText.charAt(pos);
                    final LexemeType type = LexemeType.byColor(code);
                    if (type != null) {
                        if (!text.isEmpty()) {
                            buffer.add(new Lexeme(LexemeType.TEXT, text.toString()));
                            text = new StringBuilder();
                        }
                        buffer.add(new Lexeme(type, "§" + code));
                        ++pos;
                    }
                    else if (code == '#') {
                        if (pos + 6 >= expText.length()) {
                            text.append(c);
                        }
                        else {
                            ++pos;
                            final String hexColor = expText.substring(pos, pos + 6);
                            if (isHex(hexColor)) {
                                if (!text.isEmpty()) {
                                    buffer.add(new Lexeme(LexemeType.TEXT, text.toString()));
                                    text = new StringBuilder();
                                }
                                buffer.add(new Lexeme(LexemeType.HEX_COLOR, hexColor));
                                pos += 6;
                            }
                            else {
                                text.append(c);
                                --pos;
                            }
                        }
                    }
                    else if (code == 'x') {
                        if (pos + 12 >= expText.length()) {
                            text.append(c);
                        }
                        else {
                            ++pos;
                            final String hexColor = expText.substring(pos, pos + 12).replace("§", "");
                            if (isHex(hexColor)) {
                                if (!text.isEmpty()) {
                                    buffer.add(new Lexeme(LexemeType.TEXT, text.toString()));
                                    text = new StringBuilder();
                                }
                                buffer.add(new Lexeme(LexemeType.HEX_COLOR, hexColor));
                                pos += 12;
                            }
                            else {
                                text.append(c);
                                --pos;
                            }
                        }
                    }
                    else {
                        text.append(c);
                        ++pos;
                    }
                }
            }
            else {
                text.append(c);
                ++pos;
            }
        }
        if (!text.isEmpty()) {
            buffer.add(new Lexeme(LexemeType.TEXT, text.toString()));
        }
        buffer.add(new Lexeme(LexemeType.EOF, ' '));
        return buffer.lexemes;
    }
    
    private static boolean isHex(final String hex) {
        final Matcher m = LegacyFormattingConvertor.hexPattern.matcher(hex);
        return m.find();
    }
    
    private static String reportMessage(final String text, final int pos) {
        final int len = text.length();
        final int start = Math.max(pos - 10, 0);
        final int end = Math.min(pos + 10, len);
        System.out.println("start=" + start + " end=" + end);
        final String startText = text.substring(start, pos);
        return startText + text.substring(pos, end) + "\n" + " ".repeat(startText.length());
    }
    
    static {
        hexPattern = Pattern.compile("[a-f0-9]{6}", 2);
    }
    
    enum LexemeType
    {
        COLOR_BLACK(false, '0', "black", true), 
        COLOR_DARK_BLUE(false, '1', "dark_blue", true), 
        COLOR_DARK_GREEN(false, '2', "dark_green", true), 
        COLOR_DARK_AQUA(false, '3', "dark_aqua", true), 
        COLOR_DARK_RED(false, '4', "dark_red", true), 
        COLOR_DARK_PURPLE(false, '5', "dark_purple", true), 
        COLOR_GOLD(false, '6', "gold", true), 
        COLOR_GRAY(false, '7', "gray", true), 
        COLOR_DARK_GRAY(false, '8', "dark_gray", true), 
        COLOR_BLUE(false, '9', "blue", true), 
        COLOR_GREEN(false, 'a', "green", true), 
        COLOR_AQUA(false, 'b', "aqua", true), 
        COLOR_RED(false, 'c', "red", true), 
        COLOR_LIGHT_PURPLE(false, 'd', "light_purple", true), 
        COLOR_YELLOW(false, 'e', "yellow", true), 
        COLOR_WHITE(false, 'f', "white", true), 
        HEX_COLOR(true), 
        RESET(false, 'r', "reset", true), 
        BOLD(true, 'l', "b", false), 
        UNDERLINE(true, 'n', "u", false), 
        STRIKETHROUGH(true, 'm', "st", false), 
        ITALIC(true, 'o', "i", false), 
        OBFUSCATED(true, 'k', "obf", false), 
        TEXT(false), 
        EOF(false);
        
        final boolean isFormat;
        final char code;
        final String miniMessagesSyntax;
        final boolean isColor;
        
        private LexemeType(final boolean isFormat, final char code, final String miniMessagesSyntax, final boolean isColor) {
            this.isFormat = isFormat;
            this.code = code;
            this.miniMessagesSyntax = miniMessagesSyntax;
            this.isColor = isColor;
        }
        
        private LexemeType(final boolean isColor) {
            this.isColor = isColor;
            this.miniMessagesSyntax = "";
            this.isFormat = false;
            this.code = '\n';
        }
        
        static LexemeType byColor(final char color) {
            for (final LexemeType value : values()) {
                if (value.code == color) {
                    return value;
                }
            }
            return null;
        }
    }
    
    static class Lexeme
    {
        LexemeType type;
        String value;
        
        public Lexeme(final LexemeType type, final String value) {
            this.type = type;
            this.value = value;
        }
        
        public Lexeme(final LexemeType type, final Character value) {
            this.type = type;
            this.value = String.valueOf(value);
        }
        
        @Override
        public String toString() {
            return "Lexeme{type=" + String.valueOf(this.type) + ", value='" + this.value + "'}";
        }
    }
    
    static class BufferedLexemeAdder
    {
        final List<Lexeme> lexemes;
        final List<Lexeme> buffer;
        
        BufferedLexemeAdder() {
            this.lexemes = new ArrayList<Lexeme>();
            this.buffer = new ArrayList<Lexeme>();
        }
        
        void add(final Lexeme lexeme) {
            if (lexeme.type == LexemeType.TEXT) {
                if (lexeme.value.isBlank() && !this.buffer.isEmpty() && this.buffer.get(this.buffer.size() - 1).type.isColor) {
                    this.buffer.clear();
                    this.buffer.add(new Lexeme(LexemeType.RESET, ""));
                }
                this.lexemes.addAll(this.buffer);
                this.lexemes.add(lexeme);
                this.buffer.clear();
            }
            else if (lexeme.type.isColor) {
                this.buffer.clear();
                this.buffer.add(lexeme);
            }
            else if (lexeme.type.isFormat) {
                this.buffer.add(lexeme);
            }
            else {
                this.lexemes.add(lexeme);
            }
        }
    }
    
    static class LexemeBuffer
    {
        private int pos;
        public List<Lexeme> lexemes;
        
        public LexemeBuffer(final List<Lexeme> lexemes) {
            this.lexemes = lexemes;
        }
        
        public Lexeme next() {
            return this.lexemes.get(this.pos++);
        }
        
        public boolean hasNext() {
            return this.lexemes.size() > this.pos;
        }
        
        public LexemeBuffer back() {
            --this.pos;
            return this;
        }
        
        public Lexeme current() {
            return this.lexemes.get(this.pos);
        }
        
        public LexemeBuffer add() {
            ++this.pos;
            return this;
        }
        
        public int getPos() {
            return this.pos;
        }
        
        @Override
        public String toString() {
            return "LexemeBuffer{pos=" + this.pos + ", lexemes=" + String.valueOf(this.lexemes);
        }
    }
    
    public static class LegacyTextParseException extends IllegalArgumentException
    {
        public LegacyTextParseException() {
        }
        
        public LegacyTextParseException(final String s, final Object... objects) {
            super(MessageFormatter.apply(s, objects));
        }
        
        public LegacyTextParseException(final String s) {
            super(s);
        }
        
        public LegacyTextParseException(final String message, final Throwable cause) {
            super(message, cause);
        }
        
        public LegacyTextParseException(final Throwable cause) {
            super(cause);
        }
    }
}
