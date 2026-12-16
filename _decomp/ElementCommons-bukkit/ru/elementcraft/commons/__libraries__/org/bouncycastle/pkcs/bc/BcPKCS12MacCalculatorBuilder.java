// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.MacCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERNull;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA1Digest;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ExtendedDigest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.PKCS12MacCalculatorBuilder;

public class BcPKCS12MacCalculatorBuilder implements PKCS12MacCalculatorBuilder
{
    private ExtendedDigest digest;
    private AlgorithmIdentifier algorithmIdentifier;
    private SecureRandom random;
    private int saltLength;
    private int iterationCount;
    
    public BcPKCS12MacCalculatorBuilder() {
        this(new SHA1Digest(), new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE));
    }
    
    public BcPKCS12MacCalculatorBuilder(final ExtendedDigest digest, final AlgorithmIdentifier algorithmIdentifier) {
        this.iterationCount = 1024;
        this.digest = digest;
        this.algorithmIdentifier = algorithmIdentifier;
        this.saltLength = digest.getDigestSize();
    }
    
    public BcPKCS12MacCalculatorBuilder setIterationCount(final int iterationCount) {
        this.iterationCount = iterationCount;
        return this;
    }
    
    public AlgorithmIdentifier getDigestAlgorithmIdentifier() {
        return this.algorithmIdentifier;
    }
    
    public MacCalculator build(final char[] array) {
        if (this.random == null) {
            this.random = new SecureRandom();
        }
        final byte[] bytes = new byte[this.saltLength];
        this.random.nextBytes(bytes);
        return PKCS12PBEUtils.createMacCalculator(this.algorithmIdentifier.getAlgorithm(), this.digest, new PKCS12PBEParams(bytes, this.iterationCount), array);
    }
}
