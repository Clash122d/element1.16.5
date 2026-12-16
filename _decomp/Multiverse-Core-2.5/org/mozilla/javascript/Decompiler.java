// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class Decompiler
{
    public static final int ONLY_BODY_FLAG = 1;
    public static final int TO_SOURCE_FLAG = 2;
    public static final int INITIAL_INDENT_PROP = 1;
    public static final int INDENT_GAP_PROP = 2;
    public static final int CASE_GAP_PROP = 3;
    private static final int FUNCTION_END = 167;
    private char[] sourceBuffer;
    private int sourceTop;
    private static final boolean printSource = false;
    
    public Decompiler() {
        this.sourceBuffer = new char[128];
    }
    
    String getEncodedSource() {
        return this.sourceToString(0);
    }
    
    int getCurrentOffset() {
        return this.sourceTop;
    }
    
    int markFunctionStart(final int functionType) {
        final int savedOffset = this.getCurrentOffset();
        if (functionType != 4) {
            this.addToken(110);
            this.append((char)functionType);
        }
        return savedOffset;
    }
    
    int markFunctionEnd(final int functionStart) {
        final int offset = this.getCurrentOffset();
        this.append('§');
        return offset;
    }
    
    void addToken(final int token) {
        if (token < 0 || token > 166) {
            throw new IllegalArgumentException();
        }
        this.append((char)token);
    }
    
    void addEOL(final int token) {
        if (token < 0 || token > 166) {
            throw new IllegalArgumentException();
        }
        this.append((char)token);
        this.append('\u0001');
    }
    
    void addName(final String str) {
        this.addToken(39);
        this.appendString(str);
    }
    
    void addString(final String str) {
        this.addToken(41);
        this.appendString(str);
    }
    
    void addRegexp(final String regexp, final String flags) {
        this.addToken(48);
        this.appendString(String.valueOf('/') + regexp + '/' + flags);
    }
    
    void addNumber(final double n) {
        this.addToken(40);
        long lbits = (long)n;
        if (lbits != n) {
            lbits = Double.doubleToLongBits(n);
            this.append('D');
            this.append((char)(lbits >> 48));
            this.append((char)(lbits >> 32));
            this.append((char)(lbits >> 16));
            this.append((char)lbits);
        }
        else {
            if (lbits < 0L) {
                Kit.codeBug();
            }
            if (lbits <= 65535L) {
                this.append('S');
                this.append((char)lbits);
            }
            else {
                this.append('J');
                this.append((char)(lbits >> 48));
                this.append((char)(lbits >> 32));
                this.append((char)(lbits >> 16));
                this.append((char)lbits);
            }
        }
    }
    
    private void appendString(final String str) {
        final int L = str.length();
        int lengthEncodingSize = 1;
        if (L >= 32768) {
            lengthEncodingSize = 2;
        }
        final int nextTop = this.sourceTop + lengthEncodingSize + L;
        if (nextTop > this.sourceBuffer.length) {
            this.increaseSourceCapacity(nextTop);
        }
        if (L >= 32768) {
            this.sourceBuffer[this.sourceTop] = (char)(0x8000 | L >>> 16);
            ++this.sourceTop;
        }
        this.sourceBuffer[this.sourceTop] = (char)L;
        ++this.sourceTop;
        str.getChars(0, L, this.sourceBuffer, this.sourceTop);
        this.sourceTop = nextTop;
    }
    
    private void append(final char c) {
        if (this.sourceTop == this.sourceBuffer.length) {
            this.increaseSourceCapacity(this.sourceTop + 1);
        }
        this.sourceBuffer[this.sourceTop] = c;
        ++this.sourceTop;
    }
    
    private void increaseSourceCapacity(final int minimalCapacity) {
        if (minimalCapacity <= this.sourceBuffer.length) {
            Kit.codeBug();
        }
        int newCapacity = this.sourceBuffer.length * 2;
        if (newCapacity < minimalCapacity) {
            newCapacity = minimalCapacity;
        }
        final char[] tmp = new char[newCapacity];
        System.arraycopy(this.sourceBuffer, 0, tmp, 0, this.sourceTop);
        this.sourceBuffer = tmp;
    }
    
    private String sourceToString(final int offset) {
        if (offset < 0 || this.sourceTop < offset) {
            Kit.codeBug();
        }
        return new String(this.sourceBuffer, offset, this.sourceTop - offset);
    }
    
    public static String decompile(final String source, final int flags, final UintMap properties) {
        final int length = source.length();
        if (length == 0) {
            return "";
        }
        int indent = properties.getInt(1, 0);
        if (indent < 0) {
            throw new IllegalArgumentException();
        }
        final int indentGap = properties.getInt(2, 4);
        if (indentGap < 0) {
            throw new IllegalArgumentException();
        }
        final int caseGap = properties.getInt(3, 2);
        if (caseGap < 0) {
            throw new IllegalArgumentException();
        }
        final StringBuilder result = new StringBuilder();
        final boolean justFunctionBody = (flags & 0x1) != 0x0;
        final boolean toSource = (flags & 0x2) != 0x0;
        int braceNesting = 0;
        boolean afterFirstEOL = false;
        int i = 0;
        int topFunctionType;
        if (source.charAt(i) == '\u0089') {
            ++i;
            topFunctionType = -1;
        }
        else {
            topFunctionType = source.charAt(i + 1);
        }
        if (!toSource) {
            result.append('\n');
            for (int j = 0; j < indent; ++j) {
                result.append(' ');
            }
        }
        else if (topFunctionType == 2) {
            result.append('(');
        }
        while (i < length) {
            switch (source.charAt(i)) {
                case '\u0098':
                case '\u0099':
                case '¤': {
                    if (source.charAt(i) == '\u0098') {
                        result.append("get ");
                    }
                    else if (source.charAt(i) == '\u0099') {
                        result.append("set ");
                    }
                    ++i;
                    i = printSourceString(source, i + 1, false, result);
                    ++i;
                    break;
                }
                case '\'':
                case '0': {
                    i = printSourceString(source, i + 1, false, result);
                    continue;
                }
                case ')': {
                    i = printSourceString(source, i + 1, true, result);
                    continue;
                }
                case '(': {
                    i = printSourceNumber(source, i + 1, result);
                    continue;
                }
                case '-': {
                    result.append("true");
                    break;
                }
                case ',': {
                    result.append("false");
                    break;
                }
                case '*': {
                    result.append("null");
                    break;
                }
                case '+': {
                    result.append("this");
                    break;
                }
                case 'n': {
                    ++i;
                    result.append("function ");
                    break;
                }
                case '§': {
                    break;
                }
                case 'Z': {
                    result.append(", ");
                    break;
                }
                case 'V': {
                    ++braceNesting;
                    if (1 == getNext(source, length, i)) {
                        indent += indentGap;
                    }
                    result.append('{');
                    break;
                }
                case 'W': {
                    --braceNesting;
                    if (justFunctionBody && braceNesting == 0) {
                        break;
                    }
                    result.append('}');
                    switch (getNext(source, length, i)) {
                        case 1:
                        case 167: {
                            indent -= indentGap;
                            break;
                        }
                        case 114:
                        case 118: {
                            indent -= indentGap;
                            result.append(' ');
                            break;
                        }
                    }
                    break;
                }
                case 'X': {
                    result.append('(');
                    break;
                }
                case 'Y': {
                    result.append(')');
                    if (86 == getNext(source, length, i)) {
                        result.append(' ');
                        break;
                    }
                    break;
                }
                case 'T': {
                    result.append('[');
                    break;
                }
                case 'U': {
                    result.append(']');
                    break;
                }
                case '\u0001': {
                    if (toSource) {
                        break;
                    }
                    boolean newLine = true;
                    if (!afterFirstEOL) {
                        afterFirstEOL = true;
                        if (justFunctionBody) {
                            result.setLength();
                            indent -= indentGap;
                            newLine = false;
                        }
                    }
                    if (newLine) {
                        result.append('\n');
                    }
                    if (i + 1 < length) {
                        int less = 0;
                        final int nextToken = source.charAt(i + 1);
                        if (nextToken == 116 || nextToken == 117) {
                            less = indentGap - caseGap;
                        }
                        else if (nextToken == 87) {
                            less = indentGap;
                        }
                        else if (nextToken == 39) {
                            final int afterName = getSourceStringEnd(source, i + 2);
                            if (source.charAt(afterName) == 'h') {
                                less = indentGap;
                            }
                        }
                        while (less < indent) {
                            result.append(' ');
                            ++less;
                        }
                        break;
                    }
                    break;
                }
                case 'm': {
                    result.append('.');
                    break;
                }
                case '\u001e': {
                    result.append("new ");
                    break;
                }
                case '\u001f': {
                    result.append("delete ");
                    break;
                }
                case 'q': {
                    result.append("if ");
                    break;
                }
                case 'r': {
                    result.append("else ");
                    break;
                }
                case 'x': {
                    result.append("for ");
                    break;
                }
                case '4': {
                    result.append(" in ");
                    break;
                }
                case '|': {
                    result.append("with ");
                    break;
                }
                case 'v': {
                    result.append("while ");
                    break;
                }
                case 'w': {
                    result.append("do ");
                    break;
                }
                case 'R': {
                    result.append("try ");
                    break;
                }
                case '}': {
                    result.append("catch ");
                    break;
                }
                case '~': {
                    result.append("finally ");
                    break;
                }
                case '2': {
                    result.append("throw ");
                    break;
                }
                case 's': {
                    result.append("switch ");
                    break;
                }
                case 'y': {
                    result.append("break");
                    if (39 == getNext(source, length, i)) {
                        result.append(' ');
                        break;
                    }
                    break;
                }
                case 'z': {
                    result.append("continue");
                    if (39 == getNext(source, length, i)) {
                        result.append(' ');
                        break;
                    }
                    break;
                }
                case 't': {
                    result.append("case ");
                    break;
                }
                case 'u': {
                    result.append("default");
                    break;
                }
                case '\u0004': {
                    result.append("return");
                    if (83 != getNext(source, length, i)) {
                        result.append(' ');
                        break;
                    }
                    break;
                }
                case '{': {
                    result.append("var ");
                    break;
                }
                case '\u009a': {
                    result.append("let ");
                    break;
                }
                case 'S': {
                    result.append(';');
                    if (1 != getNext(source, length, i)) {
                        result.append(' ');
                        break;
                    }
                    break;
                }
                case '[': {
                    result.append(" = ");
                    break;
                }
                case 'b': {
                    result.append(" += ");
                    break;
                }
                case 'c': {
                    result.append(" -= ");
                    break;
                }
                case 'd': {
                    result.append(" *= ");
                    break;
                }
                case 'e': {
                    result.append(" /= ");
                    break;
                }
                case 'f': {
                    result.append(" %= ");
                    break;
                }
                case '\\': {
                    result.append(" |= ");
                    break;
                }
                case ']': {
                    result.append(" ^= ");
                    break;
                }
                case '^': {
                    result.append(" &= ");
                    break;
                }
                case '_': {
                    result.append(" <<= ");
                    break;
                }
                case '`': {
                    result.append(" >>= ");
                    break;
                }
                case 'a': {
                    result.append(" >>>= ");
                    break;
                }
                case 'g': {
                    result.append(" ? ");
                    break;
                }
                case 'C': {
                    result.append(": ");
                    break;
                }
                case 'h': {
                    if (1 == getNext(source, length, i)) {
                        result.append(':');
                        break;
                    }
                    result.append(" : ");
                    break;
                }
                case 'i': {
                    result.append(" || ");
                    break;
                }
                case 'j': {
                    result.append(" && ");
                    break;
                }
                case '\t': {
                    result.append(" | ");
                    break;
                }
                case '\n': {
                    result.append(" ^ ");
                    break;
                }
                case '\u000b': {
                    result.append(" & ");
                    break;
                }
                case '.': {
                    result.append(" === ");
                    break;
                }
                case '/': {
                    result.append(" !== ");
                    break;
                }
                case '\f': {
                    result.append(" == ");
                    break;
                }
                case '\r': {
                    result.append(" != ");
                    break;
                }
                case '\u000f': {
                    result.append(" <= ");
                    break;
                }
                case '\u000e': {
                    result.append(" < ");
                    break;
                }
                case '\u0011': {
                    result.append(" >= ");
                    break;
                }
                case '\u0010': {
                    result.append(" > ");
                    break;
                }
                case '5': {
                    result.append(" instanceof ");
                    break;
                }
                case '\u0012': {
                    result.append(" << ");
                    break;
                }
                case '\u0013': {
                    result.append(" >> ");
                    break;
                }
                case '\u0014': {
                    result.append(" >>> ");
                    break;
                }
                case ' ': {
                    result.append("typeof ");
                    break;
                }
                case '\u007f': {
                    result.append("void ");
                    break;
                }
                case '\u009b': {
                    result.append("const ");
                    break;
                }
                case 'I': {
                    result.append("yield ");
                    break;
                }
                case '\u001a': {
                    result.append('!');
                    break;
                }
                case '\u001b': {
                    result.append('~');
                    break;
                }
                case '\u001c': {
                    result.append('+');
                    break;
                }
                case '\u001d': {
                    result.append('-');
                    break;
                }
                case 'k': {
                    result.append("++");
                    break;
                }
                case 'l': {
                    result.append("--");
                    break;
                }
                case '\u0015': {
                    result.append(" + ");
                    break;
                }
                case '\u0016': {
                    result.append(" - ");
                    break;
                }
                case '\u0017': {
                    result.append(" * ");
                    break;
                }
                case '\u0018': {
                    result.append(" / ");
                    break;
                }
                case '\u0019': {
                    result.append(" % ");
                    break;
                }
                case '\u0091': {
                    result.append("::");
                    break;
                }
                case '\u0090': {
                    result.append("..");
                    break;
                }
                case '\u0093': {
                    result.append(".(");
                    break;
                }
                case '\u0094': {
                    result.append('@');
                    break;
                }
                case '¡': {
                    result.append("debugger;\n");
                    break;
                }
                case '¥': {
                    result.append(" => ");
                    break;
                }
                default: {
                    throw new RuntimeException("Token: " + Token.name(source.charAt(i)));
                }
            }
            ++i;
        }
        if (!toSource) {
            if (!justFunctionBody) {
                result.append('\n');
            }
        }
        else if (topFunctionType == 2) {
            result.append(')');
        }
        return result.toString();
    }
    
    private static int getNext(final String source, final int length, final int i) {
        return (i + 1 < length) ? source.charAt(i + 1) : '\0';
    }
    
    private static int getSourceStringEnd(final String source, final int offset) {
        return printSourceString(source, offset, false, null);
    }
    
    private static int printSourceString(final String source, int offset, final boolean asQuotedString, final StringBuilder sb) {
        int length = source.charAt(offset);
        ++offset;
        if ((0x8000 & length) != 0x0) {
            length = ((0x7FFF & length) << 16 | source.charAt(offset));
            ++offset;
        }
        if (sb != null) {
            final String str = source.substring(offset, offset + length);
            if (!asQuotedString) {
                sb.append(str);
            }
            else {
                sb.append('\"');
                sb.append(ScriptRuntime.escapeString(str));
                sb.append('\"');
            }
        }
        return offset + length;
    }
    
    private static int printSourceNumber(final String source, int offset, final StringBuilder sb) {
        double number = 0.0;
        final char type = source.charAt(offset);
        ++offset;
        if (type == 'S') {
            if (sb != null) {
                final int ival = source.charAt(offset);
                number = ival;
            }
            ++offset;
        }
        else {
            if (type != 'J' && type != 'D') {
                throw new RuntimeException();
            }
            if (sb != null) {
                long lbits = (long)source.charAt(offset) << 48;
                lbits |= (long)source.charAt(offset + 1) << 32;
                lbits |= (long)source.charAt(offset + 2) << 16;
                lbits |= source.charAt(offset + 3);
                if (type == 'J') {
                    number = (double)lbits;
                }
                else {
                    number = Double.longBitsToDouble(lbits);
                }
            }
            offset += 4;
        }
        if (sb != null) {
            sb.append(ScriptRuntime.numberToString(number, 10));
        }
        return offset;
    }
}
