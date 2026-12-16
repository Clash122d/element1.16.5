// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.type1;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

class Type1Lexer
{
    private static final Log LOG;
    private final ByteBuffer buffer;
    private Token aheadToken;
    private int openParens;
    
    Type1Lexer(final byte[] bytes) throws IOException {
        this.openParens = 0;
        this.buffer = ByteBuffer.wrap(bytes);
        this.aheadToken = this.readToken(null);
    }
    
    public Token nextToken() throws IOException {
        final Token curToken = this.aheadToken;
        this.aheadToken = this.readToken(curToken);
        return curToken;
    }
    
    public Token peekToken() {
        return this.aheadToken;
    }
    
    private char getChar() {
        return (char)this.buffer.get();
    }
    
    private Token readToken(final Token prevToken) throws IOException {
        boolean skip;
        do {
            skip = false;
            while (this.buffer.hasRemaining()) {
                final char c = this.getChar();
                if (c == '%') {
                    this.readComment();
                }
                else {
                    if (c == '(') {
                        return this.readString();
                    }
                    if (c == ')') {
                        throw new IOException("unexpected closing parenthesis");
                    }
                    if (c == '[') {
                        return new Token(c, Token.START_ARRAY);
                    }
                    if (c == '{') {
                        return new Token(c, Token.START_PROC);
                    }
                    if (c == ']') {
                        return new Token(c, Token.END_ARRAY);
                    }
                    if (c == '}') {
                        return new Token(c, Token.END_PROC);
                    }
                    if (c == '/') {
                        return new Token(this.readRegular(), Token.LITERAL);
                    }
                    if (c == '<') {
                        final char c2 = this.getChar();
                        if (c2 == c) {
                            return new Token("<<", Token.START_DICT);
                        }
                        this.buffer.position();
                        return new Token(c, Token.NAME);
                    }
                    else if (c == '>') {
                        final char c2 = this.getChar();
                        if (c2 == c) {
                            return new Token(">>", Token.END_DICT);
                        }
                        this.buffer.position();
                        return new Token(c, Token.NAME);
                    }
                    else if (Character.isWhitespace(c)) {
                        skip = true;
                    }
                    else if (c == '\0') {
                        Type1Lexer.LOG.warn("NULL byte in font, skipped");
                        skip = true;
                    }
                    else {
                        this.buffer.position();
                        final Token number = this.tryReadNumber();
                        if (number != null) {
                            return number;
                        }
                        final String name = this.readRegular();
                        if (name == null) {
                            throw new DamagedFontException("Could not read token at position " + this.buffer.position());
                        }
                        if (!name.equals("RD") && !name.equals("-|")) {
                            return new Token(name, Token.NAME);
                        }
                        if (prevToken != null && prevToken.getKind() == Token.INTEGER) {
                            return this.readCharString(prevToken.intValue());
                        }
                        throw new IOException("expected INTEGER before -| or RD");
                    }
                }
            }
        } while (skip);
        return null;
    }
    
    private Token tryReadNumber() {
        this.buffer.mark();
        StringBuilder sb = new StringBuilder();
        StringBuilder radix = null;
        char c = this.getChar();
        boolean hasDigit = false;
        if (c == '+' || c == '-') {
            sb.append(c);
            c = this.getChar();
        }
        while (Character.isDigit(c)) {
            sb.append(c);
            c = this.getChar();
            hasDigit = true;
        }
        if (c == '.') {
            sb.append(c);
            c = this.getChar();
        }
        else if (c == '#') {
            radix = sb;
            sb = new StringBuilder();
            c = this.getChar();
        }
        else {
            if (sb.length() == 0 || !hasDigit) {
                this.buffer.reset();
                return null;
            }
            this.buffer.position();
            return new Token(sb.toString(), Token.INTEGER);
        }
        if (!Character.isDigit(c)) {
            this.buffer.reset();
            return null;
        }
        sb.append(c);
        for (c = this.getChar(); Character.isDigit(c); c = this.getChar()) {
            sb.append(c);
        }
        if (c == 'E') {
            sb.append(c);
            c = this.getChar();
            if (c == '-') {
                sb.append(c);
                c = this.getChar();
            }
            if (!Character.isDigit(c)) {
                this.buffer.reset();
                return null;
            }
            sb.append(c);
            for (c = this.getChar(); Character.isDigit(c); c = this.getChar()) {
                sb.append(c);
            }
        }
        this.buffer.position();
        if (radix != null) {
            final Integer val = Integer.parseInt(sb.toString(), Integer.parseInt(radix.toString()));
            return new Token(val.toString(), Token.INTEGER);
        }
        return new Token(sb.toString(), Token.REAL);
    }
    
    private String readRegular() {
        final StringBuilder sb = new StringBuilder();
        while (this.buffer.hasRemaining()) {
            this.buffer.mark();
            final char c = this.getChar();
            if (Character.isWhitespace(c) || c == '(' || c == ')' || c == '<' || c == '>' || c == '[' || c == ']' || c == '{' || c == '}' || c == '/' || c == '%') {
                this.buffer.reset();
                break;
            }
            sb.append(c);
        }
        final String regular = sb.toString();
        if (regular.length() == 0) {
            return null;
        }
        return regular;
    }
    
    private String readComment() {
        final StringBuilder sb = new StringBuilder();
        while (this.buffer.hasRemaining()) {
            final char c = this.getChar();
            if (c == '\r') {
                break;
            }
            if (c == '\n') {
                break;
            }
            sb.append(c);
        }
        return sb.toString();
    }
    
    private Token readString() throws IOException {
        final StringBuilder sb = new StringBuilder();
        while (this.buffer.hasRemaining()) {
            final char c = this.getChar();
            switch (c) {
                case '(': {
                    ++this.openParens;
                    sb.append('(');
                    continue;
                }
                case ')': {
                    if (this.openParens == 0) {
                        return new Token(sb.toString(), Token.STRING);
                    }
                    sb.append(')');
                    --this.openParens;
                    continue;
                }
                case '\\': {
                    final char c2 = this.getChar();
                    switch (c2) {
                        case 'n':
                        case 'r': {
                            sb.append("\n");
                            break;
                        }
                        case 't': {
                            sb.append('\t');
                            break;
                        }
                        case 'b': {
                            sb.append('\b');
                            break;
                        }
                        case 'f': {
                            sb.append('\f');
                            break;
                        }
                        case '\\': {
                            sb.append('\\');
                            break;
                        }
                        case '(': {
                            sb.append('(');
                            break;
                        }
                        case ')': {
                            sb.append(')');
                            break;
                        }
                    }
                    if (Character.isDigit(c2)) {
                        final String num = String.valueOf(new char[] { c2, this.getChar(), this.getChar() });
                        try {
                            final Integer code = Integer.parseInt(num, 8);
                            sb.append((char)(int)code);
                        }
                        catch (final NumberFormatException ex) {
                            throw new IOException(ex);
                        }
                        continue;
                    }
                    continue;
                }
                case '\n':
                case '\r': {
                    sb.append("\n");
                    continue;
                }
                default: {
                    sb.append(c);
                    continue;
                }
            }
        }
        return null;
    }
    
    private Token readCharString(final int length) {
        this.buffer.get();
        final byte[] data = new byte[length];
        this.buffer.get(data);
        return new Token(data, Token.CHARSTRING);
    }
    
    static {
        LOG = LogFactory.getLog(Type1Lexer.class);
    }
}
