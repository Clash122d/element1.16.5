// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.edec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.DigestFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement.X25519Agreement;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement.XDHUnifiedAgreement;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement.X448Agreement;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.XDHUPublicParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.UserKeyingMaterialSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.XDHUPrivateParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.security.InvalidKeyException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X448PrivateKeyParameters;
import java.security.SecureRandom;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DerivationFunction;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.DHUParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.RawAgreement;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;

public class KeyAgreementSpi extends BaseAgreementSpi
{
    private RawAgreement agreement;
    private DHUParameterSpec dhuSpec;
    private byte[] result;
    
    KeyAgreementSpi(final String s) {
        super(s, null);
    }
    
    KeyAgreementSpi(final String s, final DerivationFunction derivationFunction) {
        super(s, derivationFunction);
    }
    
    @Override
    protected byte[] calcSecret() {
        return this.result;
    }
    
    @Override
    protected void engineInit(final Key key, final SecureRandom secureRandom) throws InvalidKeyException {
        if (key instanceof BCXDHPrivateKey) {
            final AsymmetricKeyParameter engineGetKeyParameters = ((BCXDHPrivateKey)key).engineGetKeyParameters();
            if (engineGetKeyParameters instanceof X448PrivateKeyParameters) {
                this.agreement = this.getAgreement("X448");
            }
            else {
                this.agreement = this.getAgreement("X25519");
            }
            this.agreement.init(engineGetKeyParameters);
            if (this.kdf != null) {
                this.ukmParameters = new byte[0];
            }
            else {
                this.ukmParameters = null;
            }
            return;
        }
        throw new InvalidKeyException("cannot identify XDH private key");
    }
    
    @Override
    protected void engineInit(final Key key, final AlgorithmParameterSpec algorithmParameterSpec, final SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (key instanceof BCXDHPrivateKey) {
            final AsymmetricKeyParameter engineGetKeyParameters = ((BCXDHPrivateKey)key).engineGetKeyParameters();
            if (engineGetKeyParameters instanceof X448PrivateKeyParameters) {
                this.agreement = this.getAgreement("X448");
            }
            else {
                this.agreement = this.getAgreement("X25519");
            }
            this.ukmParameters = null;
            if (algorithmParameterSpec instanceof DHUParameterSpec) {
                if (this.kaAlgorithm.indexOf(85) < 0) {
                    throw new InvalidAlgorithmParameterException("agreement algorithm not DHU based");
                }
                this.dhuSpec = (DHUParameterSpec)algorithmParameterSpec;
                this.ukmParameters = this.dhuSpec.getUserKeyingMaterial();
                this.agreement.init(new XDHUPrivateParameters(engineGetKeyParameters, ((BCXDHPrivateKey)this.dhuSpec.getEphemeralPrivateKey()).engineGetKeyParameters(), ((BCXDHPublicKey)this.dhuSpec.getEphemeralPublicKey()).engineGetKeyParameters()));
            }
            else {
                this.agreement.init(engineGetKeyParameters);
                if (!(algorithmParameterSpec instanceof UserKeyingMaterialSpec)) {
                    throw new InvalidAlgorithmParameterException("unknown ParameterSpec");
                }
                if (this.kdf == null) {
                    throw new InvalidAlgorithmParameterException("no KDF specified for UserKeyingMaterialSpec");
                }
                this.ukmParameters = ((UserKeyingMaterialSpec)algorithmParameterSpec).getUserKeyingMaterial();
            }
            if (this.kdf != null && this.ukmParameters == null) {
                this.ukmParameters = new byte[0];
            }
            return;
        }
        throw new InvalidKeyException("cannot identify XDH private key");
    }
    
    @Override
    protected Key engineDoPhase(final Key key, final boolean b) throws InvalidKeyException, IllegalStateException {
        if (this.agreement == null) {
            throw new IllegalStateException(this.kaAlgorithm + " not initialised.");
        }
        if (!b) {
            throw new IllegalStateException(this.kaAlgorithm + " can only be between two parties.");
        }
        if (!(key instanceof BCXDHPublicKey)) {
            throw new InvalidKeyException("cannot identify XDH private key");
        }
        final AsymmetricKeyParameter engineGetKeyParameters = ((BCXDHPublicKey)key).engineGetKeyParameters();
        this.result = new byte[this.agreement.getAgreementSize()];
        if (this.dhuSpec != null) {
            this.agreement.calculateAgreement(new XDHUPublicParameters(engineGetKeyParameters, ((BCXDHPublicKey)this.dhuSpec.getOtherPartyEphemeralKey()).engineGetKeyParameters()), this.result, 0);
        }
        else {
            this.agreement.calculateAgreement(engineGetKeyParameters, this.result, 0);
        }
        return null;
    }
    
    private RawAgreement getAgreement(final String prefix) throws InvalidKeyException {
        if (!this.kaAlgorithm.equals("XDH") && !this.kaAlgorithm.startsWith(prefix)) {
            throw new InvalidKeyException("inappropriate key for " + this.kaAlgorithm);
        }
        if (this.kaAlgorithm.indexOf(85) > 0) {
            if (prefix.startsWith("X448")) {
                return new XDHUnifiedAgreement(new X448Agreement());
            }
            return new XDHUnifiedAgreement(new X25519Agreement());
        }
        else {
            if (prefix.startsWith("X448")) {
                return new X448Agreement();
            }
            return new X25519Agreement();
        }
    }
    
    public static final class X25519 extends KeyAgreementSpi
    {
        public X25519() {
            super("X25519");
        }
    }
    
    public static class X25519UwithSHA256CKDF extends KeyAgreementSpi
    {
        public X25519UwithSHA256CKDF() {
            super("X25519UwithSHA256CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA256()));
        }
    }
    
    public static class X25519UwithSHA256KDF extends KeyAgreementSpi
    {
        public X25519UwithSHA256KDF() {
            super("X25519UwithSHA256KDF", new KDF2BytesGenerator(DigestFactory.createSHA256()));
        }
    }
    
    public static final class X25519withSHA256CKDF extends KeyAgreementSpi
    {
        public X25519withSHA256CKDF() {
            super("X25519withSHA256CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA256()));
        }
    }
    
    public static final class X25519withSHA256KDF extends KeyAgreementSpi
    {
        public X25519withSHA256KDF() {
            super("X25519withSHA256KDF", new KDF2BytesGenerator(DigestFactory.createSHA256()));
        }
    }
    
    public static class X25519withSHA384CKDF extends KeyAgreementSpi
    {
        public X25519withSHA384CKDF() {
            super("X25519withSHA384CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA384()));
        }
    }
    
    public static class X25519withSHA512CKDF extends KeyAgreementSpi
    {
        public X25519withSHA512CKDF() {
            super("X25519withSHA512CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA512()));
        }
    }
    
    public static final class X448 extends KeyAgreementSpi
    {
        public X448() {
            super("X448");
        }
    }
    
    public static class X448UwithSHA512CKDF extends KeyAgreementSpi
    {
        public X448UwithSHA512CKDF() {
            super("X448UwithSHA512CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA512()));
        }
    }
    
    public static class X448UwithSHA512KDF extends KeyAgreementSpi
    {
        public X448UwithSHA512KDF() {
            super("X448UwithSHA512KDF", new KDF2BytesGenerator(DigestFactory.createSHA512()));
        }
    }
    
    public static final class X448withSHA256CKDF extends KeyAgreementSpi
    {
        public X448withSHA256CKDF() {
            super("X448withSHA256CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA256()));
        }
    }
    
    public static class X448withSHA384CKDF extends KeyAgreementSpi
    {
        public X448withSHA384CKDF() {
            super("X448withSHA384CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA384()));
        }
    }
    
    public static final class X448withSHA512CKDF extends KeyAgreementSpi
    {
        public X448withSHA512CKDF() {
            super("X448withSHA512CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA512()));
        }
    }
    
    public static final class X448withSHA512KDF extends KeyAgreementSpi
    {
        public X448withSHA512KDF() {
            super("X448withSHA512KDF", new KDF2BytesGenerator(DigestFactory.createSHA512()));
        }
    }
    
    public static final class XDH extends KeyAgreementSpi
    {
        public XDH() {
            super("XDH");
        }
    }
}
