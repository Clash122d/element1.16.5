// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary;

import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.CodecPolicy;
import java.io.InputStream;

public class Base32InputStream extends BaseNCodecInputStream
{
    public Base32InputStream(final InputStream in) {
        this(in, false);
    }
    
    public Base32InputStream(final InputStream in, final boolean doEncode) {
        super(in, new Base32(false), doEncode);
    }
    
    public Base32InputStream(final InputStream input, final boolean doEncode, final int lineLength, final byte[] lineSeparator) {
        super(input, new Base32(lineLength, lineSeparator), doEncode);
    }
    
    public Base32InputStream(final InputStream input, final boolean doEncode, final int lineLength, final byte[] lineSeparator, final CodecPolicy decodingPolicy) {
        super(input, new Base32(lineLength, lineSeparator, false, (byte)61, decodingPolicy), doEncode);
    }
}
