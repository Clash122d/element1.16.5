// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.ec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers.ECNRSigner;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers.DSAKCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.NullDigest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.RIPEMD160Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers.StandardDSAEncoding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers.PlainDSAEncoding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers.ECDSASigner;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.DigestFactory;
import java.security.AlgorithmParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import java.security.PrivateKey;
import java.security.InvalidKeyException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers.DSAEncoding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DSAExt;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.DSABase;

public class SignatureSpi extends DSABase
{
    SignatureSpi(final Digest digest, final DSAExt dsaExt, final DSAEncoding dsaEncoding) {
        super(digest, dsaExt, dsaEncoding);
    }
    
    @Override
    protected void engineInitVerify(final PublicKey publicKey) throws InvalidKeyException {
        final AsymmetricKeyParameter generatePublicKeyParameter = ECUtils.generatePublicKeyParameter(publicKey);
        this.digest.reset();
        this.signer.init(false, generatePublicKeyParameter);
    }
    
    @Override
    protected void engineInitSign(final PrivateKey privateKey) throws InvalidKeyException {
        final AsymmetricKeyParameter generatePrivateKeyParameter = ECUtil.generatePrivateKeyParameter(privateKey);
        this.digest.reset();
        if (this.appRandom != null) {
            this.signer.init(true, new ParametersWithRandom(generatePrivateKeyParameter, this.appRandom));
        }
        else {
            this.signer.init(true, generatePrivateKeyParameter);
        }
    }
    
    @Override
    protected AlgorithmParameters engineGetParameters() {
        return null;
    }
    
    public static class ecCVCDSA extends SignatureSpi
    {
        public ecCVCDSA() {
            super(DigestFactory.createSHA1(), new ECDSASigner(), PlainDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecCVCDSA224 extends SignatureSpi
    {
        public ecCVCDSA224() {
            super(DigestFactory.createSHA224(), new ECDSASigner(), PlainDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecCVCDSA256 extends SignatureSpi
    {
        public ecCVCDSA256() {
            super(DigestFactory.createSHA256(), new ECDSASigner(), PlainDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecCVCDSA384 extends SignatureSpi
    {
        public ecCVCDSA384() {
            super(DigestFactory.createSHA384(), new ECDSASigner(), PlainDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecCVCDSA512 extends SignatureSpi
    {
        public ecCVCDSA512() {
            super(DigestFactory.createSHA512(), new ECDSASigner(), PlainDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSA extends SignatureSpi
    {
        public ecDSA() {
            super(DigestFactory.createSHA1(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSA224 extends SignatureSpi
    {
        public ecDSA224() {
            super(DigestFactory.createSHA224(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSA256 extends SignatureSpi
    {
        public ecDSA256() {
            super(DigestFactory.createSHA256(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSA384 extends SignatureSpi
    {
        public ecDSA384() {
            super(DigestFactory.createSHA384(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSA512 extends SignatureSpi
    {
        public ecDSA512() {
            super(DigestFactory.createSHA512(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSARipeMD160 extends SignatureSpi
    {
        public ecDSARipeMD160() {
            super(new RIPEMD160Digest(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSASha3_224 extends SignatureSpi
    {
        public ecDSASha3_224() {
            super(DigestFactory.createSHA3_224(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSASha3_256 extends SignatureSpi
    {
        public ecDSASha3_256() {
            super(DigestFactory.createSHA3_256(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSASha3_384 extends SignatureSpi
    {
        public ecDSASha3_384() {
            super(DigestFactory.createSHA3_384(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSASha3_512 extends SignatureSpi
    {
        public ecDSASha3_512() {
            super(DigestFactory.createSHA3_512(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDSAnone extends SignatureSpi
    {
        public ecDSAnone() {
            super(new NullDigest(), new ECDSASigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDetDSA extends SignatureSpi
    {
        public ecDetDSA() {
            super(DigestFactory.createSHA1(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA1())), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDetDSA224 extends SignatureSpi
    {
        public ecDetDSA224() {
            super(DigestFactory.createSHA224(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA224())), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDetDSA256 extends SignatureSpi
    {
        public ecDetDSA256() {
            super(DigestFactory.createSHA256(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA256())), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDetDSA384 extends SignatureSpi
    {
        public ecDetDSA384() {
            super(DigestFactory.createSHA384(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA384())), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDetDSA512 extends SignatureSpi
    {
        public ecDetDSA512() {
            super(DigestFactory.createSHA512(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA512())), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDetDSASha3_224 extends SignatureSpi
    {
        public ecDetDSASha3_224() {
            super(DigestFactory.createSHA3_224(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA3_224())), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDetDSASha3_256 extends SignatureSpi
    {
        public ecDetDSASha3_256() {
            super(DigestFactory.createSHA3_256(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA3_256())), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDetDSASha3_384 extends SignatureSpi
    {
        public ecDetDSASha3_384() {
            super(DigestFactory.createSHA3_384(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA3_384())), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecDetDSASha3_512 extends SignatureSpi
    {
        public ecDetDSASha3_512() {
            super(DigestFactory.createSHA3_512(), new ECDSASigner(new HMacDSAKCalculator(DigestFactory.createSHA3_512())), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecNR extends SignatureSpi
    {
        public ecNR() {
            super(DigestFactory.createSHA1(), new ECNRSigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecNR224 extends SignatureSpi
    {
        public ecNR224() {
            super(DigestFactory.createSHA224(), new ECNRSigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecNR256 extends SignatureSpi
    {
        public ecNR256() {
            super(DigestFactory.createSHA256(), new ECNRSigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecNR384 extends SignatureSpi
    {
        public ecNR384() {
            super(DigestFactory.createSHA384(), new ECNRSigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecNR512 extends SignatureSpi
    {
        public ecNR512() {
            super(DigestFactory.createSHA512(), new ECNRSigner(), StandardDSAEncoding.INSTANCE);
        }
    }
    
    public static class ecPlainDSARP160 extends SignatureSpi
    {
        public ecPlainDSARP160() {
            super(new RIPEMD160Digest(), new ECDSASigner(), PlainDSAEncoding.INSTANCE);
        }
    }
}
