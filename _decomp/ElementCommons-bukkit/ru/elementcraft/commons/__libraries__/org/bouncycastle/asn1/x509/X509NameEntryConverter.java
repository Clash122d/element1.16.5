// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERPrintableString;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.encoders.Hex;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;

public abstract class X509NameEntryConverter
{
    protected ASN1Primitive convertHexEncoded(final String s, final int n) throws IOException {
        return ASN1Primitive.fromByteArray(Hex.decodeStrict(s, n, s.length() - n));
    }
    
    protected boolean canBePrintable(final String s) {
        return DERPrintableString.isPrintableString(s);
    }
    
    public abstract ASN1Primitive getConvertedValue(final ASN1ObjectIdentifier p0, final String p1);
}
