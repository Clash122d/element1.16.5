// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class PsidSspRange extends ASN1Object
{
    private ASN1Integer psid;
    private SspRange sspRange;
    
    public static PsidSspRange getInstance(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof PsidSspRange) {
            return (PsidSspRange)o;
        }
        final ASN1Sequence instance = ASN1Sequence.getInstance(o);
        final PsidSspRange psidSspRange = new PsidSspRange();
        if (instance.size() < 1 || instance.size() > 2) {
            throw new IllegalStateException("expected sequences with one or optionally two items");
        }
        if (instance.size() == 1) {
            psidSspRange.psid = (ASN1Integer)instance.getObjectAt(0);
        }
        if (instance.size() == 2) {
            psidSspRange.sspRange = SspRange.getInstance(instance.getObjectAt(1));
        }
        return psidSspRange;
    }
    
    public ASN1Integer getPsid() {
        return this.psid;
    }
    
    public void setPsid(final ASN1Integer psid) {
        this.psid = psid;
    }
    
    public SspRange getSspRange() {
        return this.sspRange;
    }
    
    public void setSspRange(final SspRange sspRange) {
        this.sspRange = sspRange;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        asn1EncodableVector.add(this.psid);
        if (this.sspRange != null) {
            asn1EncodableVector.add(this.sspRange);
        }
        return new DERSequence(asn1EncodableVector);
    }
}
