// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

public abstract class JSONTextSource
{
    final JSONTarget<?> target;
    private final StringBuilder builder;
    
    JSONTextSource(final JSONTarget<?> target) {
        this.target = target;
        this.builder = new StringBuilder();
    }
    
    final void parse() {
        boolean b = false;
        int nextCharAfterWhitespace;
        while ((nextCharAfterWhitespace = this.nextCharAfterWhitespace()) >= 0) {
            if (nextCharAfterWhitespace == 125 || nextCharAfterWhitespace == 93) {
                if (b) {
                    throw new IllegalArgumentException();
                }
                if (nextCharAfterWhitespace == 125) {
                    this.target.endObject();
                }
                else {
                    this.target.endArray();
                }
            }
            else if (nextCharAfterWhitespace == 44) {
                if (b || !this.target.isValueSeparatorExpected()) {
                    throw new IllegalArgumentException();
                }
                b = true;
            }
            else {
                if (b != this.target.isValueSeparatorExpected()) {
                    throw new IllegalArgumentException();
                }
                b = false;
                switch (nextCharAfterWhitespace) {
                    case 102: {
                        this.readKeyword1("false");
                        this.target.valueFalse();
                        continue;
                    }
                    case 110: {
                        this.readKeyword1("null");
                        this.target.valueNull();
                        continue;
                    }
                    case 116: {
                        this.readKeyword1("true");
                        this.target.valueTrue();
                        continue;
                    }
                    case 123: {
                        this.target.startObject();
                        continue;
                    }
                    case 91: {
                        this.target.startArray();
                        continue;
                    }
                    case 34: {
                        final String string = this.readString();
                        if (!this.target.isPropertyExpected()) {
                            this.target.valueString(string);
                            continue;
                        }
                        if (this.nextCharAfterWhitespace() != 58) {
                            throw new IllegalArgumentException();
                        }
                        this.target.member(string);
                        continue;
                    }
                    case 45: {
                        this.parseNumber(false);
                        continue;
                    }
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57: {
                        this.parseNumber(true);
                        continue;
                    }
                    default: {
                        throw new IllegalArgumentException();
                    }
                }
            }
        }
    }
    
    abstract int nextCharAfterWhitespace();
    
    abstract void readKeyword1(final String p0);
    
    abstract void parseNumber(final boolean p0);
    
    abstract int nextChar();
    
    abstract char readHex();
    
    private String readString() {
        this.builder.setLength();
        boolean b = false;
        while (true) {
            final int nextChar = this.nextChar();
            switch (nextChar) {
                case 34: {
                    if (b) {
                        throw new IllegalArgumentException();
                    }
                    return this.builder.toString();
                }
                case 92: {
                    final int nextChar2 = this.nextChar();
                    switch (nextChar2) {
                        case 34:
                        case 47:
                        case 92: {
                            this.appendNonSurrogate((char)nextChar2, b);
                            continue;
                        }
                        case 98: {
                            this.appendNonSurrogate('\b', b);
                            continue;
                        }
                        case 102: {
                            this.appendNonSurrogate('\f', b);
                            continue;
                        }
                        case 110: {
                            this.appendNonSurrogate('\n', b);
                            continue;
                        }
                        case 114: {
                            this.appendNonSurrogate('\r', b);
                            continue;
                        }
                        case 116: {
                            this.appendNonSurrogate('\t', b);
                            continue;
                        }
                        case 117: {
                            b = this.appendChar(this.readHex(), b);
                            continue;
                        }
                        default: {
                            throw new IllegalArgumentException();
                        }
                    }
                    break;
                }
                default: {
                    if (Character.isBmpCodePoint(nextChar)) {
                        b = this.appendChar((char)nextChar, b);
                        continue;
                    }
                    if (b) {
                        throw new IllegalArgumentException();
                    }
                    this.builder.appendCodePoint(nextChar);
                    b = false;
                    continue;
                }
            }
        }
    }
    
    private void appendNonSurrogate(final char c, final boolean b) {
        if (b) {
            throw new IllegalArgumentException();
        }
        this.builder.append(c);
    }
    
    private boolean appendChar(final char c, boolean b) {
        if (b != Character.isLowSurrogate(c)) {
            throw new IllegalArgumentException();
        }
        if (b) {
            b = false;
        }
        else if (Character.isHighSurrogate(c)) {
            b = true;
        }
        this.builder.append(c);
        return b;
    }
}
