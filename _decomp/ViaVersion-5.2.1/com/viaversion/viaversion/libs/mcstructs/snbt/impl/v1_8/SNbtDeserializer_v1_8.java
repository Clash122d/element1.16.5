// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_8;

import java.util.Iterator;
import java.util.Arrays;
import java.util.Stack;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtDeserializeException;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.snbt.ISNbtDeserializer;

public class SNbtDeserializer_v1_8 implements ISNbtDeserializer<CompoundTag>
{
    private static final String ARRAY_PATTERN = "\\[[-+\\d|,\\s]+]";
    private static final String BYTE_PATTERN = "[-+]?[0-9]+[b|B]";
    private static final String SHORT_PATTERN = "[-+]?[0-9]+[s|S]";
    private static final String INT_PATTERN = "[-+]?[0-9]+";
    private static final String LONG_PATTERN = "[-+]?[0-9]+[l|L]";
    private static final String FLOAT_PATTERN = "[-+]?[0-9]*\\.?[0-9]+[f|F]";
    private static final String DOUBLE_PATTERN = "[-+]?[0-9]*\\.?[0-9]+[d|D]";
    private static final String SHORT_DOUBLE_PATTERN = "[-+]?[0-9]*\\.?[0-9]+";
    
    @Override
    public CompoundTag deserialize(String s) throws SNbtDeserializeException {
        s = s.trim();
        if (!s.startsWith("{")) {
            throw new SNbtDeserializeException("Invalid tag encountered, expected '{' as first char.");
        }
        if (this.getTagCount(s) != 1) {
            throw new SNbtDeserializeException("Encountered multiple top tags, only one expected");
        }
        return (CompoundTag)this.parseTag(s);
    }
    
    @Override
    public Tag deserializeValue(final String s) throws SNbtDeserializeException {
        return this.parseTag(s);
    }
    
    private Tag parseTag(String value) throws SNbtDeserializeException {
        value = value.trim();
        if (value.startsWith("{")) {
            value = value.substring(1, value.length() - 1);
            final CompoundTag compound = new CompoundTag();
            while (value.length() > 0) {
                final String pair = this.findPair(value, false);
                if (pair.length() > 0) {
                    final String subName = this.find(pair, true, false);
                    final String subValue = this.find(pair, false, false);
                    compound.put(subName, this.parseTag(subValue));
                }
                if (value.length() < pair.length() + 1) {
                    break;
                }
                final char nextChar = value.charAt(pair.length());
                if (nextChar != ',' && nextChar != '{' && nextChar != '}' && nextChar != '[' && nextChar != ']') {
                    throw new SNbtDeserializeException("Unexpected token '" + nextChar + "' at: " + value.substring(pair.length()));
                }
                value = value.substring(pair.length() + 1);
            }
            return compound;
        }
        if (value.startsWith("[") && !value.matches("\\[[-+\\d|,\\s]+]")) {
            value = value.substring(1, value.length() - 1);
            final ListTag<Tag> list = new ListTag<Tag>();
            while (value.length() > 0) {
                final String pair = this.findPair(value, true);
                if (pair.length() > 0) {
                    final String subValue2 = this.find(pair, false, true);
                    try {
                        list.add(this.parseTag(subValue2));
                    }
                    catch (final IllegalArgumentException ex) {}
                }
                if (value.length() < pair.length() + 1) {
                    break;
                }
                final char nextChar = value.charAt(pair.length());
                if (nextChar != ',' && nextChar != '{' && nextChar != '}' && nextChar != '[' && nextChar != ']') {
                    throw new SNbtDeserializeException("Unexpected token '" + nextChar + "' at: " + value.substring(pair.length()));
                }
                value = value.substring(pair.length() + 1);
            }
            return list;
        }
        return this.parsePrimitive(value);
    }
    
    private Tag parsePrimitive(String value) {
        try {
            if (value.matches("[-+]?[0-9]*\\.?[0-9]+[d|D]")) {
                return new DoubleTag(Double.parseDouble(value.substring(0, value.length() - 1)));
            }
            if (value.matches("[-+]?[0-9]*\\.?[0-9]+[f|F]")) {
                return new FloatTag(Float.parseFloat(value.substring(0, value.length() - 1)));
            }
            if (value.matches("[-+]?[0-9]+[b|B]")) {
                return new ByteTag(Byte.parseByte(value.substring(0, value.length() - 1)));
            }
            if (value.matches("[-+]?[0-9]+[l|L]")) {
                return new LongTag(Long.parseLong(value.substring(0, value.length() - 1)));
            }
            if (value.matches("[-+]?[0-9]+[s|S]")) {
                return new ShortTag(Short.parseShort(value.substring(0, value.length() - 1)));
            }
            if (value.matches("[-+]?[0-9]+")) {
                return new IntTag(Integer.parseInt(value));
            }
            if (value.matches("[-+]?[0-9]*\\.?[0-9]+")) {
                return new DoubleTag(Double.parseDouble(value));
            }
            if (value.equalsIgnoreCase("false")) {
                return new ByteTag((byte)0);
            }
            if (value.equalsIgnoreCase("true")) {
                return new ByteTag((byte)1);
            }
        }
        catch (final NumberFormatException e) {
            return new StringTag(value.replace("\\\"", "\""));
        }
        if (value.startsWith("[") && value.endsWith("]")) {
            final String arrayContent = value.substring(1, value.length() - 1);
            final String[] parts = this.trimSplit(arrayContent);
            try {
                final int[] ints = new int[parts.length];
                for (int i = 0; i < parts.length; ++i) {
                    ints[i] = Integer.parseInt(parts[i].trim());
                }
                return new IntArrayTag(ints);
            }
            catch (final NumberFormatException e2) {
                return new StringTag(value);
            }
        }
        if (value.startsWith("\"") && value.endsWith("\"")) {
            value = value.substring(1, value.length() - 1);
        }
        value = value.replace("\\\"", "\"");
        final StringBuilder out = new StringBuilder();
        final char[] chars = value.toCharArray();
        for (int j = 0; j < chars.length; ++j) {
            final char c = chars[j];
            if (j < chars.length - 1 && c == '\\' && chars[j + 1] == '\\') {
                out.append("\\");
                ++j;
            }
            else {
                out.append(c);
            }
        }
        return new StringTag(out.toString());
    }
    
    private int getTagCount(final String s) throws SNbtDeserializeException {
        final Stack<Character> brackets = new Stack<Character>();
        boolean quoted = false;
        int count = 0;
        final char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; ++i) {
            final char c = chars[i];
            if (c == '\"') {
                if (this.isEscaped(s, i)) {
                    if (!quoted) {
                        throw new SNbtDeserializeException("Illegal use of \\\": " + s);
                    }
                }
                else {
                    quoted = !quoted;
                }
            }
            else if (!quoted) {
                if (c == '{' || c == '[') {
                    if (brackets.isEmpty()) {
                        ++count;
                    }
                    brackets.push(c);
                }
                else {
                    this.checkBrackets(s, c, brackets);
                }
            }
        }
        if (quoted) {
            throw new SNbtDeserializeException("Unbalanced quotation: " + s);
        }
        if (!brackets.isEmpty()) {
            throw new SNbtDeserializeException("Unbalanced brackets " + this.quotesToString(brackets) + ": " + s);
        }
        if (count == 0 && !s.isEmpty()) {
            return 1;
        }
        return count;
    }
    
    private String findPair(final String s, final boolean isArray) throws SNbtDeserializeException {
        int separatorIndex = this.getCharIndex(s, ':');
        if (separatorIndex == -1 && !isArray) {
            throw new SNbtDeserializeException("Unable to locate name/value separator for string: " + s);
        }
        final int pairSeparator = this.getCharIndex(s, ',');
        if (pairSeparator != -1 && pairSeparator < separatorIndex && !isArray) {
            throw new SNbtDeserializeException("Name error at: " + s);
        }
        if (isArray && (separatorIndex == -1 || separatorIndex > pairSeparator)) {
            separatorIndex = -1;
        }
        final Stack<Character> brackets = new Stack<Character>();
        int i = separatorIndex + 1;
        int quoteEnd = 0;
        boolean quoted = false;
        boolean hasContent = false;
        boolean isString = false;
        for (char[] chars = s.toCharArray(); i < chars.length; ++i) {
            final char c = chars[i];
            if (c == '\"') {
                if (this.isEscaped(s, i)) {
                    if (!quoted) {
                        throw new SNbtDeserializeException("Illegal use of \\\": " + s);
                    }
                }
                else {
                    quoted = !quoted;
                    if (quoted && !hasContent) {
                        isString = true;
                    }
                    if (!quoted) {
                        quoteEnd = i;
                    }
                }
            }
            else if (!quoted) {
                if (c == '{' || c == '[') {
                    brackets.push(c);
                }
                else {
                    this.checkBrackets(s, c, brackets);
                    if (c == ',' && brackets.isEmpty()) {
                        return s.substring(0, i);
                    }
                }
            }
            if (!Character.isWhitespace(c)) {
                if (!quoted && isString && quoteEnd != i) {
                    return s.substring(0, quoteEnd + 1);
                }
                hasContent = true;
            }
        }
        return s.substring(0, i);
    }
    
    private String find(String s, final boolean name, final boolean isArray) throws SNbtDeserializeException {
        if (isArray) {
            s = s.trim();
            if (s.startsWith("{") || s.startsWith("[")) {
                if (name) {
                    return "";
                }
                return s;
            }
        }
        final int separatorIndex = this.getCharIndex(s, ':');
        if (separatorIndex == -1) {
            if (!isArray) {
                throw new SNbtDeserializeException("Unable to locate name/value separator for string: " + s);
            }
            if (name) {
                return "";
            }
            return s;
        }
        else {
            if (name) {
                return s.substring(0, separatorIndex).trim();
            }
            return s.substring(separatorIndex + 1).trim();
        }
    }
    
    private int getCharIndex(final String s, final char wanted) {
        boolean quoted = true;
        final char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; ++i) {
            final char c = chars[i];
            if (c == '\"') {
                if (!this.isEscaped(s, i)) {
                    quoted = !quoted;
                }
            }
            else if (quoted) {
                if (c == wanted) {
                    return i;
                }
                if (c == '{' || c == '[') {
                    return -1;
                }
            }
        }
        return -1;
    }
    
    private String[] trimSplit(final String s) {
        final String[] split = s.split(",");
        final String[] clean = new String[split.length];
        int index = 0;
        for (final String value : split) {
            if (!value.isEmpty()) {
                clean[index++] = value;
            }
        }
        return Arrays.copyOfRange(clean, 0, index);
    }
    
    private boolean isEscaped(final String s, final int index) {
        return index > 0 && s.charAt(index - 1) == '\\' && !this.isEscaped(s, index - 1);
    }
    
    private void checkBrackets(final String s, final char close, final Stack<Character> brackets) throws SNbtDeserializeException {
        if (close == '}' && (brackets.isEmpty() || brackets.pop() != '{')) {
            throw new SNbtDeserializeException("Unbalanced curly brackets {}: " + s);
        }
        if (close == ']' && (brackets.isEmpty() || brackets.pop() != '[')) {
            throw new SNbtDeserializeException("Unbalanced square brackets []: " + s);
        }
    }
    
    private String quotesToString(final Stack<Character> quotes) {
        final StringBuilder s = new StringBuilder();
        for (final Character c : quotes) {
            s.append(c);
        }
        return s.toString();
    }
}
