// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.typed;

import org.codehaus.stax2.ri.Stax2Util;
import org.codehaus.stax2.typed.Base64Variant;

public final class StringBase64Decoder extends Base64DecoderBase
{
    String _currSegment;
    int _currSegmentPtr;
    int _currSegmentEnd;
    
    public void init(final Base64Variant variant, final boolean firstChunk, final String segment) {
        this._variant = variant;
        if (firstChunk) {
            this._state = 0;
        }
        this._currSegment = segment;
        this._currSegmentPtr = 0;
        this._currSegmentEnd = segment.length();
    }
    
    @Override
    public int decode(final byte[] resultBuffer, int resultOffset, final int maxLength) throws IllegalArgumentException {
        final int origResultOffset = resultOffset;
        final int resultBufferEnd = resultOffset + maxLength;
    Label_0598:
        while (true) {
            switch (this._state) {
                case 0: {
                    while (this._currSegmentPtr < this._currSegmentEnd) {
                        final char ch = this._currSegment.charAt(this._currSegmentPtr++);
                        if (ch > ' ') {
                            final int bits = this._variant.decodeBase64Char(ch);
                            if (bits < 0) {
                                throw this.reportInvalidChar(ch, 0);
                            }
                            this._decodedData = bits;
                        }
                    }
                    break Label_0598;
                }
                case 1: {
                    if (this._currSegmentPtr >= this._currSegmentEnd) {
                        this._state = 1;
                        break Label_0598;
                    }
                    final char ch = this._currSegment.charAt(this._currSegmentPtr++);
                    final int bits = this._variant.decodeBase64Char(ch);
                    if (bits < 0) {
                        throw this.reportInvalidChar(ch, 1);
                    }
                    this._decodedData = (this._decodedData << 6 | bits);
                }
                case 2: {
                    if (this._currSegmentPtr >= this._currSegmentEnd) {
                        this._state = 2;
                        break Label_0598;
                    }
                    final char ch = this._currSegment.charAt(this._currSegmentPtr++);
                    final int bits = this._variant.decodeBase64Char(ch);
                    if (bits >= 0) {
                        this._decodedData = (this._decodedData << 6 | bits);
                    }
                    if (bits != -2) {
                        throw this.reportInvalidChar(ch, 2);
                    }
                    this._state = 7;
                    continue;
                }
                case 3: {
                    if (this._currSegmentPtr >= this._currSegmentEnd) {
                        this._state = 3;
                        break Label_0598;
                    }
                    final char ch = this._currSegment.charAt(this._currSegmentPtr++);
                    final int bits = this._variant.decodeBase64Char(ch);
                    if (bits >= 0) {
                        this._decodedData = (this._decodedData << 6 | bits);
                    }
                    if (bits != -2) {
                        throw this.reportInvalidChar(ch, 3);
                    }
                    this._decodedData >>= 2;
                    this._state = 5;
                    continue;
                }
                case 4: {
                    if (resultOffset >= resultBufferEnd) {
                        this._state = 4;
                        break Label_0598;
                    }
                    resultBuffer[resultOffset++] = (byte)(this._decodedData >> 16);
                }
                case 5: {
                    if (resultOffset >= resultBufferEnd) {
                        this._state = 5;
                        break Label_0598;
                    }
                    resultBuffer[resultOffset++] = (byte)(this._decodedData >> 8);
                }
                case 6: {
                    if (resultOffset >= resultBufferEnd) {
                        this._state = 6;
                        break Label_0598;
                    }
                    resultBuffer[resultOffset++] = (byte)this._decodedData;
                    this._state = 0;
                    continue;
                }
                case 7: {
                    if (this._currSegmentPtr >= this._currSegmentEnd) {
                        break Label_0598;
                    }
                    final char ch = this._currSegment.charAt(this._currSegmentPtr++);
                    if (!this._variant.usesPaddingChar(ch)) {
                        throw this.reportInvalidChar(ch, 3, "expected padding character '='");
                    }
                    this._state = 6;
                    this._decodedData >>= 4;
                    continue;
                }
                default: {
                    throw new IllegalStateException("Illegal internal state " + this._state);
                }
            }
        }
        return resultOffset - origResultOffset;
    }
}
