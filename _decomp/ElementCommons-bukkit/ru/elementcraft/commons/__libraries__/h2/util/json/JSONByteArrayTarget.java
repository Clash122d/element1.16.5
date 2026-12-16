// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import java.nio.charset.StandardCharsets;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.util.ByteStack;
import java.io.ByteArrayOutputStream;

public final class JSONByteArrayTarget extends JSONTarget<byte[]>
{
    private static final byte[] NULL_BYTES;
    private static final byte[] FALSE_BYTES;
    private static final byte[] TRUE_BYTES;
    private static final byte[] U00_BYTES;
    private final ByteArrayOutputStream baos;
    private final ByteStack stack;
    private boolean needSeparator;
    private boolean afterName;
    
    public static ByteArrayOutputStream encodeString(final ByteArrayOutputStream byteArrayOutputStream, final String s) {
        byteArrayOutputStream.write(34);
        for (int i = 0, length = s.length(); i < length; ++i) {
            final char char1 = s.charAt(i);
            switch (char1) {
                case 8: {
                    byteArrayOutputStream.write(92);
                    byteArrayOutputStream.write(98);
                    break;
                }
                case 9: {
                    byteArrayOutputStream.write(92);
                    byteArrayOutputStream.write(116);
                    break;
                }
                case 12: {
                    byteArrayOutputStream.write(92);
                    byteArrayOutputStream.write(102);
                    break;
                }
                case 10: {
                    byteArrayOutputStream.write(92);
                    byteArrayOutputStream.write(110);
                    break;
                }
                case 13: {
                    byteArrayOutputStream.write(92);
                    byteArrayOutputStream.write(114);
                    break;
                }
                case 34: {
                    byteArrayOutputStream.write(92);
                    byteArrayOutputStream.write(34);
                    break;
                }
                case 92: {
                    byteArrayOutputStream.write(92);
                    byteArrayOutputStream.write(92);
                    break;
                }
                default: {
                    if (char1 < ' ') {
                        byteArrayOutputStream.write(JSONByteArrayTarget.U00_BYTES, 0, 4);
                        byteArrayOutputStream.write(JSONStringTarget.HEX[char1 >>> 4 & 0xF]);
                        byteArrayOutputStream.write(JSONStringTarget.HEX[char1 & '\u000f']);
                        break;
                    }
                    if (char1 < '\u0080') {
                        byteArrayOutputStream.write(char1);
                        break;
                    }
                    if (char1 < '\u0800') {
                        byteArrayOutputStream.write(0xC0 | char1 >> 6);
                        byteArrayOutputStream.write(0x80 | (char1 & '?'));
                        break;
                    }
                    if (!Character.isSurrogate(char1)) {
                        byteArrayOutputStream.write(0xE0 | char1 >> 12);
                        byteArrayOutputStream.write(0x80 | (char1 >> 6 & 0x3F));
                        byteArrayOutputStream.write(0x80 | (char1 & '?'));
                        break;
                    }
                    final char char2;
                    if (!Character.isHighSurrogate(char1) || ++i >= length || !Character.isLowSurrogate(char2 = s.charAt(i))) {
                        throw new IllegalArgumentException();
                    }
                    final int codePoint = Character.toCodePoint(char1, char2);
                    byteArrayOutputStream.write(0xF0 | codePoint >> 18);
                    byteArrayOutputStream.write(0x80 | (codePoint >> 12 & 0x3F));
                    byteArrayOutputStream.write(0x80 | (codePoint >> 6 & 0x3F));
                    byteArrayOutputStream.write(0x80 | (codePoint & 0x3F));
                    break;
                }
            }
        }
        byteArrayOutputStream.write(34);
        return byteArrayOutputStream;
    }
    
    public JSONByteArrayTarget() {
        this.baos = new ByteArrayOutputStream();
        this.stack = new ByteStack();
    }
    
    @Override
    public void startObject() {
        this.beforeValue();
        this.afterName = false;
        this.stack.push((byte)1);
        this.baos.write(123);
    }
    
    @Override
    public void endObject() {
        if (this.afterName || this.stack.poll(-1) != 1) {
            throw new IllegalStateException();
        }
        this.baos.write(125);
        this.afterValue();
    }
    
    @Override
    public void startArray() {
        this.beforeValue();
        this.afterName = false;
        this.stack.push((byte)2);
        this.baos.write(91);
    }
    
    @Override
    public void endArray() {
        if (this.stack.poll(-1) != 2) {
            throw new IllegalStateException();
        }
        this.baos.write(93);
        this.afterValue();
    }
    
    @Override
    public void member(final String s) {
        if (this.afterName || this.stack.peek(-1) != 1) {
            throw new IllegalStateException();
        }
        this.afterName = true;
        this.beforeValue();
        encodeString(this.baos, s).write(58);
    }
    
    @Override
    public void valueNull() {
        this.beforeValue();
        this.baos.write(JSONByteArrayTarget.NULL_BYTES, 0, 4);
        this.afterValue();
    }
    
    @Override
    public void valueFalse() {
        this.beforeValue();
        this.baos.write(JSONByteArrayTarget.FALSE_BYTES, 0, 5);
        this.afterValue();
    }
    
    @Override
    public void valueTrue() {
        this.beforeValue();
        this.baos.write(JSONByteArrayTarget.TRUE_BYTES, 0, 4);
        this.afterValue();
    }
    
    @Override
    public void valueNumber(final BigDecimal bigDecimal) {
        this.beforeValue();
        final String string = bigDecimal.toString();
        int index = string.indexOf(69);
        final byte[] bytes = string.getBytes(StandardCharsets.ISO_8859_1);
        if (index >= 0 && string.charAt(++index) == '+') {
            this.baos.write(bytes, 0, index);
            this.baos.write(bytes, index + 1, bytes.length - index - 1);
        }
        else {
            this.baos.write(bytes, 0, bytes.length);
        }
        this.afterValue();
    }
    
    @Override
    public void valueString(final String s) {
        this.beforeValue();
        encodeString(this.baos, s);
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
            this.baos.write(44);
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
    public byte[] getResult() {
        if (!this.stack.isEmpty() || this.baos.size() == 0) {
            throw new IllegalStateException();
        }
        return this.baos.toByteArray();
    }
    
    static {
        NULL_BYTES = "null".getBytes(StandardCharsets.ISO_8859_1);
        FALSE_BYTES = "false".getBytes(StandardCharsets.ISO_8859_1);
        TRUE_BYTES = "true".getBytes(StandardCharsets.ISO_8859_1);
        U00_BYTES = "\\u00".getBytes(StandardCharsets.ISO_8859_1);
    }
}
