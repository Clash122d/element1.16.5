// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.typed;

import org.codehaus.stax2.ri.Stax2Util;
import java.util.Iterator;
import java.util.List;
import org.codehaus.stax2.typed.Base64Variant;
import java.util.ArrayList;

public class CharArrayBase64Decoder extends Base64DecoderBase
{
    protected char[] _currSegment;
    protected int _currSegmentPtr;
    protected int _currSegmentEnd;
    protected final ArrayList<char[]> _nextSegments;
    protected int _lastSegmentOffset;
    protected int _lastSegmentEnd;
    protected int _nextSegmentIndex;
    
    public CharArrayBase64Decoder() {
        this._nextSegments = new ArrayList<char[]>();
    }
    
    public void init(final Base64Variant variant, final boolean firstChunk, final char[] lastSegment, final int lastOffset, final int lastLen, final List<char[]> segments) {
        this._variant = variant;
        if (firstChunk) {
            this._state = 0;
        }
        this._nextSegments.clear();
        if (segments == null || segments.isEmpty()) {
            this._currSegment = lastSegment;
            this._currSegmentPtr = lastOffset;
            this._currSegmentEnd = lastOffset + lastLen;
        }
        else {
            if (lastSegment == null) {
                throw new IllegalArgumentException();
            }
            final Iterator<char[]> it = segments.iterator();
            this._currSegment = it.next();
            this._currSegmentPtr = 0;
            this._currSegmentEnd = this._currSegment.length;
            while (it.hasNext()) {
                this._nextSegments.add(it.next());
            }
            this._nextSegmentIndex = 0;
            this._nextSegments.add(lastSegment);
            this._lastSegmentOffset = lastOffset;
            this._lastSegmentEnd = lastOffset + lastLen;
        }
    }
    
    @Override
    public int decode(final byte[] resultBuffer, int resultOffset, final int maxLength) throws IllegalArgumentException {
        final int origResultOffset = resultOffset;
        final int resultBufferEnd = resultOffset + maxLength;
    Label_0651:
        while (true) {
            switch (this._state) {
                case 0: {
                    while (this._currSegmentPtr < this._currSegmentEnd || this.nextSegment()) {
                        final char ch = this._currSegment[this._currSegmentPtr++];
                        if (ch > ' ') {
                            final int bits = this._variant.decodeBase64Char(ch);
                            if (bits < 0) {
                                throw this.reportInvalidChar(ch, 0);
                            }
                            this._decodedData = bits;
                        }
                    }
                    break Label_0651;
                }
                case 1: {
                    if (this._currSegmentPtr >= this._currSegmentEnd && !this.nextSegment()) {
                        this._state = 1;
                        break Label_0651;
                    }
                    final char ch = this._currSegment[this._currSegmentPtr++];
                    final int bits = this._variant.decodeBase64Char(ch);
                    if (bits < 0) {
                        throw this.reportInvalidChar(ch, 1);
                    }
                    this._decodedData = (this._decodedData << 6 | bits);
                }
                case 2: {
                    if (this._currSegmentPtr >= this._currSegmentEnd && !this.nextSegment()) {
                        this._state = 2;
                        break Label_0651;
                    }
                    final char ch = this._currSegment[this._currSegmentPtr++];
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
                    if (this._currSegmentPtr >= this._currSegmentEnd && !this.nextSegment()) {
                        this._state = 3;
                        break Label_0651;
                    }
                    final char ch = this._currSegment[this._currSegmentPtr++];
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
                        break Label_0651;
                    }
                    resultBuffer[resultOffset++] = (byte)(this._decodedData >> 16);
                }
                case 5: {
                    if (resultOffset >= resultBufferEnd) {
                        this._state = 5;
                        break Label_0651;
                    }
                    resultBuffer[resultOffset++] = (byte)(this._decodedData >> 8);
                }
                case 6: {
                    if (resultOffset >= resultBufferEnd) {
                        this._state = 6;
                        break Label_0651;
                    }
                    resultBuffer[resultOffset++] = (byte)this._decodedData;
                    this._state = 0;
                    continue;
                }
                case 7: {
                    if (this._currSegmentPtr >= this._currSegmentEnd && !this.nextSegment()) {
                        break Label_0651;
                    }
                    final char ch = this._currSegment[this._currSegmentPtr++];
                    if (!this._variant.usesPaddingChar(ch)) {
                        throw this.reportInvalidChar(ch, 3, "expected padding character '" + this._variant.getPaddingChar() + "'");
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
    
    private boolean nextSegment() {
        if (this._nextSegmentIndex < this._nextSegments.size()) {
            this._currSegment = this._nextSegments.get(this._nextSegmentIndex++);
            if (this._nextSegmentIndex == this._nextSegments.size()) {
                this._currSegmentPtr = this._lastSegmentOffset;
                this._currSegmentEnd = this._lastSegmentEnd;
            }
            else {
                this._currSegmentPtr = 0;
                this._currSegmentEnd = this._currSegment.length;
            }
            return true;
        }
        return false;
    }
}
