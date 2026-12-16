// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECConstants;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class ECNamedDomainParameters extends ECDomainParameters
{
    private ASN1ObjectIdentifier name;
    
    public ECNamedDomainParameters(final ASN1ObjectIdentifier asn1ObjectIdentifier, final ECCurve ecCurve, final ECPoint ecPoint, final BigInteger bigInteger) {
        this(asn1ObjectIdentifier, ecCurve, ecPoint, bigInteger, ECConstants.ONE, null);
    }
    
    public ECNamedDomainParameters(final ASN1ObjectIdentifier asn1ObjectIdentifier, final ECCurve ecCurve, final ECPoint ecPoint, final BigInteger bigInteger, final BigInteger bigInteger2) {
        this(asn1ObjectIdentifier, ecCurve, ecPoint, bigInteger, bigInteger2, null);
    }
    
    public ECNamedDomainParameters(final ASN1ObjectIdentifier name, final ECCurve ecCurve, final ECPoint ecPoint, final BigInteger bigInteger, final BigInteger bigInteger2, final byte[] array) {
        super(ecCurve, ecPoint, bigInteger, bigInteger2, array);
        this.name = name;
    }
    
    public ECNamedDomainParameters(final ASN1ObjectIdentifier name, final ECDomainParameters ecDomainParameters) {
        super(ecDomainParameters.getCurve(), ecDomainParameters.getG(), ecDomainParameters.getN(), ecDomainParameters.getH(), ecDomainParameters.getSeed());
        this.name = name;
    }
    
    public ECNamedDomainParameters(final ASN1ObjectIdentifier name, final X9ECParameters x9ECParameters) {
        super(x9ECParameters);
        this.name = name;
    }
    
    public ASN1ObjectIdentifier getName() {
        return this.name;
    }
}
