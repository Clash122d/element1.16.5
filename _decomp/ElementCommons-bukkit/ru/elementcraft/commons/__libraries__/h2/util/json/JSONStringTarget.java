// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.util.ByteStack;

public final class JSONStringTarget extends JSONTarget<String>
{
    static final char[] HEX;
    static final byte OBJECT = 1;
    static final byte ARRAY = 2;
    private final StringBuilder builder;
    private final ByteStack stack;
    private final boolean asciiPrintableOnly;
    private boolean needSeparator;
    private boolean afterName;
    
    public static StringBuilder encodeString(final StringBuilder sb, final String s, final boolean b) {
        sb.append('\"');
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            switch (char1) {
                case 8: {
                    sb.append("\\b");
                    break;
                }
                case 9: {
                    sb.append("\\t");
                    break;
                }
                case 12: {
                    sb.append("\\f");
                    break;
                }
                case 10: {
                    sb.append("\\n");
                    break;
                }
                case 13: {
                    sb.append("\\r");
                    break;
                }
                case 34: {
                    sb.append("\\\"");
                    break;
                }
                case 39: {
                    if (b) {
                        sb.append("\\u0027");
                        break;
                    }
                    sb.append('\'');
                    break;
                }
                case 92: {
                    sb.append("\\\\");
                    break;
                }
                default: {
                    if (char1 < ' ') {
                        sb.append("\\u00").append(JSONStringTarget.HEX[char1 >>> 4 & 0xF]).append(JSONStringTarget.HEX[char1 & '\u000f']);
                        break;
                    }
                    if (!b || char1 <= '\u007f') {
                        sb.append(char1);
                        break;
                    }
                    sb.append("\\u").append(JSONStringTarget.HEX[char1 >>> 12 & 0xF]).append(JSONStringTarget.HEX[char1 >>> 8 & 0xF]).append(JSONStringTarget.HEX[char1 >>> 4 & 0xF]).append(JSONStringTarget.HEX[char1 & '\u000f']);
                    break;
                }
            }
        }
        return sb.append('\"');
    }
    
    public JSONStringTarget() {
        this(false);
    }
    
    public JSONStringTarget(final boolean asciiPrintableOnly) {
        this.builder = new StringBuilder();
        this.stack = new ByteStack();
        this.asciiPrintableOnly = asciiPrintableOnly;
    }
    
    @Override
    public void startObject() {
        this.beforeValue();
        this.afterName = false;
        this.stack.push((byte)1);
        this.builder.append('{');
    }
    
    @Override
    public void endObject() {
        if (this.afterName || this.stack.poll(-1) != 1) {
            throw new IllegalStateException();
        }
        this.builder.append('}');
        this.afterValue();
    }
    
    @Override
    public void startArray() {
        this.beforeValue();
        this.afterName = false;
        this.stack.push((byte)2);
        this.builder.append('[');
    }
    
    @Override
    public void endArray() {
        if (this.stack.poll(-1) != 2) {
            throw new IllegalStateException();
        }
        this.builder.append(']');
        this.afterValue();
    }
    
    @Override
    public void member(final String s) {
        if (this.afterName || this.stack.peek(-1) != 1) {
            throw new IllegalStateException();
        }
        this.afterName = true;
        this.beforeValue();
        encodeString(this.builder, s, this.asciiPrintableOnly).append(':');
    }
    
    @Override
    public void valueNull() {
        this.beforeValue();
        this.builder.append("null");
        this.afterValue();
    }
    
    @Override
    public void valueFalse() {
        this.beforeValue();
        this.builder.append("false");
        this.afterValue();
    }
    
    @Override
    public void valueTrue() {
        this.beforeValue();
        this.builder.append("true");
        this.afterValue();
    }
    
    @Override
    public void valueNumber(final BigDecimal bigDecimal) {
        this.beforeValue();
        final String string = bigDecimal.toString();
        int index = string.indexOf(69);
        if (index >= 0 && string.charAt(++index) == '+') {
            this.builder.append(string, 0, index).append(string, index + 1, string.length());
        }
        else {
            this.builder.append(string);
        }
        this.afterValue();
    }
    
    @Override
    public void valueString(final String s) {
        this.beforeValue();
        encodeString(this.builder, s, this.asciiPrintableOnly);
        this.afterValue();
    }
    
    private void beforeValue() {
        if (!this.afterName && this.stack.peek(-1) == 1) {
            throw new IllegalStateException();
        }
        if (this.needSeparator) {
            if (this.stack.isEmpty()) {
                throw new IllegalStateException();
            }
            this.needSeparator = false;
            this.builder.append(',');
        }
    }
    
    private void afterValue() {
        this.needSeparator = true;
        this.afterName = false;
    }
    
    @Override
    public boolean isPropertyExpected() {
        return !this.afterName && this.stack.peek(-1) == 1;
    }
    
    @Override
    public boolean isValueSeparatorExpected() {
        return this.needSeparator;
    }
    
    @Override
    public String getResult() {
        if (!this.stack.isEmpty() || this.builder.length() == 0) {
            throw new IllegalStateException();
        }
        return this.builder.toString();
    }
    
    static {
        HEX = "0123456789abcdef".toCharArray();
    }
}
