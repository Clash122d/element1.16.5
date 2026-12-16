// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import java.math.BigInteger;

public class StandardDSAEncoding implements DSAEncoding
{
    public static final StandardDSAEncoding INSTANCE;
    
    public byte[] encode(final BigInteger bigInteger, final BigInteger bigInteger2, final BigInteger bigInteger3) throws IOException {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        this.encodeValue(bigInteger, asn1EncodableVector, bigInteger2);
        this.encodeValue(bigInteger, asn1EncodableVector, bigInteger3);
        return new DERSequence(asn1EncodableVector).getEncoded("DER");
    }
    
    public BigInteger[] decode(final BigInteger bigInteger, final byte[] array) throws IOException {
        final ASN1Sequence asn1Sequence = (ASN1Sequence)ASN1Primitive.fromByteArray(array);
        if (asn1Sequence.size() == 2) {
            final BigInteger decodeValue = this.decodeValue(bigInteger, asn1Sequence, 0);
            final BigInteger decodeValue2 = this.decodeValue(bigInteger, asn1Sequence, 1);
            if (Arrays.areEqual(this.encode(bigInteger, decodeValue, decodeValue2), array)) {
                return new BigInteger[] { decodeValue, decodeValue2 };
            }
        }
        throw new IllegalArgumentException("Malformed signature");
    }
    
    protected BigInteger checkValue(final BigInteger val, final BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || (null != val && bigInteger.compareTo(val) >= 0)) {
            throw new IllegalArgumentException("Value out of range");
        }
        return bigInteger;
    }
    
    protected BigInteger decodeValue(final BigInteger bigInteger, final ASN1Sequence asn1Sequence, final int n) {
        return this.checkValue(bigInteger, ((ASN1Integer)asn1Sequence.getObjectAt(n)).getValue());
    }
    
    protected void encodeValue(final BigInteger bigInteger, final ASN1EncodableVector asn1EncodableVector, final BigInteger bigInteger2) {
        asn1EncodableVector.add(new ASN1Integer(this.checkValue(bigInteger, bigInteger2)));
    }
    
    static {
        INSTANCE = new StandardDSAEncoding();
    }
}
