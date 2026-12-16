// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.math;

import java.util.ArrayList;
import java.util.List;
import org.by1337.blib.text.MessageFormatter;
import org.by1337.blib.lang.Lang;
import java.text.ParseException;
import java.util.function.Function;

public abstract class AbstractMathParser<T>
{
    public final T TRUE;
    public final T FALSE;
    private final Function<String, T> numberParser;
    
    protected AbstractMathParser(final T aTrue, final T aFalse, final Function<String, T> numberParser) {
        this.TRUE = aTrue;
        this.FALSE = aFalse;
        this.numberParser = numberParser;
    }
    
    protected T analyze(final LexemeBuffer lexemes) throws ParseException {
        final Lexeme lexeme = lexemes.next();
        if (lexeme.type == LexemeType.EOF) {
            return null;
        }
        lexemes.back();
        return this.logical(lexemes);
    }
    
    protected abstract T mul(final T p0, final T p1);
    
    protected abstract T div(final T p0, final T p1);
    
    protected abstract T modulus(final T p0, final T p1);
    
    protected T multdiv(final LexemeBuffer buffer) throws ParseException {
        T value = this.factor(buffer);
        while (true) {
            final Lexeme lexeme = buffer.next();
            switch (lexeme.type.ordinal()) {
                case 14: {
                    value = this.mul(value, this.factor(buffer));
                    continue;
                }
                case 15: {
                    value = this.div(value, this.factor(buffer));
                    continue;
                }
                case 16: {
                    value = this.modulus(value, this.factor(buffer));
                    continue;
                }
                case 1:
                case 3:
                case 4:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 17: {
                    buffer.back();
                    return value;
                }
                default: {
                    throw new ParseException(MessageFormatter.apply(Lang.getMessage("unexpected-token"), lexeme.type), buffer.pos);
                }
            }
        }
    }
    
    protected abstract T add(final T p0, final T p1);
    
    protected abstract T sub(final T p0, final T p1);
    
    protected T plusMinus(final LexemeBuffer buffer) throws ParseException {
        T value = this.multdiv(buffer);
        while (true) {
            final Lexeme lexeme = buffer.next();
            switch (lexeme.type.ordinal()) {
                case 13: {
                    final T val1 = this.multdiv(buffer);
                    value = this.add(value, val1);
                    continue;
                }
                case 8: {
                    final T val1 = this.multdiv(buffer);
                    value = this.sub(value, val1);
                    continue;
                }
                case 1:
                case 3:
                case 4:
                case 6:
                case 7:
                case 9:
                case 10:
                case 11:
                case 12:
                case 17: {
                    buffer.back();
                    return value;
                }
                default: {
                    throw new ParseException(MessageFormatter.apply(Lang.getMessage("unexpected-token"), lexeme.type), buffer.pos);
                }
            }
        }
    }
    
    protected abstract boolean equalTo(final T p0, final T p1);
    
    protected abstract boolean notEqualTo(final T p0, final T p1);
    
    protected abstract boolean lessThan(final T p0, final T p1);
    
    protected abstract boolean greaterThan(final T p0, final T p1);
    
    protected abstract boolean greaterThanOrEqualTo(final T p0, final T p1);
    
    protected abstract boolean lessThanOrEqualTo(final T p0, final T p1);
    
    protected T logical(final LexemeBuffer buffer) throws ParseException {
        T value = this.plusMinus(buffer);
        while (true) {
            final Lexeme lexeme = buffer.next();
            switch (lexeme.type.ordinal()) {
                case 6: {
                    final T val1 = this.plusMinus(buffer);
                    value = (this.equalTo(value, val1) ? this.TRUE : this.FALSE);
                    continue;
                }
                case 3: {
                    final T val1 = this.logical(buffer);
                    value = ((value == this.TRUE && val1 == this.TRUE) ? this.TRUE : this.FALSE);
                    continue;
                }
                case 4: {
                    final T val1 = this.logical(buffer);
                    value = ((value == this.TRUE || val1 == this.TRUE) ? this.TRUE : this.FALSE);
                    continue;
                }
                case 7: {
                    final T val1 = this.plusMinus(buffer);
                    value = (this.notEqualTo(value, val1) ? this.TRUE : this.FALSE);
                    continue;
                }
                case 9: {
                    final T val1 = this.plusMinus(buffer);
                    value = (this.lessThan(value, val1) ? this.TRUE : this.FALSE);
                    continue;
                }
                case 10: {
                    final T val1 = this.plusMinus(buffer);
                    value = (this.greaterThan(value, val1) ? this.TRUE : this.FALSE);
                    continue;
                }
                case 11: {
                    final T val1 = this.plusMinus(buffer);
                    value = (this.greaterThanOrEqualTo(value, val1) ? this.TRUE : this.FALSE);
                    continue;
                }
                case 12: {
                    final T val1 = this.plusMinus(buffer);
                    value = (this.lessThanOrEqualTo(value, val1) ? this.TRUE : this.FALSE);
                    continue;
                }
                case 1:
                case 8:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17: {
                    buffer.back();
                    return value;
                }
                default: {
                    throw new ParseException(MessageFormatter.apply(Lang.getMessage("unexpected-token"), lexeme.type), buffer.pos);
                }
            }
        }
    }
    
    protected abstract T opMinus(final T p0);
    
    protected T factor(final LexemeBuffer buffer) throws ParseException {
        Lexeme lexeme = buffer.next();
        switch (lexeme.type.ordinal()) {
            case 2: {
                return this.numberParser.apply(lexeme.value);
            }
            case 5: {
                return (this.factor(buffer) == this.FALSE) ? this.TRUE : this.FALSE;
            }
            case 8: {
                return this.opMinus(this.factor(buffer));
            }
            case 0: {
                final T value = this.logical(buffer);
                lexeme = buffer.next();
                if (lexeme.type != LexemeType.CLOSE_BRACKET) {
                    throw new ParseException(MessageFormatter.apply(Lang.getMessage("unexpected-token"), lexeme.type), buffer.pos);
                }
                return value;
            }
            default: {
                throw new ParseException(MessageFormatter.apply(Lang.getMessage("unexpected-token"), lexeme.type), buffer.pos);
            }
        }
    }
    
    protected List<Lexeme> parseExp(final String expText) throws ParseException {
        final ArrayList<Lexeme> lexemes = new ArrayList<Lexeme>();
        int pos = 0;
        while (pos < expText.length()) {
            final char c = expText.charAt(pos);
            switch (c) {
                case '%': {
                    lexemes.add(new Lexeme(LexemeType.MODULUS, c));
                    ++pos;
                    continue;
                }
                case '/': {
                    lexemes.add(new Lexeme(LexemeType.OP_DIV, c));
                    ++pos;
                    continue;
                }
                case '*': {
                    lexemes.add(new Lexeme(LexemeType.OP_MUL, c));
                    ++pos;
                    continue;
                }
                case '+': {
                    lexemes.add(new Lexeme(LexemeType.OP_PLUS, c));
                    ++pos;
                    continue;
                }
                case '>': {
                    if (pos + 1 < expText.length() && expText.charAt(pos + 1) == '=') {
                        lexemes.add(new Lexeme(LexemeType.GREATER_THAN_OR_EQUAL_TO, ">="));
                        pos += 2;
                        continue;
                    }
                    lexemes.add(new Lexeme(LexemeType.GREATER_THAN, '>'));
                    ++pos;
                    continue;
                }
                case '<': {
                    if (pos + 1 < expText.length() && expText.charAt(pos + 1) == '=') {
                        lexemes.add(new Lexeme(LexemeType.LESS_THAN_OR_EQUAL_TO, "<="));
                        pos += 2;
                        continue;
                    }
                    lexemes.add(new Lexeme(LexemeType.LESS_THAN, '<'));
                    ++pos;
                    continue;
                }
                case '=': {
                    if (pos + 1 < expText.length() && expText.charAt(pos + 1) == '=') {
                        lexemes.add(new Lexeme(LexemeType.EQUAL_TO, "=="));
                        pos += 2;
                        continue;
                    }
                    throw new ParseException(MessageFormatter.apply(Lang.getMessage("expected"), '='), pos);
                }
                case '!': {
                    if (pos + 1 < expText.length() && expText.charAt(pos + 1) == '=') {
                        lexemes.add(new Lexeme(LexemeType.NOT_EQUAL_TO, "!="));
                        pos += 2;
                        continue;
                    }
                    lexemes.add(new Lexeme(LexemeType.LOGICAL_NOT, '!'));
                    ++pos;
                    continue;
                }
                case '(': {
                    lexemes.add(new Lexeme(LexemeType.OPEN_BRACKET, c));
                    ++pos;
                    continue;
                }
                case ')': {
                    lexemes.add(new Lexeme(LexemeType.CLOSE_BRACKET, c));
                    ++pos;
                    continue;
                }
                case '&': {
                    if (pos + 1 < expText.length() && expText.charAt(pos + 1) == '&') {
                        lexemes.add(new Lexeme(LexemeType.LOGICAL_AND, "&&"));
                        pos += 2;
                        continue;
                    }
                    throw new ParseException(MessageFormatter.apply(Lang.getMessage("expected"), '&'), pos);
                }
                case '|': {
                    if (pos + 1 < expText.length() && expText.charAt(pos + 1) == '|') {
                        lexemes.add(new Lexeme(LexemeType.LOGICAL_OR, "||"));
                        pos += 2;
                        continue;
                    }
                    throw new ParseException(MessageFormatter.apply(Lang.getMessage("expected"), '|'), pos);
                }
                case '-': {
                    lexemes.add(new Lexeme(LexemeType.OP_MINUS, c));
                    ++pos;
                    continue;
                }
                default: {
                    pos = this.defaultTextParser(c, pos, expText, lexemes);
                    continue;
                }
            }
        }
        lexemes.add(new Lexeme(LexemeType.EOF, ""));
        return lexemes;
    }
    
    protected abstract int defaultTextParser(final char p0, final int p1, final String p2, final List<Lexeme> p3) throws ParseException;
    
    protected enum LexemeType
    {
        OPEN_BRACKET, 
        CLOSE_BRACKET, 
        NUMBER, 
        LOGICAL_AND, 
        LOGICAL_OR, 
        LOGICAL_NOT, 
        EQUAL_TO, 
        NOT_EQUAL_TO, 
        OP_MINUS, 
        LESS_THAN, 
        GREATER_THAN, 
        GREATER_THAN_OR_EQUAL_TO, 
        LESS_THAN_OR_EQUAL_TO, 
        OP_PLUS, 
        OP_MUL, 
        OP_DIV, 
        MODULUS, 
        EOF;
    }
    
    protected static class Lexeme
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
    
    protected static class LexemeBuffer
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
        
        private int getPos() {
            return this.pos;
        }
    }
}
