// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.edec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X25519KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X448KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed25519KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.KeyPair;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.XDHParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.EdDSAParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECNamedCurveGenParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.AlgorithmParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.X448KeyPairGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.Ed448KeyPairGenerator;
import java.security.InvalidParameterException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.X25519KeyPairGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.Ed25519KeyPairGenerator;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;

public class KeyPairGeneratorSpi extends java.security.KeyPairGeneratorSpi
{
    private static final int EdDSA = -1;
    private static final int XDH = -2;
    private static final int Ed448 = 0;
    private static final int Ed25519 = 1;
    private static final int X448 = 2;
    private static final int X25519 = 3;
    private int algorithm;
    private AsymmetricCipherKeyPairGenerator generator;
    private boolean initialised;
    private SecureRandom secureRandom;
    
    KeyPairGeneratorSpi(final int algorithm, final AsymmetricCipherKeyPairGenerator generator) {
        this.algorithm = algorithm;
        this.generator = generator;
    }
    
    @Override
    public void initialize(final int n, final SecureRandom secureRandom) {
        this.secureRandom = secureRandom;
        try {
            Label_0248: {
                switch (n) {
                    case 255:
                    case 256: {
                        switch (this.algorithm) {
                            case -1:
                            case 1: {
                                this.algorithmCheck(1);
                                this.generator = new Ed25519KeyPairGenerator();
                                this.setupGenerator(1);
                                break Label_0248;
                            }
                            case -2:
                            case 3: {
                                this.algorithmCheck(3);
                                this.generator = new X25519KeyPairGenerator();
                                this.setupGenerator(3);
                                break Label_0248;
                            }
                            default: {
                                throw new InvalidParameterException("key size not configurable");
                            }
                        }
                        break;
                    }
                    case 448: {
                        switch (this.algorithm) {
                            case -1:
                            case 0: {
                                this.algorithmCheck(0);
                                this.generator = new Ed448KeyPairGenerator();
                                this.setupGenerator(0);
                                break Label_0248;
                            }
                            case -2:
                            case 2: {
                                this.algorithmCheck(2);
                                this.generator = new X448KeyPairGenerator();
                                this.setupGenerator(2);
                                break Label_0248;
                            }
                            default: {
                                throw new InvalidParameterException("key size not configurable");
                            }
                        }
                        break;
                    }
                    default: {
                        throw new InvalidParameterException("unknown key size");
                    }
                }
            }
        }
        catch (final InvalidAlgorithmParameterException ex) {
            throw new InvalidParameterException(ex.getMessage());
        }
    }
    
    @Override
    public void initialize(final AlgorithmParameterSpec obj, final SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        this.secureRandom = secureRandom;
        if (obj instanceof ECGenParameterSpec) {
            this.initializeGenerator(((ECGenParameterSpec)obj).getName());
        }
        else if (obj instanceof ECNamedCurveGenParameterSpec) {
            this.initializeGenerator(((ECNamedCurveGenParameterSpec)obj).getName());
        }
        else if (obj instanceof EdDSAParameterSpec) {
            this.initializeGenerator(((EdDSAParameterSpec)obj).getCurveName());
        }
        else if (obj instanceof XDHParameterSpec) {
            this.initializeGenerator(((XDHParameterSpec)obj).getCurveName());
        }
        else {
            final String name = ECUtil.getNameFrom(obj);
            if (name == null) {
                throw new InvalidAlgorithmParameterException("invalid parameterSpec: " + obj);
            }
            this.initializeGenerator(name);
        }
    }
    
    private void algorithmCheck(final int n) throws InvalidAlgorithmParameterException {
        if (this.algorithm != n) {
            if (this.algorithm == 1 || this.algorithm == 0) {
                throw new InvalidAlgorithmParameterException("parameterSpec for wrong curve type");
            }
            if (this.algorithm == -1 && n != 1 && n != 0) {
                throw new InvalidAlgorithmParameterException("parameterSpec for wrong curve type");
            }
            if (this.algorithm == 3 || this.algorithm == 2) {
                throw new InvalidAlgorithmParameterException("parameterSpec for wrong curve type");
            }
            if (this.algorithm == -2 && n != 3 && n != 2) {
                throw new InvalidAlgorithmParameterException("parameterSpec for wrong curve type");
            }
        }
    }
    
    private void initializeGenerator(final String s) throws InvalidAlgorithmParameterException {
        if (s.equalsIgnoreCase("Ed448") || s.equals(EdECObjectIdentifiers.id_Ed448.getId())) {
            this.algorithmCheck(0);
            this.generator = new Ed448KeyPairGenerator();
            this.setupGenerator(0);
        }
        else if (s.equalsIgnoreCase("Ed25519") || s.equals(EdECObjectIdentifiers.id_Ed25519.getId())) {
            this.algorithmCheck(1);
            this.generator = new Ed25519KeyPairGenerator();
            this.setupGenerator(1);
        }
        else if (s.equalsIgnoreCase("X448") || s.equals(EdECObjectIdentifiers.id_X448.getId())) {
            this.algorithmCheck(2);
            this.generator = new X448KeyPairGenerator();
            this.setupGenerator(2);
        }
        else if (s.equalsIgnoreCase("X25519") || s.equals(EdECObjectIdentifiers.id_X25519.getId())) {
            this.algorithmCheck(3);
            this.generator = new X25519KeyPairGenerator();
            this.setupGenerator(3);
        }
    }
    
    @Override
    public KeyPair generateKeyPair() {
        if (this.generator == null) {
            throw new IllegalStateException("generator not correctly initialized");
        }
        if (!this.initialised) {
            this.setupGenerator(this.algorithm);
        }
        final AsymmetricCipherKeyPair generateKeyPair = this.generator.generateKeyPair();
        switch (this.algorithm) {
            case -2:
            case 2:
            case 3: {
                return new KeyPair(new BCXDHPublicKey(generateKeyPair.getPublic()), new BCXDHPrivateKey(generateKeyPair.getPrivate()));
            }
            default: {
                return new KeyPair(new BCEdDSAPublicKey(generateKeyPair.getPublic()), new BCEdDSAPrivateKey(generateKeyPair.getPrivate()));
            }
        }
    }
    
    private void setupGenerator(final int n) {
        this.initialised = true;
        switch (n) {
            case 0: {
                this.generator.init(new Ed448KeyGenerationParameters(this.secureRandom));
                break;
            }
            case -1:
            case 1: {
                this.generator.init(new Ed25519KeyGenerationParameters(this.secureRandom));
                break;
            }
            case 2: {
                this.generator.init(new X448KeyGenerationParameters(this.secureRandom));
                break;
            }
            case -2:
            case 3: {
                this.generator.init(new X25519KeyGenerationParameters(this.secureRandom));
                break;
            }
        }
    }
    
    public static final class Ed25519 extends KeyPairGeneratorSpi
    {
        public Ed25519() {
            super(1, new Ed25519KeyPairGenerator());
        }
    }
    
    public static final class Ed448 extends KeyPairGeneratorSpi
    {
        public Ed448() {
            super(0, new Ed448KeyPairGenerator());
        }
    }
    
    public static final class EdDSA extends KeyPairGeneratorSpi
    {
        public EdDSA() {
            super(-1, null);
        }
    }
    
    public static final class X25519 extends KeyPairGeneratorSpi
    {
        public X25519() {
            super(3, new X25519KeyPairGenerator());
        }
    }
    
    public static final class X448 extends KeyPairGeneratorSpi
    {
        public X448() {
            super(2, new X448KeyPairGenerator());
        }
    }
    
    public static final class XDH extends KeyPairGeneratorSpi
    {
        public XDH() {
            super(-2, null);
        }
    }
}
