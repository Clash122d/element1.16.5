// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ua;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class DSTU4145Params extends ASN1Object
{
    private static final byte[] DEFAULT_DKE;
    private ASN1ObjectIdentifier namedCurve;
    private DSTU4145ECBinary ecbinary;
    private byte[] dke;
    
    public DSTU4145Params(final ASN1ObjectIdentifier namedCurve) {
        this.dke = DSTU4145Params.DEFAULT_DKE;
        this.namedCurve = namedCurve;
    }
    
    public DSTU4145Params(final ASN1ObjectIdentifier namedCurve, final byte[] array) {
        this.dke = DSTU4145Params.DEFAULT_DKE;
        this.namedCurve = namedCurve;
        this.dke = Arrays.clone(array);
    }
    
    public DSTU4145Params(final DSTU4145ECBinary ecbinary) {
        this.dke = DSTU4145Params.DEFAULT_DKE;
        this.ecbinary = ecbinary;
    }
    
    public boolean isNamedCurve() {
        return this.namedCurve != null;
    }
    
    public DSTU4145ECBinary getECBinary() {
        return this.ecbinary;
    }
    
    public byte[] getDKE() {
        return Arrays.clone(this.dke);
    }
    
    public static byte[] getDefaultDKE() {
        return Arrays.clone(DSTU4145Params.DEFAULT_DKE);
    }
    
    public ASN1ObjectIdentifier getNamedCurve() {
        return this.namedCurve;
    }
    
    public static DSTU4145Params getInstance(final Object o) {
        if (o instanceof DSTU4145Params) {
            return (DSTU4145Params)o;
        }
        if (o != null) {
            final ASN1Sequence instance = ASN1Sequence.getInstance(o);
            DSTU4145Params dstu4145Params;
            if (instance.getObjectAt(0) instanceof ASN1ObjectIdentifier) {
                dstu4145Params = new DSTU4145Params(ASN1ObjectIdentifier.getInstance(instance.getObjectAt(0)));
            }
            else {
                dstu4145Params = new DSTU4145Params(DSTU4145ECBinary.getInstance(instance.getObjectAt(0)));
            }
            if (instance.size() == 2) {
                dstu4145Params.dke = ASN1OctetString.getInstance(instance.getObjectAt(1)).getOctets();
                if (dstu4145Params.dke.length != DSTU4145Params.DEFAULT_DKE.length) {
                    throw new IllegalArgumentException("object parse error");
                }
            }
            return dstu4145Params;
        }
        throw new IllegalArgumentException("object parse error");
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector(2);
        if (this.namedCurve != null) {
            asn1EncodableVector.add(this.namedCurve);
        }
        else {
            asn1EncodableVector.add(this.ecbinary);
        }
        if (!Arrays.areEqual(this.dke, DSTU4145Params.DEFAULT_DKE)) {
            asn1EncodableVector.add(new DEROctetString(this.dke));
        }
        return new DERSequence(asn1EncodableVector);
    }
    
    static {
        DEFAULT_DKE = new byte[] { -87, -42, -21, 69, -15, 60, 112, -126, -128, -60, -106, 123, 35, 31, 94, -83, -10, 88, -21, -92, -64, 55, 41, 29, 56, -39, 107, -16, 37, -54, 78, 23, -8, -23, 114, 13, -58, 21, -76, 58, 40, -105, 95, 11, -63, -34, -93, 100, 56, -75, 100, -22, 44, 23, -97, -48, 18, 62, 109, -72, -6, -59, 121, 4 };
    }
}
