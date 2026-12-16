// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary;

import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.CodecPolicy;
import java.io.InputStream;

public class Base16InputStream extends BaseNCodecInputStream
{
    public Base16InputStream(final InputStream in) {
        this(in, false);
    }
    
    public Base16InputStream(final InputStream in, final boolean doEncode) {
        this(in, doEncode, false);
    }
    
    public Base16InputStream(final InputStream in, final boolean doEncode, final boolean lowerCase) {
        this(in, doEncode, lowerCase, CodecPolicy.LENIENT);
    }
    
    public Base16InputStream(final InputStream in, final boolean doEncode, final boolean lowerCase, final CodecPolicy decodingPolicy) {
        super(in, new Base16(lowerCase, decodingPolicy), doEncode);
    }
}
