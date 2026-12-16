// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1BitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERBitString;

public class NetscapeCertType extends DERBitString
{
    public static final int sslClient = 128;
    public static final int sslServer = 64;
    public static final int smime = 32;
    public static final int objectSigning = 16;
    public static final int reserved = 8;
    public static final int sslCA = 4;
    public static final int smimeCA = 2;
    public static final int objectSigningCA = 1;
    
    public NetscapeCertType(final int n) {
        super(ASN1BitString.getBytes(n), ASN1BitString.getPadBits(n));
    }
    
    public NetscapeCertType(final DERBitString derBitString) {
        super(derBitString.getBytes(), derBitString.getPadBits());
    }
    
    @Override
    public String toString() {
        return "NetscapeCertType: 0x" + Integer.toHexString(this.data[0] & 0xFF);
    }
}
