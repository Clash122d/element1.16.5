// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import java.util.HashMap;

public class RuleFixed implements Rule
{
    public static final int YMD = 0;
    public static final int HMS = 1;
    public static final int NANOS = 2;
    public static final int ANY_EXCEPT_SINGLE_QUOTE = 3;
    public static final int ANY_EXCEPT_DOUBLE_QUOTE = 4;
    public static final int ANY_UNTIL_EOL = 5;
    public static final int ANY_UNTIL_END = 6;
    public static final int ANY_WORD = 7;
    public static final int ANY_EXCEPT_2_DOLLAR = 8;
    public static final int HEX_START = 10;
    public static final int CONCAT = 11;
    public static final int AZ_UNDERSCORE = 12;
    public static final int AF = 13;
    public static final int DIGIT = 14;
    public static final int OPEN_BRACKET = 15;
    public static final int CLOSE_BRACKET = 16;
    public static final int JSON_TEXT = 17;
    private final int type;
    
    RuleFixed(final int type) {
        this.type = type;
    }
    
    @Override
    public void accept(final BnfVisitor bnfVisitor) {
        bnfVisitor.visitRuleFixed(this.type);
    }
    
    @Override
    public void setLinks(final HashMap<String, RuleHead> hashMap) {
    }
    
    @Override
    public boolean autoComplete(final Sentence sentence) {
        sentence.stopIfRequired();
        String s;
        final String anObject = s = sentence.getQuery();
        boolean b = false;
        switch (this.type) {
            case 0: {
                while (s.length() > 0 && "0123456789-".indexOf(s.charAt(0)) >= 0) {
                    s = s.substring(1);
                }
                if (s.length() == 0) {
                    sentence.add("2006-01-01", "1", 1);
                }
                b = true;
                break;
            }
            case 1: {
                while (s.length() > 0 && "0123456789:".indexOf(s.charAt(0)) >= 0) {
                    s = s.substring(1);
                }
                if (s.length() == 0) {
                    sentence.add("12:00:00", "1", 1);
                    break;
                }
                break;
            }
            case 2: {
                while (s.length() > 0 && Character.isDigit(s.charAt(0))) {
                    s = s.substring(1);
                }
                if (s.length() == 0) {
                    sentence.add("nanoseconds", "0", 1);
                }
                b = true;
                break;
            }
            case 3: {
                while (true) {
                    if (s.length() > 0 && s.charAt(0) != '\'') {
                        s = s.substring(1);
                    }
                    else {
                        if (!s.startsWith("''")) {
                            break;
                        }
                        s = s.substring(2);
                    }
                }
                if (s.length() == 0) {
                    sentence.add("anything", "Hello World", 1);
                    sentence.add("'", "'", 1);
                    break;
                }
                break;
            }
            case 8: {
                while (s.length() > 0 && !s.startsWith("$$")) {
                    s = s.substring(1);
                }
                if (s.length() == 0) {
                    sentence.add("anything", "Hello World", 1);
                    sentence.add("$$", "$$", 1);
                    break;
                }
                break;
            }
            case 4: {
                while (true) {
                    if (s.length() > 0 && s.charAt(0) != '\"') {
                        s = s.substring(1);
                    }
                    else {
                        if (!s.startsWith("\"\"")) {
                            break;
                        }
                        s = s.substring(2);
                    }
                }
                if (s.length() == 0) {
                    sentence.add("anything", "identifier", 1);
                    sentence.add("\"", "\"", 1);
                    break;
                }
                break;
            }
            case 7:
            case 17: {
                while (s.length() > 0 && !Bnf.startWithSpace(s)) {
                    s = s.substring(1);
                }
                if (s.length() == 0) {
                    sentence.add("anything", "anything", 1);
                    break;
                }
                break;
            }
            case 10: {
                if (s.startsWith("0X") || s.startsWith("0x")) {
                    s = s.substring(2);
                    break;
                }
                if ("0".equals(s)) {
                    sentence.add("0x", "x", 1);
                    break;
                }
                if (s.length() == 0) {
                    sentence.add("0x", "0x", 1);
                    break;
                }
                break;
            }
            case 11: {
                if (s.equals("|")) {
                    sentence.add("||", "|", 1);
                }
                else if (s.startsWith("||")) {
                    s = s.substring(2);
                }
                else if (s.length() == 0) {
                    sentence.add("||", "||", 1);
                }
                b = true;
                break;
            }
            case 12: {
                if (s.length() > 0 && (Character.isLetter(s.charAt(0)) || s.charAt(0) == '_')) {
                    s = s.substring(1);
                }
                if (s.length() == 0) {
                    sentence.add("character", "A", 1);
                    break;
                }
                break;
            }
            case 13: {
                if (s.length() > 0) {
                    final char upperCase = Character.toUpperCase(s.charAt(0));
                    if (upperCase >= 'A' && upperCase <= 'F') {
                        s = s.substring(1);
                    }
                }
                if (s.length() == 0) {
                    sentence.add("hex character", "0A", 1);
                    break;
                }
                break;
            }
            case 14: {
                if (s.length() > 0 && Character.isDigit(s.charAt(0))) {
                    s = s.substring(1);
                }
                if (s.length() == 0) {
                    sentence.add("digit", "1", 1);
                    break;
                }
                break;
            }
            case 15: {
                if (s.length() == 0) {
                    sentence.add("[", "[", 1);
                }
                else if (s.charAt(0) == '[') {
                    s = s.substring(1);
                }
                b = true;
                break;
            }
            case 16: {
                if (s.length() == 0) {
                    sentence.add("]", "]", 1);
                }
                else if (s.charAt(0) == ']') {
                    s = s.substring(1);
                }
                b = true;
                break;
            }
            default: {
                throw new AssertionError((Object)("type=" + this.type));
            }
        }
        if (!s.equals(anObject)) {
            if (b) {
                while (Bnf.startWithSpace(s)) {
                    s = s.substring(1);
                }
            }
            sentence.setQuery(s);
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "#" + this.type;
    }
}
