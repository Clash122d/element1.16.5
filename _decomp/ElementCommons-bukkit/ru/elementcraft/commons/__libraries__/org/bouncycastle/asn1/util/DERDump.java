// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;

public class DERDump extends ASN1Dump
{
    public static String dumpAsString(final ASN1Primitive asn1Primitive) {
        final StringBuffer sb = new StringBuffer();
        ASN1Dump._dumpAsString("", false, asn1Primitive, sb);
        return sb.toString();
    }
    
    public static String dumpAsString(final ASN1Encodable asn1Encodable) {
        final StringBuffer sb = new StringBuffer();
        ASN1Dump._dumpAsString("", false, asn1Encodable.toASN1Primitive(), sb);
        return sb.toString();
    }
}
