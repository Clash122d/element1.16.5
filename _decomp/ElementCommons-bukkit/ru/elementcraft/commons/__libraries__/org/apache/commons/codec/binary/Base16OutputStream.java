// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary;

import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.CodecPolicy;
import java.io.OutputStream;

public class Base16OutputStream extends BaseNCodecOutputStream
{
    public Base16OutputStream(final OutputStream out) {
        this(out, true);
    }
    
    public Base16OutputStream(final OutputStream out, final boolean doEncode) {
        this(out, doEncode, false);
    }
    
    public Base16OutputStream(final OutputStream out, final boolean doEncode, final boolean lowerCase) {
        this(out, doEncode, lowerCase, CodecPolicy.LENIENT);
    }
    
    public Base16OutputStream(final OutputStream out, final boolean doEncode, final boolean lowerCase, final CodecPolicy decodingPolicy) {
        super(out, new Base16(lowerCase, decodingPolicy), doEncode);
    }
}
