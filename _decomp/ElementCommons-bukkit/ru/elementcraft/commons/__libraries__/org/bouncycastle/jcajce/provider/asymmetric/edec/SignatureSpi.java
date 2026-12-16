// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.security.AlgorithmParameters;
import java.security.InvalidParameterException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoException;
import java.security.SignatureException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers.Ed25519Signer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers.Ed448Signer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.security.InvalidKeyException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Signer;

public class SignatureSpi extends java.security.SignatureSpi
{
    private static final byte[] EMPTY_CONTEXT;
    private final String algorithm;
    private Signer signer;
    
    SignatureSpi(final String algorithm) {
        this.algorithm = algorithm;
    }
    
    @Override
    protected void engineInitVerify(final PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCEdDSAPublicKey) {
            final AsymmetricKeyParameter engineGetKeyParameters = ((BCEdDSAPublicKey)publicKey).engineGetKeyParameters();
            if (engineGetKeyParameters instanceof Ed448PublicKeyParameters) {
                this.signer = this.getSigner("Ed448");
            }
            else {
                this.signer = this.getSigner("Ed25519");
            }
            this.signer.init(false, engineGetKeyParameters);
            return;
        }
        throw new InvalidKeyException("cannot identify EdDSA public key");
    }
    
    @Override
    protected void engineInitSign(final PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof BCEdDSAPrivateKey) {
            final AsymmetricKeyParameter engineGetKeyParameters = ((BCEdDSAPrivateKey)privateKey).engineGetKeyParameters();
            if (engineGetKeyParameters instanceof Ed448PrivateKeyParameters) {
                this.signer = this.getSigner("Ed448");
            }
            else {
                this.signer = this.getSigner("Ed25519");
            }
            this.signer.init(true, engineGetKeyParameters);
            return;
        }
        throw new InvalidKeyException("cannot identify EdDSA private key");
    }
    
    private Signer getSigner(final String s) throws InvalidKeyException {
        if (this.algorithm != null && !s.equals(this.algorithm)) {
            throw new InvalidKeyException("inappropriate key for " + this.algorithm);
        }
        if (s.equals("Ed448")) {
            return new Ed448Signer(SignatureSpi.EMPTY_CONTEXT);
        }
        return new Ed25519Signer();
    }
    
    @Override
    protected void engineUpdate(final byte b) throws SignatureException {
        this.signer.update(b);
    }
    
    @Override
    protected void engineUpdate(final byte[] array, final int n, final int n2) throws SignatureException {
        this.signer.update(array, n, n2);
    }
    
    @Override
    protected byte[] engineSign() throws SignatureException {
        try {
            return this.signer.generateSignature();
        }
        catch (final CryptoException ex) {
            throw new SignatureException(ex.getMessage());
        }
    }
    
    @Override
    protected boolean engineVerify(final byte[] array) throws SignatureException {
        return this.signer.verifySignature(array);
    }
    
    @Override
    protected void engineSetParameter(final String s, final Object o) throws InvalidParameterException {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }
    
    @Override
    protected Object engineGetParameter(final String s) throws InvalidParameterException {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }
    
    @Override
    protected AlgorithmParameters engineGetParameters() {
        return null;
    }
    
    static {
        EMPTY_CONTEXT = new byte[0];
    }
    
    public static final class Ed25519 extends SignatureSpi
    {
        public Ed25519() {
            super("Ed25519");
        }
    }
    
    public static final class Ed448 extends SignatureSpi
    {
        public Ed448() {
            super("Ed448");
        }
    }
    
    public static final class EdDSA extends SignatureSpi
    {
        public EdDSA() {
            super(null);
        }
    }
}
