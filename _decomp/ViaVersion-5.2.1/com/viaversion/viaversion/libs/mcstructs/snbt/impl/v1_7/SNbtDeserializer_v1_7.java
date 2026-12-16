// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_7;

import java.util.Iterator;
import java.util.Stack;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtDeserializeException;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.snbt.ISNbtDeserializer;

public class SNbtDeserializer_v1_7 implements ISNbtDeserializer<Tag>
{
    private static final String ARRAY_PATTERN = "\\[[-\\d|,\\s]+]";
    private static final String BYTE_PATTERN = "[-+]?[0-9]+[b|B]";
    private static final String SHORT_PATTERN = "[-+]?[0-9]+[s|S]";
    private static final String INT_PATTERN = "[-+]?[0-9]+";
    private static final String LONG_PATTERN = "[-+]?[0-9]+[l|L]";
    private static final String FLOAT_PATTERN = "[-+]?[0-9]*\\.?[0-9]+[f|F]";
    private static final String DOUBLE_PATTERN = "[-+]?[0-9]*\\.?[0-9]+[d|D]";
    private static final String SHORT_DOUBLE_PATTERN = "[-+]?[0-9]*\\.?[0-9]+";
    
    @Override
    public Tag deserialize(String s) throws SNbtDeserializeException {
        s = s.trim();
        final int tagCount = this.getTagCount(s);
        if (tagCount != 1) {
            throw new SNbtDeserializeException("Encountered multiple top tags, only one expected");
        }
        Tag tag;
        if (s.startsWith("{")) {
            tag = this.parse("tag", s);
        }
        else {
            tag = this.parse(this.find(s, true, false), this.find(s, false, false));
        }
        return tag;
    }
    
    @Override
    public Tag deserializeValue(final String s) throws SNbtDeserializeException {
        return this.parse("tag", s);
    }
    
    private Tag parse(final String name, String value) throws SNbtDeserializeException {
        value = value.trim();
        this.getTagCount(value);
        if (value.startsWith("{")) {
            if (!value.endsWith("}")) {
                throw new SNbtDeserializeException("Unable to locate ending bracket } for: " + value);
            }
            value = value.substring(1, value.length() - 1);
            final CompoundTag compound = new CompoundTag();
            while (!value.isEmpty()) {
                final String pair = this.findPair(value, false);
                if (!pair.isEmpty()) {
                    final String subName = this.find(pair, true, false);
                    final String subValue = this.find(pair, false, false);
                    compound.put(subName, this.parse(subName, subValue));
                    if (value.length() < pair.length() + 1) {
                        break;
                    }
                    final char next = value.charAt(pair.length());
                    if (next != ',' && next != '{' && next != '}' && next != '[' && next != ']') {
                        throw new SNbtDeserializeException("Unexpected token '" + name + "' at: " + value.substring(pair.length()));
                    }
                    value = value.substring(pair.length() + 1);
                }
            }
            return compound;
        }
        else {
            if (!value.startsWith("[") || value.matches("\\[[-\\d|,\\s]+]")) {
                return this.parsePrimitive(value);
            }
            if (!value.endsWith("]")) {
                throw new SNbtDeserializeException("Unable to locate ending bracket ] for: " + value);
            }
            value = value.substring(1, value.length() - 1);
            final ListTag<Tag> list = new ListTag<Tag>();
            while (!value.isEmpty()) {
                final String pair = this.findPair(value, true);
                if (!pair.isEmpty()) {
                    final String subName = this.find(pair, true, true);
                    final String subValue = this.find(pair, false, true);
                    try {
                        list.add(this.parse(subName, subValue));
                    }
                    catch (final IllegalArgumentException ex) {}
                    if (value.length() < pair.length() + 1) {
                        break;
                    }
                    final char next = value.charAt(pair.length());
                    if (next != ',' && next != '{' && next != '}' && next != '[' && next != ']') {
                        throw new SNbtDeserializeException("Unexpected token '" + name + "' at: " + value.substring(pair.length()));
                    }
                    value = value.substring(pair.length() + 1);
                }
            }
            return list;
        }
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
            if (value.startsWith("[") && value.endsWith("]")) {
                if (value.length() > 2) {
                    final String arrayContent = value.substring(1, value.length() - 1);
                    final String[] parts = arrayContent.split(",");
                    try {
                        if (parts.length <= 1) {
                            return new IntArrayTag(new int[] { Integer.parseInt(arrayContent.trim()) });
                        }
                        final int[] ints = new int[parts.length];
                        for (int i = 0; i < parts.length; ++i) {
                            ints[i] = Integer.parseInt(parts[i].trim());
                        }
                        return new IntArrayTag(ints);
                    }
                    catch (final NumberFormatException e) {
                        return new StringTag(value);
                    }
                }
                return new IntArrayTag(new int[0]);
            }
            if (value.startsWith("\"") && value.endsWith("\"") && value.length() > 2) {
                value = value.substring(1, value.length() - 1);
            }
            return new StringTag(value.replace("\\\"", "\""));
        }
        catch (final NumberFormatException e2) {
            return new StringTag(value.replace("\\\"", "\""));
        }
    }
    
    private int getTagCount(final String s) throws SNbtDeserializeException {
        final Stack<Character> brackets = new Stack<Character>();
        boolean quoted = false;
        int count = 0;
        final char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; ++i) {
            final char c = chars[i];
            if (c == '\"') {
                if (i > 0 && chars[i - 1] == '\\') {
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
        if (separatorIndex < 0 && !isArray) {
            throw new SNbtDeserializeException("Unable to locate name/value for string: " + s);
        }
        final int pairSeparator = this.getCharIndex(s, ',');
        if (pairSeparator >= 0 && pairSeparator < separatorIndex && !isArray) {
            throw new SNbtDeserializeException("Name error at: " + s);
        }
        if (isArray && (separatorIndex < 0 || separatorIndex > pairSeparator)) {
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
                if (i > 0 && chars[i - 1] == '\\') {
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
        final int separatorIndex = s.indexOf(":");
        if (separatorIndex < 0) {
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
        boolean quoted = false;
        final char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; ++i) {
            final char c = chars[i];
            if (c == '\"') {
                if (i <= 0 || chars[i - 1] != '\\') {
                    quoted = !quoted;
                }
            }
            else if (!quoted) {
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
