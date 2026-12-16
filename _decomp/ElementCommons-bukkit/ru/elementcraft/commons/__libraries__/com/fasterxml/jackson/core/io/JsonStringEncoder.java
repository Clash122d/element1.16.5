// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.ByteArrayBuilder;
import java.util.Arrays;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.TextBuffer;

public final class JsonStringEncoder
{
    private static final char[] HC;
    private static final byte[] HB;
    private static final int SURR1_FIRST = 55296;
    private static final int SURR1_LAST = 56319;
    private static final int SURR2_FIRST = 56320;
    private static final int SURR2_LAST = 57343;
    static final int MIN_CHAR_BUFFER_SIZE = 16;
    static final int MAX_CHAR_BUFFER_SIZE = 32000;
    static final int MIN_BYTE_BUFFER_SIZE = 24;
    static final int MAX_BYTE_BUFFER_SIZE = 32000;
    private static final JsonStringEncoder instance;
    
    public static JsonStringEncoder getInstance() {
        return JsonStringEncoder.instance;
    }
    
    public char[] quoteAsString(final String input) {
        final int inputLen = input.length();
        char[] outputBuffer = new char[_initialCharBufSize(inputLen)];
        final int[] escCodes = CharTypes.get7BitOutputEscapes();
        final int escCodeCount = escCodes.length;
        int inPtr = 0;
        TextBuffer textBuffer = null;
        int outPtr = 0;
        char[] qbuf = null;
    Label_0298:
        while (inPtr < inputLen) {
            while (true) {
                final char c = input.charAt(inPtr);
                if (c < escCodeCount && escCodes[c] != 0) {
                    if (qbuf == null) {
                        qbuf = this._qbuf();
                    }
                    final char d = input.charAt(inPtr++);
                    final int escCode = escCodes[d];
                    final int length = (escCode < 0) ? this._appendNumeric(d, qbuf) : this._appendNamed(escCode, qbuf);
                    if (outPtr + length > outputBuffer.length) {
                        final int first = outputBuffer.length - outPtr;
                        if (first > 0) {
                            System.arraycopy(qbuf, 0, outputBuffer, outPtr, first);
                        }
                        if (textBuffer == null) {
                            textBuffer = TextBuffer.fromInitial(outputBuffer);
                        }
                        try {
                            outputBuffer = textBuffer.finishCurrentSegment();
                        }
                        catch (final IOException e) {
                            throw new IllegalStateException(e);
                        }
                        final int second = length - first;
                        System.arraycopy(qbuf, first, outputBuffer, 0, second);
                        outPtr = second;
                    }
                    else {
                        System.arraycopy(qbuf, 0, outputBuffer, outPtr, length);
                        outPtr += length;
                    }
                    break;
                }
                if (outPtr >= outputBuffer.length) {
                    if (textBuffer == null) {
                        textBuffer = TextBuffer.fromInitial(outputBuffer);
                    }
                    try {
                        outputBuffer = textBuffer.finishCurrentSegment();
                    }
                    catch (final IOException e2) {
                        throw new IllegalStateException(e2);
                    }
                    outPtr = 0;
                }
                outputBuffer[outPtr++] = c;
                if (++inPtr >= inputLen) {
                    break Label_0298;
                }
            }
        }
        if (textBuffer == null) {
            return Arrays.copyOfRange(outputBuffer, 0, outPtr);
        }
        textBuffer.setCurrentLength(outPtr);
        try {
            return textBuffer.contentsAsArray();
        }
        catch (final IOException e3) {
            throw new IllegalStateException(e3);
        }
    }
    
    public char[] quoteAsString(final CharSequence input) {
        if (input instanceof String) {
            return this.quoteAsString((String)input);
        }
        TextBuffer textBuffer = null;
        final int inputLen = input.length();
        char[] outputBuffer = new char[_initialCharBufSize(inputLen)];
        final int[] escCodes = CharTypes.get7BitOutputEscapes();
        final int escCodeCount = escCodes.length;
        int inPtr = 0;
        int outPtr = 0;
        char[] qbuf = null;
    Label_0325:
        while (inPtr < inputLen) {
            while (true) {
                final char c = input.charAt(inPtr);
                if (c < escCodeCount && escCodes[c] != 0) {
                    if (qbuf == null) {
                        qbuf = this._qbuf();
                    }
                    final char d = input.charAt(inPtr++);
                    final int escCode = escCodes[d];
                    final int length = (escCode < 0) ? this._appendNumeric(d, qbuf) : this._appendNamed(escCode, qbuf);
                    if (outPtr + length > outputBuffer.length) {
                        final int first = outputBuffer.length - outPtr;
                        if (first > 0) {
                            System.arraycopy(qbuf, 0, outputBuffer, outPtr, first);
                        }
                        if (textBuffer == null) {
                            textBuffer = TextBuffer.fromInitial(outputBuffer);
                        }
                        try {
                            outputBuffer = textBuffer.finishCurrentSegment();
                        }
                        catch (final IOException e) {
                            throw new IllegalStateException(e);
                        }
                        final int second = length - first;
                        System.arraycopy(qbuf, first, outputBuffer, 0, second);
                        outPtr = second;
                    }
                    else {
                        System.arraycopy(qbuf, 0, outputBuffer, outPtr, length);
                        outPtr += length;
                    }
                    break;
                }
                if (outPtr >= outputBuffer.length) {
                    if (textBuffer == null) {
                        textBuffer = TextBuffer.fromInitial(outputBuffer);
                    }
                    try {
                        outputBuffer = textBuffer.finishCurrentSegment();
                    }
                    catch (final IOException e2) {
                        throw new IllegalStateException(e2);
                    }
                    outPtr = 0;
                }
                outputBuffer[outPtr++] = c;
                if (++inPtr >= inputLen) {
                    break Label_0325;
                }
            }
        }
        if (textBuffer == null) {
            return Arrays.copyOfRange(outputBuffer, 0, outPtr);
        }
        textBuffer.setCurrentLength(outPtr);
        try {
            return textBuffer.contentsAsArray();
        }
        catch (final IOException e3) {
            throw new IllegalStateException(e3);
        }
    }
    
    public void quoteAsString(final CharSequence input, final StringBuilder output) {
        final int[] escCodes = CharTypes.get7BitOutputEscapes();
        final int escCodeCount = escCodes.length;
        int inPtr = 0;
        final int inputLen = input.length();
        char[] qbuf = null;
    Label_0148:
        while (inPtr < inputLen) {
            while (true) {
                final char c = input.charAt(inPtr);
                if (c < escCodeCount && escCodes[c] != 0) {
                    if (qbuf == null) {
                        qbuf = this._qbuf();
                    }
                    final char d = input.charAt(inPtr++);
                    final int escCode = escCodes[d];
                    final int length = (escCode < 0) ? this._appendNumeric(d, qbuf) : this._appendNamed(escCode, qbuf);
                    output.append(qbuf, 0, length);
                    break;
                }
                output.append(c);
                if (++inPtr >= inputLen) {
                    break Label_0148;
                }
            }
        }
    }
    
    public byte[] quoteAsUTF8(final String text) {
        int inputPtr = 0;
        final int inputEnd = text.length();
        int outputPtr = 0;
        byte[] outputBuffer = new byte[_initialByteBufSize(inputEnd)];
        ByteArrayBuilder bb = null;
    Label_0506:
        while (inputPtr < inputEnd) {
            final int[] escCodes = CharTypes.get7BitOutputEscapes();
            while (true) {
                int ch = text.charAt(inputPtr);
                if (ch <= 127 && escCodes[ch] == 0) {
                    if (outputPtr >= outputBuffer.length) {
                        if (bb == null) {
                            bb = ByteArrayBuilder.fromInitial(outputBuffer, outputPtr);
                        }
                        outputBuffer = bb.finishCurrentSegment();
                        outputPtr = 0;
                    }
                    outputBuffer[outputPtr++] = (byte)ch;
                    if (++inputPtr >= inputEnd) {
                        break Label_0506;
                    }
                    continue;
                }
                else {
                    if (bb == null) {
                        bb = ByteArrayBuilder.fromInitial(outputBuffer, outputPtr);
                    }
                    if (outputPtr >= outputBuffer.length) {
                        outputBuffer = bb.finishCurrentSegment();
                        outputPtr = 0;
                    }
                    ch = text.charAt(inputPtr++);
                    if (ch <= 127) {
                        final int escape = escCodes[ch];
                        outputPtr = this._appendByte(ch, escape, bb, outputPtr);
                        outputBuffer = bb.getCurrentSegment();
                        break;
                    }
                    if (ch <= 2047) {
                        outputBuffer[outputPtr++] = (byte)(0xC0 | ch >> 6);
                        ch = (0x80 | (ch & 0x3F));
                    }
                    else if (ch < 55296 || ch > 57343) {
                        outputBuffer[outputPtr++] = (byte)(0xE0 | ch >> 12);
                        if (outputPtr >= outputBuffer.length) {
                            outputBuffer = bb.finishCurrentSegment();
                            outputPtr = 0;
                        }
                        outputBuffer[outputPtr++] = (byte)(0x80 | (ch >> 6 & 0x3F));
                        ch = (0x80 | (ch & 0x3F));
                    }
                    else {
                        if (ch > 56319) {
                            _illegal(ch);
                        }
                        if (inputPtr >= inputEnd) {
                            _illegal(ch);
                        }
                        ch = _convert(ch, text.charAt(inputPtr++));
                        if (ch > 1114111) {
                            _illegal(ch);
                        }
                        outputBuffer[outputPtr++] = (byte)(0xF0 | ch >> 18);
                        if (outputPtr >= outputBuffer.length) {
                            outputBuffer = bb.finishCurrentSegment();
                            outputPtr = 0;
                        }
                        outputBuffer[outputPtr++] = (byte)(0x80 | (ch >> 12 & 0x3F));
                        if (outputPtr >= outputBuffer.length) {
                            outputBuffer = bb.finishCurrentSegment();
                            outputPtr = 0;
                        }
                        outputBuffer[outputPtr++] = (byte)(0x80 | (ch >> 6 & 0x3F));
                        ch = (0x80 | (ch & 0x3F));
                    }
                    if (outputPtr >= outputBuffer.length) {
                        outputBuffer = bb.finishCurrentSegment();
                        outputPtr = 0;
                    }
                    outputBuffer[outputPtr++] = (byte)ch;
                    break;
                }
            }
        }
        if (bb == null) {
            return Arrays.copyOfRange(outputBuffer, 0, outputPtr);
        }
        return bb.completeAndCoalesce(outputPtr);
    }
    
    public byte[] encodeAsUTF8(final String text) {
        int inputPtr = 0;
        final int inputEnd = text.length();
        int outputPtr = 0;
        byte[] outputBuffer = new byte[_initialByteBufSize(inputEnd)];
        int outputEnd = outputBuffer.length;
        ByteArrayBuilder bb = null;
    Label_0455:
        while (inputPtr < inputEnd) {
            int c;
            for (c = text.charAt(inputPtr++); c <= 127; c = text.charAt(inputPtr++)) {
                if (outputPtr >= outputEnd) {
                    if (bb == null) {
                        bb = ByteArrayBuilder.fromInitial(outputBuffer, outputPtr);
                    }
                    outputBuffer = bb.finishCurrentSegment();
                    outputEnd = outputBuffer.length;
                    outputPtr = 0;
                }
                outputBuffer[outputPtr++] = (byte)c;
                if (inputPtr >= inputEnd) {
                    break Label_0455;
                }
            }
            if (bb == null) {
                bb = ByteArrayBuilder.fromInitial(outputBuffer, outputPtr);
            }
            if (outputPtr >= outputEnd) {
                outputBuffer = bb.finishCurrentSegment();
                outputEnd = outputBuffer.length;
                outputPtr = 0;
            }
            if (c < 2048) {
                outputBuffer[outputPtr++] = (byte)(0xC0 | c >> 6);
            }
            else if (c < 55296 || c > 57343) {
                outputBuffer[outputPtr++] = (byte)(0xE0 | c >> 12);
                if (outputPtr >= outputEnd) {
                    outputBuffer = bb.finishCurrentSegment();
                    outputEnd = outputBuffer.length;
                    outputPtr = 0;
                }
                outputBuffer[outputPtr++] = (byte)(0x80 | (c >> 6 & 0x3F));
            }
            else {
                if (c > 56319) {
                    _illegal(c);
                }
                if (inputPtr >= inputEnd) {
                    _illegal(c);
                }
                c = _convert(c, text.charAt(inputPtr++));
                if (c > 1114111) {
                    _illegal(c);
                }
                outputBuffer[outputPtr++] = (byte)(0xF0 | c >> 18);
                if (outputPtr >= outputEnd) {
                    outputBuffer = bb.finishCurrentSegment();
                    outputEnd = outputBuffer.length;
                    outputPtr = 0;
                }
                outputBuffer[outputPtr++] = (byte)(0x80 | (c >> 12 & 0x3F));
                if (outputPtr >= outputEnd) {
                    outputBuffer = bb.finishCurrentSegment();
                    outputEnd = outputBuffer.length;
                    outputPtr = 0;
                }
                outputBuffer[outputPtr++] = (byte)(0x80 | (c >> 6 & 0x3F));
            }
            if (outputPtr >= outputEnd) {
                outputBuffer = bb.finishCurrentSegment();
                outputEnd = outputBuffer.length;
                outputPtr = 0;
            }
            outputBuffer[outputPtr++] = (byte)(0x80 | (c & 0x3F));
        }
        if (bb == null) {
            return Arrays.copyOfRange(outputBuffer, 0, outputPtr);
        }
        return bb.completeAndCoalesce(outputPtr);
    }
    
    public byte[] encodeAsUTF8(final CharSequence text) {
        int inputPtr = 0;
        final int inputEnd = text.length();
        int outputPtr = 0;
        byte[] outputBuffer = new byte[_initialByteBufSize(inputEnd)];
        int outputEnd = outputBuffer.length;
        ByteArrayBuilder bb = null;
    Label_0463:
        while (inputPtr < inputEnd) {
            int c;
            for (c = text.charAt(inputPtr++); c <= 127; c = text.charAt(inputPtr++)) {
                if (outputPtr >= outputEnd) {
                    if (bb == null) {
                        bb = ByteArrayBuilder.fromInitial(outputBuffer, outputPtr);
                    }
                    outputBuffer = bb.finishCurrentSegment();
                    outputEnd = outputBuffer.length;
                    outputPtr = 0;
                }
                outputBuffer[outputPtr++] = (byte)c;
                if (inputPtr >= inputEnd) {
                    break Label_0463;
                }
            }
            if (bb == null) {
                bb = ByteArrayBuilder.fromInitial(outputBuffer, outputPtr);
            }
            if (outputPtr >= outputEnd) {
                outputBuffer = bb.finishCurrentSegment();
                outputEnd = outputBuffer.length;
                outputPtr = 0;
            }
            if (c < 2048) {
                outputBuffer[outputPtr++] = (byte)(0xC0 | c >> 6);
            }
            else if (c < 55296 || c > 57343) {
                outputBuffer[outputPtr++] = (byte)(0xE0 | c >> 12);
                if (outputPtr >= outputEnd) {
                    outputBuffer = bb.finishCurrentSegment();
                    outputEnd = outputBuffer.length;
                    outputPtr = 0;
                }
                outputBuffer[outputPtr++] = (byte)(0x80 | (c >> 6 & 0x3F));
            }
            else {
                if (c > 56319) {
                    _illegal(c);
                }
                if (inputPtr >= inputEnd) {
                    _illegal(c);
                }
                c = _convert(c, text.charAt(inputPtr++));
                if (c > 1114111) {
                    _illegal(c);
                }
                outputBuffer[outputPtr++] = (byte)(0xF0 | c >> 18);
                if (outputPtr >= outputEnd) {
                    outputBuffer = bb.finishCurrentSegment();
                    outputEnd = outputBuffer.length;
                    outputPtr = 0;
                }
                outputBuffer[outputPtr++] = (byte)(0x80 | (c >> 12 & 0x3F));
                if (outputPtr >= outputEnd) {
                    outputBuffer = bb.finishCurrentSegment();
                    outputEnd = outputBuffer.length;
                    outputPtr = 0;
                }
                outputBuffer[outputPtr++] = (byte)(0x80 | (c >> 6 & 0x3F));
            }
            if (outputPtr >= outputEnd) {
                outputBuffer = bb.finishCurrentSegment();
                outputEnd = outputBuffer.length;
                outputPtr = 0;
            }
            outputBuffer[outputPtr++] = (byte)(0x80 | (c & 0x3F));
        }
        if (bb == null) {
            return Arrays.copyOfRange(outputBuffer, 0, outputPtr);
        }
        return bb.completeAndCoalesce(outputPtr);
    }
    
    private char[] _qbuf() {
        final char[] qbuf = { '\\', '\0', '0', '0', '\0', '\0' };
        return qbuf;
    }
    
    private int _appendNumeric(final int value, final char[] qbuf) {
        qbuf[1] = 'u';
        qbuf[4] = JsonStringEncoder.HC[value >> 4];
        qbuf[5] = JsonStringEncoder.HC[value & 0xF];
        return 6;
    }
    
    private int _appendNamed(final int esc, final char[] qbuf) {
        qbuf[1] = (char)esc;
        return 2;
    }
    
    private int _appendByte(int ch, final int esc, final ByteArrayBuilder bb, final int ptr) {
        bb.setCurrentSegmentLength(ptr);
        bb.append(92);
        if (esc < 0) {
            bb.append(117);
            if (ch > 255) {
                final int hi = ch >> 8;
                bb.append(JsonStringEncoder.HB[hi >> 4]);
                bb.append(JsonStringEncoder.HB[hi & 0xF]);
                ch &= 0xFF;
            }
            else {
                bb.append(48);
                bb.append(48);
            }
            bb.append(JsonStringEncoder.HB[ch >> 4]);
            bb.append(JsonStringEncoder.HB[ch & 0xF]);
        }
        else {
            bb.append((byte)esc);
        }
        return bb.getCurrentSegmentLength();
    }
    
    private static int _convert(final int p1, final int p2) {
        if (p2 < 56320 || p2 > 57343) {
            throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(p1) + ", second 0x" + Integer.toHexString(p2) + "; illegal combination");
        }
        return (p1 << 10) + p2 - 56613888;
    }
    
    private static void _illegal(final int c) {
        throw new IllegalArgumentException(UTF8Writer.illegalSurrogateDesc(c));
    }
    
    static int _initialCharBufSize(final int strLen) {
        final int estimated = Math.max(16, strLen + Math.min(6 + (strLen >> 3), 1000));
        return Math.min(estimated, 32000);
    }
    
    static int _initialByteBufSize(final int strLen) {
        final int doubled = Math.max(24, strLen + 6 + (strLen >> 1));
        return Math.min(doubled, 32000);
    }
    
    static {
        HC = CharTypes.copyHexChars(true);
        HB = CharTypes.copyHexBytes(true);
        instance = new JsonStringEncoder();
    }
}
