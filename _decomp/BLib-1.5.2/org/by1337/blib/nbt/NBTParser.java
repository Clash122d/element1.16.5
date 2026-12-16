// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

import java.util.Iterator;
import org.by1337.blib.nbt.impl.IntArrNBT;
import org.by1337.blib.nbt.impl.LongArrNBT;
import org.by1337.blib.nbt.impl.ByteArrNBT;
import org.by1337.blib.nbt.impl.ListNBT;
import java.util.ArrayList;
import org.by1337.blib.nbt.impl.StringNBT;
import org.by1337.blib.nbt.impl.FloatNBT;
import org.by1337.blib.nbt.impl.ShortNBT;
import org.by1337.blib.nbt.impl.LongNBT;
import org.by1337.blib.nbt.impl.DoubleNBT;
import org.by1337.blib.nbt.impl.ByteNBT;
import org.by1337.blib.nbt.impl.IntNBT;
import java.util.List;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.io.File;
import org.by1337.blib.nbt.impl.CompoundTag;

public class NBTParser
{
    public static CompoundTag parseJson(final String json) {
        return parseAsCompoundTag(json, new NBTParserContext().setAllowMultipleTypeInList(true).setDoNotConvertListToArray(true));
    }
    
    private static CompoundTag parseAsCompoundTag(final File file) throws IOException {
        final byte[] encoded = Files.readAllBytes(file.toPath());
        return parseAsCompoundTag(new String(encoded, StandardCharsets.UTF_8));
    }
    
    public static CompoundTag parseAsCompoundTag(final String raw) {
        return parseAsCompoundTag(raw, NBTParserContext.empty());
    }
    
    public static CompoundTag parseAsCompoundTag(final String raw, final NBTParserContext context) {
        final List<Lexeme> list = parseExp(raw);
        final LexemeBuffer buffer = new LexemeBuffer(list);
        return parseCompoundTag(buffer, context);
    }
    
    private static CompoundTag parseCompoundTag(final LexemeBuffer buffer, final NBTParserContext context) {
        if (buffer.next().type != LexemeType.STRUCT_OPEN) {
            throw new ParseException("should start with %s", new Object[] { "{" });
        }
        final CompoundTag compoundTag = new CompoundTag();
        String name = null;
        while (true) {
            final Lexeme lexeme = buffer.next();
            switch (lexeme.type.ordinal()) {
                case 12: {
                    if (name == null) {
                        name = lexeme.value;
                        continue;
                    }
                    buffer.back();
                    compoundTag.putTag(name, parseNBT(buffer, context));
                    continue;
                }
                case 0: {
                    if (name == null) {
                        throw new ParseException("missing tag name! " + String.valueOf(lexeme));
                    }
                    buffer.back();
                    compoundTag.putTag(name, parseCompoundTag(buffer, context));
                    continue;
                }
                case 2: {
                    name = null;
                    continue;
                }
                case 3: {
                    continue;
                }
                case 4: {
                    if (name == null) {
                        throw new ParseException("missing tag name! " + String.valueOf(lexeme));
                    }
                    buffer.back();
                    compoundTag.putTag(name, parseList(buffer, context));
                    continue;
                }
                case 1: {
                    return compoundTag;
                }
                case 13: {
                    buffer.back();
                    if (name == null) {
                        throw new ParseException("missing tag name! " + String.valueOf(lexeme));
                    }
                    compoundTag.putTag(name, parseNBT(buffer, context));
                    continue;
                }
                default: {
                    throw new ParseException("Unexpected token: %s", new Object[] { lexeme });
                }
            }
        }
    }
    
    public static NBT parseNBT(final String raw) {
        return parseNBT(raw, NBTParserContext.empty());
    }
    
    public static NBT parseNBT(final String raw, final NBTParserContext context) {
        return parseNBT(new LexemeBuffer(parseExp(raw)), context);
    }
    
    static NBT parseNBT(final LexemeBuffer buffer, final NBTParserContext context) {
        final Lexeme lexeme = buffer.next();
        final LexemeType type = lexeme.type;
        if (type == LexemeType.LIST_OPEN) {
            buffer.back();
            return parseList(buffer, context);
        }
        if (type == LexemeType.STRUCT_OPEN) {
            buffer.back();
            return parseCompoundTag(buffer, context);
        }
        final String val = lexeme.value;
        if (type == LexemeType.NUMBER) {
            final Lexeme next = buffer.next();
            switch (next.type.ordinal()) {
                case 6: {
                    return IntNBT.valueOf(Integer.parseInt(val));
                }
                case 7: {
                    return ByteNBT.valueOf(Byte.parseByte(val));
                }
                case 8: {
                    return new DoubleNBT(Double.parseDouble(val));
                }
                case 9: {
                    return LongNBT.valueOf(Long.parseLong(val));
                }
                case 10: {
                    return ShortNBT.valueOf(Short.parseShort(val));
                }
                case 11: {
                    return new FloatNBT(Float.parseFloat(val));
                }
                default: {
                    buffer.back();
                    if (val.contains(".")) {
                        return new DoubleNBT(Double.parseDouble(val));
                    }
                    try {
                        return IntNBT.valueOf(Integer.parseInt(val));
                    }
                    catch (final NumberFormatException ignore) {
                        try {
                            return LongNBT.valueOf(Long.parseLong(val));
                        }
                        catch (final NumberFormatException ignore2) {
                            return new StringNBT(val);
                        }
                    }
                    break;
                }
            }
        }
        if (type == LexemeType.STRING) {
            return new StringNBT(val);
        }
        throw new ParseException("current lexeme is not number! ", new Object[] { lexeme });
    }
    
    public static NBT parseList(final String raw) {
        return parseList(raw, NBTParserContext.empty());
    }
    
    public static NBT parseList(final String raw, final NBTParserContext context) {
        return parseList(new LexemeBuffer(parseExp(raw)), context);
    }
    
    private static NBT parseList(final LexemeBuffer buffer, final NBTParserContext context) {
        if (buffer.next().type != LexemeType.LIST_OPEN) {
            throw new ParseException("Unexpected character: %s", new Object[] { buffer });
        }
        final List<NBT> list = new ArrayList<NBT>();
        LexemeType type = null;
        while (true) {
            final Lexeme lexeme = buffer.next();
            switch (lexeme.type.ordinal()) {
                case 4: {
                    buffer.back();
                    list.add(parseList(buffer, context));
                    continue;
                }
                case 0: {
                    buffer.back();
                    list.add(parseCompoundTag(buffer, context));
                    continue;
                }
                case 5: {
                    if (list.isEmpty() && type == null) {
                        return new ListNBT(list, context.isAllowMultipleTypeInList());
                    }
                    if (!list.isEmpty() && !context.isAllowMultipleTypeInList()) {
                        final Class<?> clazz = list.get(0).getClass();
                        for (final NBT nbt : list) {
                            if (nbt.getClass() != clazz) {
                                throw new ParseException("The list is non-homogeneous; its elements do not share the same class. [%s]", new Object[] { list });
                            }
                        }
                    }
                    if (context.isDoNotConvertListToArray()) {
                        return new ListNBT(list, context.isAllowMultipleTypeInList());
                    }
                    if (type == LexemeType.TYPE_BYTE) {
                        final byte[] arr = new byte[list.size()];
                        int i = 0;
                        for (final NBT nbt2 : list) {
                            arr[i] = ((ByteNBT)nbt2).getValue();
                            ++i;
                        }
                        return new ByteArrNBT(arr);
                    }
                    if (type == LexemeType.TYPE_LONG) {
                        final long[] arr2 = new long[list.size()];
                        int i = 0;
                        for (final NBT nbt2 : list) {
                            arr2[i] = ((LongNBT)nbt2).getValue();
                            ++i;
                        }
                        return new LongArrNBT(arr2);
                    }
                    if (type == LexemeType.TYPE_INT) {
                        final int[] arr3 = new int[list.size()];
                        int i = 0;
                        for (final NBT nbt2 : list) {
                            arr3[i] = ((IntNBT)nbt2).getValue();
                            ++i;
                        }
                        return new IntArrNBT(arr3);
                    }
                    return new ListNBT(list, context.isAllowMultipleTypeInList());
                }
                case 2: {
                    continue;
                }
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11: {
                    type = lexeme.type;
                    final Lexeme next = buffer.next();
                    if (next.type != LexemeType.ARR_TYPE_SEPARATOR) {
                        throw new ParseException("Unexpected token: %s", new Object[] { lexeme });
                    }
                    continue;
                }
                default: {
                    buffer.back();
                    list.add(parseNBT(buffer, context));
                    continue;
                }
            }
        }
    }
    
    static List<Lexeme> parseExp(final String expText) throws ParseException {
        final ArrayList<Lexeme> lexemes = new ArrayList<Lexeme>();
        int pos = 0;
        boolean textExpected = false;
        boolean isSingleQuote = false;
        StringBuilder text = new StringBuilder();
        StringBuilder digit = new StringBuilder();
        boolean lastIsDigit = false;
        char last = ' ';
    Label_0040:
        while (true) {
            while (pos < expText.length()) {
                lastIsDigit = (lastIsDigit ? (last == '.' || Character.isDigit(last)) : Character.isDigit(last));
                char c = expText.charAt(pos);
                if (textExpected) {
                    final StringBuilder sb = new StringBuilder();
                    while (true) {
                        switch (c) {
                            case '\\': {
                                if (pos + 1 < expText.length()) {
                                    final char next = expText.charAt(pos + 1);
                                    if (next == '\\') {
                                        sb.append('\\');
                                        pos += 2;
                                    }
                                    else if (!isSingleQuote && next == '\"') {
                                        sb.append('\"');
                                        pos += 2;
                                    }
                                    else if (next == '\'') {
                                        sb.append("'");
                                        pos += 2;
                                    }
                                    else if (next == 'u' && pos + 5 < expText.length()) {
                                        final String unicode = expText.substring(pos + 2, pos + 6);
                                        try {
                                            final char unicodeChar = (char)Integer.parseInt(unicode, 16);
                                            sb.append(unicodeChar);
                                            pos += 6;
                                        }
                                        catch (final NumberFormatException e) {
                                            throw new ParseException("Invalid Unicode escape sequence at position %s\n%s", new Object[] { pos, ParserExceptionReport.report(expText, pos) });
                                        }
                                    }
                                    else if (next == 'n') {
                                        sb.append("\n");
                                        pos += 2;
                                    }
                                    else if (next == 'r') {
                                        sb.append("\r");
                                        pos += 2;
                                    }
                                    else if (next == 't') {
                                        sb.append("\t");
                                        pos += 2;
                                    }
                                    else if (next == 's') {
                                        sb.append(" ");
                                        pos += 2;
                                    }
                                    else if (next == 'f') {
                                        sb.append("\f");
                                        pos += 2;
                                    }
                                    else {
                                        if (next != 'b') {
                                            throw new ParseException("Expect '%s' or '%s', \u0430 \u043d\u0435 '%s', at %s\n%s", new Object[] { "\\", isSingleQuote ? "\\'" : "\"", expText.charAt(pos + 1), pos + 1, ParserExceptionReport.report(expText, pos) });
                                        }
                                        sb.append("\b");
                                        pos += 2;
                                    }
                                    break;
                                }
                                throw new ParseException("The string ends unexpectedly with the character '%s' at position '%s'.\n%s", new Object[] { c, pos, ParserExceptionReport.report(expText, pos) });
                            }
                            case '\"': {
                                if (isSingleQuote) {
                                    sb.append('\"');
                                    ++pos;
                                    break;
                                }
                                textExpected = false;
                                lexemes.add(new Lexeme(LexemeType.STRING, sb.toString()));
                                ++pos;
                                continue Label_0040;
                            }
                            case '\'': {
                                if (!isSingleQuote) {
                                    sb.append("'");
                                    ++pos;
                                    break;
                                }
                                textExpected = false;
                                lexemes.add(new Lexeme(LexemeType.STRING, sb.toString()));
                                ++pos;
                                continue Label_0040;
                            }
                            default: {
                                sb.append(c);
                                ++pos;
                                break;
                            }
                        }
                        if (pos >= expText.length()) {
                            throw new ParseException("The string ends unexpectedly with the character '%s' at position '%s'.\n%s", new Object[] { c, pos, ParserExceptionReport.report(expText, pos) });
                        }
                        c = expText.charAt(pos);
                    }
                }
                else {
                    switch (c) {
                        case '{': {
                            if (!text.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.STRING, text.toString()));
                                text = new StringBuilder();
                            }
                            if (!digit.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                            }
                            lexemes.add(new Lexeme(LexemeType.STRUCT_OPEN, c));
                            ++pos;
                            break;
                        }
                        case '}': {
                            if (!text.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.STRING, text.toString()));
                                text = new StringBuilder();
                            }
                            if (!digit.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                            }
                            lexemes.add(new Lexeme(LexemeType.STRUCT_CLOSE, c));
                            ++pos;
                            break;
                        }
                        case ',': {
                            if (!text.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.STRING, text.toString()));
                                text = new StringBuilder();
                            }
                            if (!digit.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                            }
                            lexemes.add(new Lexeme(LexemeType.ELEMENT_SEPARATOR, c));
                            ++pos;
                            break;
                        }
                        case ':': {
                            if (!text.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.STRING, text.toString()));
                                text = new StringBuilder();
                            }
                            if (!digit.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                            }
                            lexemes.add(new Lexeme(LexemeType.NAME_VALUE_SEPARATOR, c));
                            ++pos;
                            break;
                        }
                        case '[': {
                            if (!text.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.STRING, text.toString()));
                                text = new StringBuilder();
                            }
                            if (!digit.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                            }
                            lexemes.add(new Lexeme(LexemeType.LIST_OPEN, c));
                            ++pos;
                            break;
                        }
                        case ']': {
                            if (!text.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.STRING, text.toString()));
                                text = new StringBuilder();
                            }
                            if (!digit.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                            }
                            lexemes.add(new Lexeme(LexemeType.LIST_CLOSE, c));
                            ++pos;
                            break;
                        }
                        case 'I':
                        case 'i': {
                            if (last == '[') {
                                lexemes.add(new Lexeme(LexemeType.TYPE_INT, c));
                                ++pos;
                                break;
                            }
                            if (lastIsDigit) {
                                if (digit.isEmpty()) {
                                    throw new ParseException("specified type of digit even though there is no digit! At position %s\n%s", new Object[] { pos, ParserExceptionReport.report(expText, pos) });
                                }
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                                lexemes.add(new Lexeme(LexemeType.TYPE_INT, c));
                            }
                            else {
                                text.append(c);
                            }
                            ++pos;
                            break;
                        }
                        case 'B':
                        case 'b': {
                            if (last == '[') {
                                lexemes.add(new Lexeme(LexemeType.TYPE_BYTE, c));
                                ++pos;
                                break;
                            }
                            if (lastIsDigit) {
                                if (digit.isEmpty()) {
                                    throw new ParseException("specified type of digit even though there is no digit! At position %s\n%s", new Object[] { pos, ParserExceptionReport.report(expText, pos) });
                                }
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                                lexemes.add(new Lexeme(LexemeType.TYPE_BYTE, c));
                            }
                            else {
                                text.append(c);
                            }
                            ++pos;
                            break;
                        }
                        case 'D':
                        case 'd': {
                            if (lastIsDigit) {
                                if (digit.isEmpty()) {
                                    throw new ParseException("specified type of digit even though there is no digit! At position %s\n%s", new Object[] { pos, ParserExceptionReport.report(expText, pos) });
                                }
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                                lexemes.add(new Lexeme(LexemeType.TYPE_DOUBLE, c));
                            }
                            else {
                                text.append(c);
                            }
                            ++pos;
                            break;
                        }
                        case 'L':
                        case 'l': {
                            if (last == '[') {
                                lexemes.add(new Lexeme(LexemeType.TYPE_LONG, c));
                                ++pos;
                                break;
                            }
                            if (lastIsDigit) {
                                if (digit.isEmpty()) {
                                    throw new ParseException("specified type of digit even though there is no digit! At position %s\n%s", new Object[] { pos, ParserExceptionReport.report(expText, pos) });
                                }
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                                lexemes.add(new Lexeme(LexemeType.TYPE_LONG, c));
                            }
                            else {
                                text.append(c);
                            }
                            ++pos;
                            break;
                        }
                        case 'S':
                        case 's': {
                            if (lastIsDigit) {
                                if (digit.isEmpty()) {
                                    throw new ParseException("specified type of digit even though there is no digit! At position %s\n%s", new Object[] { pos, ParserExceptionReport.report(expText, pos) });
                                }
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                                lexemes.add(new Lexeme(LexemeType.TYPE_SHORT, c));
                            }
                            else {
                                text.append(c);
                            }
                            ++pos;
                            break;
                        }
                        case 'F':
                        case 'f': {
                            if (lastIsDigit) {
                                if (digit.isEmpty()) {
                                    throw new ParseException("specified type of digit even though there is no digit! At position %s\n%s", new Object[] { pos, ParserExceptionReport.report(expText, pos) });
                                }
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                                lexemes.add(new Lexeme(LexemeType.TYPE_FLOAT, c));
                            }
                            else {
                                text.append(c);
                            }
                            ++pos;
                            break;
                        }
                        case ';': {
                            if (!text.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.STRING, text.toString()));
                                text = new StringBuilder();
                            }
                            if (!digit.isEmpty()) {
                                lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
                                digit = new StringBuilder();
                            }
                            lexemes.add(new Lexeme(LexemeType.ARR_TYPE_SEPARATOR, c));
                            ++pos;
                            break;
                        }
                        case '\"': {
                            textExpected = true;
                            isSingleQuote = false;
                            ++pos;
                            break;
                        }
                        case '\'': {
                            textExpected = true;
                            isSingleQuote = true;
                            ++pos;
                            break;
                        }
                        case '\b':
                        case '\t':
                        case '\n':
                        case '\f':
                        case '\r':
                        case ' ': {
                            ++pos;
                            continue;
                        }
                        default: {
                            if (!text.isEmpty() && (!Character.isDigit(c) || !text.toString().equals("-"))) {
                                text.append(c);
                            }
                            else if (Character.isDigit(c) || (c == '.' && lastIsDigit) || (c == 'E' && lastIsDigit)) {
                                if (!text.isEmpty()) {
                                    if (!text.toString().equals("-")) {
                                        throw new ParseException(String.valueOf(text) + " pos= " + pos + "\n" + ParserExceptionReport.report(expText, pos));
                                    }
                                    digit.append("-");
                                    text = new StringBuilder();
                                }
                                digit.append(c);
                            }
                            else {
                                text.append(c);
                            }
                            ++pos;
                            break;
                        }
                    }
                    last = c;
                }
            }
            break;
        }
        if (!text.isEmpty()) {
            lexemes.add(new Lexeme(LexemeType.STRING, text.toString()));
            text = new StringBuilder();
        }
        if (!digit.isEmpty()) {
            lexemes.add(new Lexeme(LexemeType.NUMBER, digit.toString()));
            digit = new StringBuilder();
        }
        lexemes.add(new Lexeme(LexemeType.EOF, ""));
        return lexemes;
    }
    
    enum LexemeType
    {
        STRUCT_OPEN, 
        STRUCT_CLOSE, 
        ELEMENT_SEPARATOR, 
        NAME_VALUE_SEPARATOR, 
        LIST_OPEN, 
        LIST_CLOSE, 
        TYPE_INT, 
        TYPE_BYTE, 
        TYPE_DOUBLE, 
        TYPE_LONG, 
        TYPE_SHORT, 
        TYPE_FLOAT, 
        STRING, 
        NUMBER, 
        ARR_TYPE_SEPARATOR, 
        EOF;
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
        
        public LexemeBuffer back() {
            --this.pos;
            return this;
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
    
    public static class ParserExceptionReport
    {
        public static String report(final String input, final int position) {
            final StringBuilder sb = new StringBuilder();
            final int len = input.length();
            final int start = Math.max(0, position - 100);
            final int end = Math.min(len, position + 100);
            sb.append("Parsing Error Report:\n");
            final String s = input.substring(start, end);
            final String replaced = s.replace("\n", "\\n");
            sb.append(replaced);
            sb.append("\n");
            sb.append(" ".repeat(Math.max(0, position - start + (replaced.length() - s.length()) - 2))).append("^^^");
            return sb.toString();
        }
    }
    
    public static class ParseException extends IllegalArgumentException
    {
        public ParseException() {
        }
        
        public ParseException(final String s) {
            super(s);
        }
        
        public ParseException(final String s, final Object... objects) {
            super(String.format(s, objects));
        }
    }
}
