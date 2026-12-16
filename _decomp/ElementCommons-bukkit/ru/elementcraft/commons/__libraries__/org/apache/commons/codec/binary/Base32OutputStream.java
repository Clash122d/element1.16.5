// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary;

import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.CodecPolicy;
import java.io.OutputStream;

public class Base32OutputStream extends BaseNCodecOutputStream
{
    public Base32OutputStream(final OutputStream out) {
        this(out, true);
    }
    
    public Base32OutputStream(final OutputStream out, final boolean doEncode) {
        super(out, new Base32(false), doEncode);
    }
    
    public Base32OutputStream(final OutputStream ouput, final boolean doEncode, final int lineLength, final byte[] lineSeparator) {
        super(ouput, new Base32(lineLength, lineSeparator), doEncode);
    }
    
    public Base32OutputStream(final OutputStream ouput, final boolean doEncode, final int lineLength, final byte[] lineSeparator, final CodecPolicy decodingPolicy) {
        super(ouput, new Base32(lineLength, lineSeparator, false, (byte)61, decodingPolicy), doEncode);
    }
}
