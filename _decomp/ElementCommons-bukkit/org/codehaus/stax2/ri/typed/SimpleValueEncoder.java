// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.typed;

import org.codehaus.stax2.typed.Base64Variant;

public class SimpleValueEncoder
{
    protected final char[] mBuffer;
    protected final ValueEncoderFactory mEncoderFactory;
    
    public SimpleValueEncoder() {
        this.mBuffer = new char[500];
        this.mEncoderFactory = new ValueEncoderFactory();
    }
    
    public String encodeAsString(final int[] value, final int from, final int length) {
        return this.encode(this.mEncoderFactory.getEncoder(value, from, length));
    }
    
    public String encodeAsString(final long[] value, final int from, final int length) {
        return this.encode(this.mEncoderFactory.getEncoder(value, from, length));
    }
    
    public String encodeAsString(final float[] value, final int from, final int length) {
        return this.encode(this.mEncoderFactory.getEncoder(value, from, length));
    }
    
    public String encodeAsString(final double[] value, final int from, final int length) {
        return this.encode(this.mEncoderFactory.getEncoder(value, from, length));
    }
    
    public String encodeAsString(final Base64Variant v, final byte[] value, final int from, final int length) {
        return this.encode(this.mEncoderFactory.getEncoder(v, value, from, length));
    }
    
    protected String encode(final AsciiValueEncoder enc) {
        int last = enc.encodeMore(this.mBuffer, 0, this.mBuffer.length);
        if (enc.isCompleted()) {
            return new String(this.mBuffer, 0, last);
        }
        final StringBuffer sb = new StringBuffer(this.mBuffer.length << 1);
        sb.append(this.mBuffer, 0, last);
        do {
            last = enc.encodeMore(this.mBuffer, 0, this.mBuffer.length);
            sb.append(this.mBuffer, 0, last);
        } while (!enc.isCompleted());
        return sb.toString();
    }
}
