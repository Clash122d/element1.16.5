// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.FixedPointCombMultiplier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECFieldElement;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECAlgorithms;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECMultiplier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.BigIntegers;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoServicesRegistrar;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.encoders.Hex;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithID;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SM3Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECConstants;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Signer;

public class SM2Signer implements Signer, ECConstants
{
    private final DSAKCalculator kCalculator;
    private final Digest digest;
    private final DSAEncoding encoding;
    private ECDomainParameters ecParams;
    private ECPoint pubPoint;
    private ECKeyParameters ecKey;
    private byte[] z;
    
    public SM2Signer() {
        this(StandardDSAEncoding.INSTANCE, new SM3Digest());
    }
    
    public SM2Signer(final Digest digest) {
        this(StandardDSAEncoding.INSTANCE, digest);
    }
    
    public SM2Signer(final DSAEncoding encoding) {
        this.kCalculator = new RandomDSAKCalculator();
        this.encoding = encoding;
        this.digest = new SM3Digest();
    }
    
    public SM2Signer(final DSAEncoding encoding, final Digest digest) {
        this.kCalculator = new RandomDSAKCalculator();
        this.encoding = encoding;
        this.digest = digest;
    }
    
    public void init(final boolean b, final CipherParameters cipherParameters) {
        CipherParameters parameters;
        byte[] array;
        if (cipherParameters instanceof ParametersWithID) {
            parameters = ((ParametersWithID)cipherParameters).getParameters();
            array = ((ParametersWithID)cipherParameters).getID();
            if (array.length >= 8192) {
                throw new IllegalArgumentException("SM2 user ID must be less than 2^16 bits long");
            }
        }
        else {
            parameters = cipherParameters;
            array = Hex.decodeStrict("31323334353637383132333435363738");
        }
        if (b) {
            if (parameters instanceof ParametersWithRandom) {
                final ParametersWithRandom parametersWithRandom = (ParametersWithRandom)parameters;
                this.ecKey = (ECKeyParameters)parametersWithRandom.getParameters();
                this.ecParams = this.ecKey.getParameters();
                this.kCalculator.init(this.ecParams.getN(), parametersWithRandom.getRandom());
            }
            else {
                this.ecKey = (ECKeyParameters)parameters;
                this.ecParams = this.ecKey.getParameters();
                this.kCalculator.init(this.ecParams.getN(), CryptoServicesRegistrar.getSecureRandom());
            }
            this.pubPoint = this.createBasePointMultiplier().multiply(this.ecParams.getG(), ((ECPrivateKeyParameters)this.ecKey).getD()).normalize();
        }
        else {
            this.ecKey = (ECKeyParameters)parameters;
            this.ecParams = this.ecKey.getParameters();
            this.pubPoint = ((ECPublicKeyParameters)this.ecKey).getQ();
        }
        this.z = this.getZ(array);
        this.digest.update(this.z, 0, this.z.length);
    }
    
    public void update(final byte b) {
        this.digest.update(b);
    }
    
    public void update(final byte[] array, final int n, final int n2) {
        this.digest.update(array, n, n2);
    }
    
    public boolean verifySignature(final byte[] array) {
        try {
            final BigInteger[] decode = this.encoding.decode(this.ecParams.getN(), array);
            return this.verifySignature(decode[0], decode[1]);
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public void reset() {
        this.digest.reset();
        if (this.z != null) {
            this.digest.update(this.z, 0, this.z.length);
        }
    }
    
    public byte[] generateSignature() throws CryptoException {
        final byte[] digestDoFinal = this.digestDoFinal();
        final BigInteger n = this.ecParams.getN();
        final BigInteger calculateE = this.calculateE(n, digestDoFinal);
        final BigInteger d = ((ECPrivateKeyParameters)this.ecKey).getD();
        final ECMultiplier basePointMultiplier = this.createBasePointMultiplier();
        BigInteger mod;
        BigInteger mod2;
        while (true) {
            final BigInteger nextK = this.kCalculator.nextK();
            mod = calculateE.add(basePointMultiplier.multiply(this.ecParams.getG(), nextK).normalize().getAffineXCoord().toBigInteger()).mod(n);
            if (!mod.equals(SM2Signer.ZERO) && !mod.add(nextK).equals(n)) {
                mod2 = BigIntegers.modOddInverse(n, d.add(SM2Signer.ONE)).multiply(nextK.subtract(mod.multiply(d)).mod(n)).mod(n);
                if (!mod2.equals(SM2Signer.ZERO)) {
                    break;
                }
                continue;
            }
        }
        try {
            return this.encoding.encode(this.ecParams.getN(), mod, mod2);
        }
        catch (final Exception ex) {
            throw new CryptoException("unable to encode signature: " + ex.getMessage(), ex);
        }
    }
    
    private boolean verifySignature(final BigInteger x, final BigInteger val) {
        final BigInteger n = this.ecParams.getN();
        if (x.compareTo(SM2Signer.ONE) < 0 || x.compareTo(n) >= 0) {
            return false;
        }
        if (val.compareTo(SM2Signer.ONE) < 0 || val.compareTo(n) >= 0) {
            return false;
        }
        final BigInteger calculateE = this.calculateE(n, this.digestDoFinal());
        final BigInteger mod = x.add(val).mod(n);
        if (mod.equals(SM2Signer.ZERO)) {
            return false;
        }
        final ECPoint normalize = ECAlgorithms.sumOfTwoMultiplies(this.ecParams.getG(), val, ((ECPublicKeyParameters)this.ecKey).getQ(), mod).normalize();
        return !normalize.isInfinity() && calculateE.add(normalize.getAffineXCoord().toBigInteger()).mod(n).equals(x);
    }
    
    private byte[] digestDoFinal() {
        final byte[] array = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(array, 0);
        this.reset();
        return array;
    }
    
    private byte[] getZ(final byte[] array) {
        this.digest.reset();
        this.addUserID(this.digest, array);
        this.addFieldElement(this.digest, this.ecParams.getCurve().getA());
        this.addFieldElement(this.digest, this.ecParams.getCurve().getB());
        this.addFieldElement(this.digest, this.ecParams.getG().getAffineXCoord());
        this.addFieldElement(this.digest, this.ecParams.getG().getAffineYCoord());
        this.addFieldElement(this.digest, this.pubPoint.getAffineXCoord());
        this.addFieldElement(this.digest, this.pubPoint.getAffineYCoord());
        final byte[] array2 = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(array2, 0);
        return array2;
    }
    
    private void addUserID(final Digest digest, final byte[] array) {
        final int n = array.length * 8;
        digest.update((byte)(n >> 8 & 0xFF));
        digest.update((byte)(n & 0xFF));
        digest.update(array, 0, array.length);
    }
    
    private void addFieldElement(final Digest digest, final ECFieldElement ecFieldElement) {
        final byte[] encoded = ecFieldElement.getEncoded();
        digest.update(encoded, 0, encoded.length);
    }
    
    protected ECMultiplier createBasePointMultiplier() {
        return new FixedPointCombMultiplier();
    }
    
    protected BigInteger calculateE(final BigInteger bigInteger, final byte[] magnitude) {
        return new BigInteger(1, magnitude);
    }
}
