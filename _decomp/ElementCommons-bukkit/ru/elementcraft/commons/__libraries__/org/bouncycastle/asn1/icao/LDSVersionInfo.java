// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.icao;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERPrintableString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class LDSVersionInfo extends ASN1Object
{
    private DERPrintableString ldsVersion;
    private DERPrintableString unicodeVersion;
    
    public LDSVersionInfo(final String s, final String s2) {
        this.ldsVersion = new DERPrintableString(s);
        this.unicodeVersion = new DERPrintableString(s2);
    }
    
    private LDSVersionInfo(final ASN1Sequence asn1Sequence) {
        if (asn1Sequence.size() != 2) {
            throw new IllegalArgumentException("sequence wrong size for LDSVersionInfo");
        }
        this.ldsVersion = DERPrintableString.getInstance(asn1Sequence.getObjectAt(0));
        this.unicodeVersion = DERPrintableString.getInstance(asn1Sequence.getObjectAt(1));
    }
    
    public static LDSVersionInfo getInstance(final Object o) {
        if (o instanceof LDSVersionInfo) {
            return (LDSVersionInfo)o;
        }
        if (o != null) {
            return new LDSVersionInfo(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public String getLdsVersion() {
        return this.ldsVersion.getString();
    }
    
    public String getUnicodeVersion() {
        return this.unicodeVersion.getString();
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(2);
        asn1EncodableVector.add(this.ldsVersion);
        asn1EncodableVector.add(this.unicodeVersion);
        return new DERSequence(asn1EncodableVector);
    }
}
