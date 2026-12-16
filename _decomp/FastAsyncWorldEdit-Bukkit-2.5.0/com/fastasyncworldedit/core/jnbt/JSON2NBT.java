// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt;

import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import com.sk89q.jnbt.ListTag;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import java.util.List;
import com.sk89q.jnbt.IntArrayTag;
import com.google.common.collect.Iterables;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.IntTag;
import com.sk89q.jnbt.ShortTag;
import com.sk89q.jnbt.LongTag;
import com.sk89q.jnbt.ByteTag;
import com.sk89q.jnbt.FloatTag;
import com.sk89q.jnbt.DoubleTag;
import com.sk89q.jnbt.Tag;
import com.google.common.base.Splitter;
import java.util.Stack;
import com.sk89q.jnbt.CompoundTag;
import java.util.regex.Pattern;

public class JSON2NBT
{
    private static final Pattern INT_ARRAY_MATCHER;
    
    private JSON2NBT() {
    }
    
    public static CompoundTag getTagFromJson(String jsonString) throws NBTException {
        jsonString = jsonString.trim();
        if (!jsonString.startsWith("{")) {
            throw new NBTException("Invalid tag encountered, expected '{' as first char.");
        }
        if (topTagsCount(jsonString) != 1) {
            throw new NBTException("Encountered multiple top tags, only one expected");
        }
        return (CompoundTag)nameValueToNBT("tag", jsonString).parse();
    }
    
    public static int topTagsCount(final String str) throws NBTException {
        int i = 0;
        boolean flag = false;
        final Stack stack = new Stack();
        for (int j = 0; j < str.length(); ++j) {
            final char c0 = str.charAt(j);
            if (c0 == '\"') {
                if (isCharEscaped(str, j)) {
                    if (!flag) {
                        throw new NBTException("Illegal use of \\\": " + str);
                    }
                }
                else {
                    flag = !flag;
                }
            }
            else if (!flag) {
                if (c0 != '{' && c0 != '[') {
                    if (c0 == '}' && (stack.isEmpty() || stack.pop() != '{')) {
                        throw new NBTException("Unbalanced curly brackets {}: " + str);
                    }
                    if (c0 == ']' && (stack.isEmpty() || stack.pop() != '[')) {
                        throw new NBTException("Unbalanced square brackets []: " + str);
                    }
                }
                else {
                    if (stack.isEmpty()) {
                        ++i;
                    }
                    stack.push(c0);
                }
            }
        }
        if (flag) {
            throw new NBTException("Unbalanced quotation: " + str);
        }
        if (!stack.isEmpty()) {
            throw new NBTException("Unbalanced brackets: " + str);
        }
        if (i == 0 && !str.isEmpty()) {
            i = 1;
        }
        return i;
    }
    
    private static Any joinStrToNBT(final String... args) throws NBTException {
        return nameValueToNBT(args[0], args[1]);
    }
    
    private static Any nameValueToNBT(final String key, String value) throws NBTException {
        value = value.trim();
        if (value.startsWith("{")) {
            value = value.substring(1, value.length() - 1);
            final Compound JSON2NBT$list1 = new Compound(key);
            while (value.length() > 0) {
                final String s = nextNameValuePair(value, true);
                if (s.length() > 0) {
                    JSON2NBT$list1.tagList.add(getTagFromNameValue(s, false));
                }
                if (value.length() < s.length() + 1) {
                    break;
                }
                final char c01 = value.charAt(s.length());
                if (c01 != ',' && c01 != '{' && c01 != '}' && c01 != '[' && c01 != ']') {
                    throw new NBTException("Unexpected token '" + c01 + "' at: " + value.substring(s.length()));
                }
                value = value.substring(s.length() + 1);
            }
            return JSON2NBT$list1;
        }
        if (value.startsWith("[") && !JSON2NBT.INT_ARRAY_MATCHER.matcher(value).matches()) {
            value = value.substring(1, value.length() - 1);
            final List JSON2NBT$list2 = new List(key);
            while (value.length() > 0) {
                final String s = nextNameValuePair(value, false);
                if (s.length() > 0) {
                    JSON2NBT$list2.tagList.add(getTagFromNameValue(s, true));
                }
                if (value.length() < s.length() + 1) {
                    break;
                }
                final char c01 = value.charAt(s.length());
                if (c01 != ',' && c01 != '{' && c01 != '}' && c01 != '[' && c01 != ']') {
                    throw new NBTException("Unexpected token '" + c01 + "' at: " + value.substring(s.length()));
                }
                value = value.substring(s.length() + 1);
            }
            return JSON2NBT$list2;
        }
        return new Primitive(key, value);
    }
    
    private static Any getTagFromNameValue(final String str, final boolean isArray) throws NBTException {
        final String s = locateName(str, isArray);
        final String s2 = locateValue(str, isArray);
        return joinStrToNBT(s, s2);
    }
    
    private static String nextNameValuePair(final String str, final boolean isCompound) throws NBTException {
        int i = getNextCharIndex(str, ':');
        final int j = getNextCharIndex(str, ',');
        if (isCompound) {
            if (i == -1) {
                throw new NBTException("Unable to locate name/value separator for string: " + str);
            }
            if (j != -1 && j < i) {
                throw new NBTException("Name error at: " + str);
            }
        }
        else if (i == -1 || i > j) {
            i = -1;
        }
        return locateValueAt(str, i);
    }
    
    private static String locateValueAt(final String str, final int index) throws NBTException {
        final Stack stack = new Stack();
        int i = index + 1;
        boolean flag = false;
        boolean flag2 = false;
        boolean flag3 = false;
        int j = 0;
        while (i < str.length()) {
            final char c0 = str.charAt(i);
            if (c0 == '\"') {
                if (isCharEscaped(str, i)) {
                    if (!flag) {
                        throw new NBTException("Illegal use of \\\": " + str);
                    }
                }
                else {
                    flag = !flag;
                    if (flag && !flag3) {
                        flag2 = true;
                    }
                    if (!flag) {
                        j = i;
                    }
                }
            }
            else if (!flag) {
                if (c0 != '{' && c0 != '[') {
                    if (c0 == '}' && (stack.isEmpty() || stack.pop() != '{')) {
                        throw new NBTException("Unbalanced curly brackets {}: " + str);
                    }
                    if (c0 == ']' && (stack.isEmpty() || stack.pop() != '[')) {
                        throw new NBTException("Unbalanced square brackets []: " + str);
                    }
                    if (c0 == ',' && stack.isEmpty()) {
                        return str.substring(0, i);
                    }
                }
                else {
                    stack.push(c0);
                }
            }
            if (!Character.isWhitespace(c0)) {
                if (!flag && flag2 && j != i) {
                    return str.substring(0, j + 1);
                }
                flag3 = true;
            }
            ++i;
        }
        return str.substring(0, i);
    }
    
    private static String locateName(String str, final boolean isArray) throws NBTException {
        if (isArray) {
            str = str.trim();
            if (str.startsWith("{") || str.startsWith("[")) {
                return "";
            }
        }
        final int i = getNextCharIndex(str, ':');
        if (i != -1) {
            return str.substring(0, i).trim();
        }
        if (isArray) {
            return "";
        }
        throw new NBTException("Unable to locate name/value separator for string: " + str);
    }
    
    private static String locateValue(String str, final boolean isArray) throws NBTException {
        if (isArray) {
            str = str.trim();
            if (str.startsWith("{") || str.startsWith("[")) {
                return str;
            }
        }
        final int i = getNextCharIndex(str, ':');
        if (i != -1) {
            return str.substring(i + 1).trim();
        }
        if (isArray) {
            return str;
        }
        throw new NBTException("Unable to locate name/value separator for string: " + str);
    }
    
    private static int getNextCharIndex(final String str, final char targetChar) {
        int i = 0;
        boolean flag = true;
        while (i < str.length()) {
            final char c0 = str.charAt(i);
            if (c0 == '\"') {
                if (!isCharEscaped(str, i)) {
                    flag = !flag;
                }
            }
            else if (flag) {
                if (c0 == targetChar) {
                    return i;
                }
                if (c0 == '{' || c0 == '[') {
                    return -1;
                }
            }
            ++i;
        }
        return -1;
    }
    
    private static boolean isCharEscaped(final String str, final int index) {
        return index > 0 && str.charAt(index - 1) == '\\' && !isCharEscaped(str, index - 1);
    }
    
    static {
        INT_ARRAY_MATCHER = Pattern.compile("\\[[-+\\d|,\\s]+\\]");
    }
    
    private static class Primitive extends Any
    {
        private static final Pattern DOUBLE;
        private static final Pattern FLOAT;
        private static final Pattern BYTE;
        private static final Pattern LONG;
        private static final Pattern SHORT;
        private static final Pattern INTEGER;
        private static final Pattern DOUBLE_UNTYPED;
        private static final Splitter SPLITTER;
        protected String jsonValue;
        
        public Primitive(final String jsonIn, final String valueIn) {
            this.json = jsonIn;
            this.jsonValue = valueIn;
        }
        
        @Override
        public Tag parse() throws NBTException {
            try {
                if (Primitive.DOUBLE.matcher(this.jsonValue).matches()) {
                    return new DoubleTag(Double.parseDouble(this.jsonValue.substring(0, this.jsonValue.length() - 1)));
                }
                if (Primitive.FLOAT.matcher(this.jsonValue).matches()) {
                    return new FloatTag(Float.parseFloat(this.jsonValue.substring(0, this.jsonValue.length() - 1)));
                }
                if (Primitive.BYTE.matcher(this.jsonValue).matches()) {
                    return new ByteTag(Byte.parseByte(this.jsonValue.substring(0, this.jsonValue.length() - 1)));
                }
                if (Primitive.LONG.matcher(this.jsonValue).matches()) {
                    return new LongTag(Long.parseLong(this.jsonValue.substring(0, this.jsonValue.length() - 1)));
                }
                if (Primitive.SHORT.matcher(this.jsonValue).matches()) {
                    return new ShortTag(Short.parseShort(this.jsonValue.substring(0, this.jsonValue.length() - 1)));
                }
                if (Primitive.INTEGER.matcher(this.jsonValue).matches()) {
                    return new IntTag(Integer.parseInt(this.jsonValue));
                }
                if (Primitive.DOUBLE_UNTYPED.matcher(this.jsonValue).matches()) {
                    return new DoubleTag(Double.parseDouble(this.jsonValue));
                }
                if ("true".equalsIgnoreCase(this.jsonValue) || "false".equalsIgnoreCase(this.jsonValue)) {
                    return new ByteTag((byte)(Boolean.parseBoolean(this.jsonValue) ? 1 : 0));
                }
            }
            catch (final NumberFormatException var6) {
                this.jsonValue = this.jsonValue.replaceAll("\\\\\"", "\"");
                return new StringTag(this.jsonValue);
            }
            if (this.jsonValue.startsWith("[") && this.jsonValue.endsWith("]")) {
                final String var7 = this.jsonValue.substring(1, this.jsonValue.length() - 1);
                final String[] var8 = (String[])Iterables.toArray(Primitive.SPLITTER.split((CharSequence)var7), (Class)String.class);
                try {
                    final int[] var9 = new int[var8.length];
                    for (int j = 0; j < var8.length; ++j) {
                        var9[j] = Integer.parseInt(var8[j].trim());
                    }
                    return new IntArrayTag(var9);
                }
                catch (final NumberFormatException var10) {
                    return new StringTag(this.jsonValue);
                }
            }
            if (this.jsonValue.startsWith("\"") && this.jsonValue.endsWith("\"")) {
                this.jsonValue = this.jsonValue.substring(1, this.jsonValue.length() - 1);
            }
            this.jsonValue = this.jsonValue.replaceAll("\\\\\"", "\"");
            final StringBuilder stringbuilder = new StringBuilder();
            for (int i = 0; i < this.jsonValue.length(); ++i) {
                if (i < this.jsonValue.length() - 1 && this.jsonValue.charAt(i) == '\\' && this.jsonValue.charAt(i + 1) == '\\') {
                    stringbuilder.append('\\');
                    ++i;
                }
                else {
                    stringbuilder.append(this.jsonValue.charAt(i));
                }
            }
            return new StringTag(stringbuilder.toString());
        }
        
        static {
            DOUBLE = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[d|D]");
            FLOAT = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[f|F]");
            BYTE = Pattern.compile("[-+]?[0-9]+[b|B]");
            LONG = Pattern.compile("[-+]?[0-9]+[l|L]");
            SHORT = Pattern.compile("[-+]?[0-9]+[s|S]");
            INTEGER = Pattern.compile("[-+]?[0-9]+");
            DOUBLE_UNTYPED = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+");
            SPLITTER = Splitter.on(',').omitEmptyStrings();
        }
    }
    
    private static class List extends Any
    {
        protected java.util.List<Any> tagList;
        
        public List(final String json) {
            this.tagList = Lists.newArrayList();
            this.json = json;
        }
        
        @Override
        public Tag parse() throws NBTException {
            final ArrayList<Tag> list = new ArrayList<Tag>();
            for (final Any JSON2NBT$any : this.tagList) {
                list.add(JSON2NBT$any.parse());
            }
            final Class<? extends Tag> tagType = list.isEmpty() ? CompoundTag.class : list.get(0).getClass();
            return new ListTag(tagType, list);
        }
    }
    
    private static class Compound extends Any
    {
        protected java.util.List<Any> tagList;
        
        public Compound(final String jsonIn) {
            this.tagList = Lists.newArrayList();
            this.json = jsonIn;
        }
        
        @Override
        public Tag parse() throws NBTException {
            final HashMap<String, Tag> map = new HashMap<String, Tag>();
            for (final Any JSON2NBT$any : this.tagList) {
                map.put(JSON2NBT$any.json, JSON2NBT$any.parse());
            }
            return new CompoundTag(map);
        }
    }
    
    private abstract static class Any
    {
        protected String json;
        
        Any() {
        }
        
        public abstract Tag parse() throws NBTException;
    }
}
