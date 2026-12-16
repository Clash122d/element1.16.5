// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command;

import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public abstract class Token implements Cloneable
{
    static final int PARAMETER = 92;
    static final int END_OF_INPUT = 93;
    static final int LITERAL = 94;
    static final int EQUAL = 95;
    static final int BIGGER_EQUAL = 96;
    static final int BIGGER = 97;
    static final int SMALLER = 98;
    static final int SMALLER_EQUAL = 99;
    static final int NOT_EQUAL = 100;
    static final int AT = 101;
    static final int MINUS_SIGN = 102;
    static final int PLUS_SIGN = 103;
    static final int CONCATENATION = 104;
    static final int OPEN_PAREN = 105;
    static final int CLOSE_PAREN = 106;
    static final int SPATIAL_INTERSECTS = 107;
    static final int ASTERISK = 108;
    static final int COMMA = 109;
    static final int DOT = 110;
    static final int OPEN_BRACE = 111;
    static final int CLOSE_BRACE = 112;
    static final int SLASH = 113;
    static final int PERCENT = 114;
    static final int SEMICOLON = 115;
    static final int COLON = 116;
    static final int OPEN_BRACKET = 117;
    static final int CLOSE_BRACKET = 118;
    static final int TILDE = 119;
    static final int COLON_COLON = 120;
    static final int COLON_EQ = 121;
    static final int NOT_TILDE = 122;
    static final String[] TOKENS;
    private int start;
    
    Token(final int start) {
        this.start = start;
    }
    
    final int start() {
        return this.start;
    }
    
    final void setStart(final int start) {
        this.start = start;
    }
    
    final void subtractFromStart(final int n) {
        this.start -= n;
    }
    
    abstract int tokenType();
    
    String asIdentifier() {
        return null;
    }
    
    boolean isQuoted() {
        return false;
    }
    
    Value value(final CastDataProvider castDataProvider) {
        return null;
    }
    
    boolean needsUnicodeConversion() {
        return false;
    }
    
    void convertUnicode(final int n) {
        throw DbException.getInternalError();
    }
    
    @Override
    protected Token clone() {
        try {
            return (Token)super.clone();
        }
        catch (final CloneNotSupportedException ex) {
            throw DbException.getInternalError();
        }
    }
    
    static {
        TOKENS = new String[] { null, null, null, "ALL", "AND", "ANY", "ARRAY", "AS", "ASYMMETRIC", "AUTHORIZATION", "BETWEEN", "CASE", "CAST", "CHECK", "CONSTRAINT", "CROSS", "CURRENT_CATALOG", "CURRENT_DATE", "CURRENT_PATH", "CURRENT_ROLE", "CURRENT_SCHEMA", "CURRENT_TIME", "CURRENT_TIMESTAMP", "CURRENT_USER", "DAY", "DEFAULT", "DISTINCT", "ELSE", "END", "EXCEPT", "EXISTS", "FALSE", "FETCH", "FOR", "FOREIGN", "FROM", "FULL", "GROUP", "HAVING", "HOUR", "IF", "IN", "INNER", "INTERSECT", "INTERVAL", "IS", "JOIN", "KEY", "LEFT", "LIKE", "LIMIT", "LOCALTIME", "LOCALTIMESTAMP", "MINUS", "MINUTE", "MONTH", "NATURAL", "NOT", "NULL", "OFFSET", "ON", "OR", "ORDER", "PRIMARY", "QUALIFY", "RIGHT", "ROW", "ROWNUM", "SECOND", "SELECT", "SESSION_USER", "SET", "SOME", "SYMMETRIC", "SYSTEM_USER", "TABLE", "TO", "TRUE", "UESCAPE", "UNION", "UNIQUE", "UNKNOWN", "USER", "USING", "VALUE", "VALUES", "WHEN", "WHERE", "WINDOW", "WITH", "YEAR", "_ROWID_", "?", null, null, "=", ">=", ">", "<", "<=", "<>", "@", "-", "+", "||", "(", ")", "&&", "*", ",", ".", "{", "}", "/", "%", ";", ":", "[", "]", "~", "::", ":=", "!~" };
    }
    
    static class IdentifierToken extends Token
    {
        private String identifier;
        private final boolean quoted;
        private boolean unicode;
        
        IdentifierToken(final int n, final String identifier, final boolean quoted, final boolean unicode) {
            super(n);
            this.identifier = identifier;
            this.quoted = quoted;
            this.unicode = unicode;
        }
        
        @Override
        int tokenType() {
            return 2;
        }
        
        @Override
        String asIdentifier() {
            return this.identifier;
        }
        
        @Override
        boolean isQuoted() {
            return this.quoted;
        }
        
        @Override
        boolean needsUnicodeConversion() {
            return this.unicode;
        }
        
        @Override
        void convertUnicode(final int n) {
            if (this.unicode) {
                this.identifier = StringUtils.decodeUnicodeStringSQL(this.identifier, n);
                this.unicode = false;
                return;
            }
            throw DbException.getInternalError();
        }
        
        @Override
        public String toString() {
            return this.quoted ? StringUtils.quoteIdentifier(this.identifier) : this.identifier;
        }
    }
    
    static final class KeywordToken extends Token
    {
        private final int type;
        
        KeywordToken(final int n, final int type) {
            super(n);
            this.type = type;
        }
        
        @Override
        int tokenType() {
            return this.type;
        }
        
        @Override
        String asIdentifier() {
            return KeywordToken.TOKENS[this.type];
        }
        
        @Override
        public String toString() {
            return KeywordToken.TOKENS[this.type];
        }
    }
    
    static final class KeywordOrIdentifierToken extends Token
    {
        private final int type;
        private final String identifier;
        
        KeywordOrIdentifierToken(final int n, final int type, final String identifier) {
            super(n);
            this.type = type;
            this.identifier = identifier;
        }
        
        @Override
        int tokenType() {
            return this.type;
        }
        
        @Override
        String asIdentifier() {
            return this.identifier;
        }
        
        @Override
        public String toString() {
            return this.identifier;
        }
    }
    
    abstract static class LiteralToken extends Token
    {
        Value value;
        
        LiteralToken(final int n) {
            super(n);
        }
        
        @Override
        final int tokenType() {
            return 94;
        }
        
        @Override
        public final String toString() {
            return this.value(null).getTraceSQL();
        }
    }
    
    static final class BinaryStringToken extends LiteralToken
    {
        private final byte[] string;
        
        BinaryStringToken(final int n, final byte[] string) {
            super(n);
            this.string = string;
        }
        
        @Override
        Value value(final CastDataProvider castDataProvider) {
            if (this.value == null) {
                this.value = ValueVarbinary.getNoCopy(this.string);
            }
            return this.value;
        }
    }
    
    static final class CharacterStringToken extends LiteralToken
    {
        String string;
        private boolean unicode;
        
        CharacterStringToken(final int n, final String string, final boolean unicode) {
            super(n);
            this.string = string;
            this.unicode = unicode;
        }
        
        @Override
        Value value(final CastDataProvider castDataProvider) {
            if (this.value == null) {
                this.value = ValueVarchar.get(this.string, castDataProvider);
            }
            return this.value;
        }
        
        @Override
        boolean needsUnicodeConversion() {
            return this.unicode;
        }
        
        @Override
        void convertUnicode(final int n) {
            if (this.unicode) {
                this.string = StringUtils.decodeUnicodeStringSQL(this.string, n);
                this.unicode = false;
                return;
            }
            throw DbException.getInternalError();
        }
    }
    
    static final class IntegerToken extends LiteralToken
    {
        private final int number;
        
        IntegerToken(final int n, final int number) {
            super(n);
            this.number = number;
        }
        
        @Override
        Value value(final CastDataProvider castDataProvider) {
            if (this.value == null) {
                this.value = ValueInteger.get(this.number);
            }
            return this.value;
        }
    }
    
    static final class BigintToken extends LiteralToken
    {
        private final long number;
        
        BigintToken(final int n, final long number) {
            super(n);
            this.number = number;
        }
        
        @Override
        Value value(final CastDataProvider castDataProvider) {
            if (this.value == null) {
                this.value = ValueBigint.get(this.number);
            }
            return this.value;
        }
    }
    
    static final class ValueToken extends LiteralToken
    {
        ValueToken(final int n, final Value value) {
            super(n);
            this.value = value;
        }
        
        @Override
        Value value(final CastDataProvider castDataProvider) {
            return this.value;
        }
    }
    
    static final class ParameterToken extends Token
    {
        int index;
        
        ParameterToken(final int n, final int index) {
            super(n);
            this.index = index;
        }
        
        @Override
        int tokenType() {
            return 92;
        }
        
        @Override
        String asIdentifier() {
            return "?";
        }
        
        int index() {
            return this.index;
        }
        
        @Override
        public String toString() {
            return (this.index == 0) ? "?" : ("?" + this.index);
        }
    }
    
    static final class EndOfInputToken extends Token
    {
        EndOfInputToken(final int n) {
            super(n);
        }
        
        @Override
        int tokenType() {
            return 93;
        }
    }
}
