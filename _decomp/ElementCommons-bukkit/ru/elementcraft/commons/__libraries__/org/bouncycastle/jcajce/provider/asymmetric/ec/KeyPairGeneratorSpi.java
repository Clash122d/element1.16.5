// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.ec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.ECNamedCurveTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECParameters;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECNamedCurveSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECDomainParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECPublicKeyParameters;
import java.security.KeyPair;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECNamedCurveGenParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.InvalidParameterException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Integers;
import java.security.spec.ECGenParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider.BouncyCastleProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CryptoServicesRegistrar;
import java.util.Hashtable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import java.security.KeyPairGenerator;

public abstract class KeyPairGeneratorSpi extends KeyPairGenerator
{
    public KeyPairGeneratorSpi(final String algorithm) {
        super(algorithm);
    }
    
    public static class EC extends KeyPairGeneratorSpi
    {
        ECKeyGenerationParameters param;
        ECKeyPairGenerator engine;
        Object ecParams;
        int strength;
        SecureRandom random;
        boolean initialised;
        String algorithm;
        ProviderConfiguration configuration;
        private static Hashtable ecParameters;
        
        public EC() {
            super("EC");
            this.engine = new ECKeyPairGenerator();
            this.ecParams = null;
            this.strength = 239;
            this.random = CryptoServicesRegistrar.getSecureRandom();
            this.initialised = false;
            this.algorithm = "EC";
            this.configuration = BouncyCastleProvider.CONFIGURATION;
        }
        
        public EC(final String algorithm, final ProviderConfiguration configuration) {
            super(algorithm);
            this.engine = new ECKeyPairGenerator();
            this.ecParams = null;
            this.strength = 239;
            this.random = CryptoServicesRegistrar.getSecureRandom();
            this.initialised = false;
            this.algorithm = algorithm;
            this.configuration = configuration;
        }
        
        @Override
        public void initialize(final int strength, final SecureRandom random) {
            this.strength = strength;
            this.random = random;
            final ECGenParameterSpec ecGenParameterSpec = EC.ecParameters.get(Integers.valueOf(strength));
            if (ecGenParameterSpec == null) {
                throw new InvalidParameterException("unknown key size.");
            }
            try {
                this.initialize(ecGenParameterSpec, random);
            }
            catch (final InvalidAlgorithmParameterException ex) {
                throw new InvalidParameterException("key size not configurable.");
            }
        }
        
        @Override
        public void initialize(final AlgorithmParameterSpec obj, final SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            if (obj == null) {
                final ECParameterSpec ecImplicitlyCa = this.configuration.getEcImplicitlyCa();
                if (ecImplicitlyCa == null) {
                    throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
                }
                this.ecParams = null;
                this.param = this.createKeyGenParamsBC(ecImplicitlyCa, secureRandom);
            }
            else if (obj instanceof ECParameterSpec) {
                this.ecParams = obj;
                this.param = this.createKeyGenParamsBC((ECParameterSpec)obj, secureRandom);
            }
            else if (obj instanceof java.security.spec.ECParameterSpec) {
                this.ecParams = obj;
                this.param = this.createKeyGenParamsJCE((java.security.spec.ECParameterSpec)obj, secureRandom);
            }
            else if (obj instanceof ECGenParameterSpec) {
                this.initializeNamedCurve(((ECGenParameterSpec)obj).getName(), secureRandom);
            }
            else if (obj instanceof ECNamedCurveGenParameterSpec) {
                this.initializeNamedCurve(((ECNamedCurveGenParameterSpec)obj).getName(), secureRandom);
            }
            else {
                final String name = ECUtil.getNameFrom(obj);
                if (name == null) {
                    throw new InvalidAlgorithmParameterException("invalid parameterSpec: " + obj);
                }
                this.initializeNamedCurve(name, secureRandom);
            }
            this.engine.init(this.param);
            this.initialised = true;
        }
        
        @Override
        public KeyPair generateKeyPair() {
            if (!this.initialised) {
                this.initialize(this.strength, new SecureRandom());
            }
            final AsymmetricCipherKeyPair generateKeyPair = this.engine.generateKeyPair();
            final ECPublicKeyParameters ecPublicKeyParameters = (ECPublicKeyParameters)generateKeyPair.getPublic();
            final ECPrivateKeyParameters ecPrivateKeyParameters = (ECPrivateKeyParameters)generateKeyPair.getPrivate();
            if (this.ecParams instanceof ECParameterSpec) {
                final ECParameterSpec ecParameterSpec = (ECParameterSpec)this.ecParams;
                final BCECPublicKey publicKey = new BCECPublicKey(this.algorithm, ecPublicKeyParameters, ecParameterSpec, this.configuration);
                return new KeyPair(publicKey, new BCECPrivateKey(this.algorithm, ecPrivateKeyParameters, publicKey, ecParameterSpec, this.configuration));
            }
            if (this.ecParams == null) {
                return new KeyPair(new BCECPublicKey(this.algorithm, ecPublicKeyParameters, this.configuration), new BCECPrivateKey(this.algorithm, ecPrivateKeyParameters, this.configuration));
            }
            final java.security.spec.ECParameterSpec ecParameterSpec2 = (java.security.spec.ECParameterSpec)this.ecParams;
            final BCECPublicKey publicKey2 = new BCECPublicKey(this.algorithm, ecPublicKeyParameters, ecParameterSpec2, this.configuration);
            return new KeyPair(publicKey2, new BCECPrivateKey(this.algorithm, ecPrivateKeyParameters, publicKey2, ecParameterSpec2, this.configuration));
        }
        
        protected ECKeyGenerationParameters createKeyGenParamsBC(final ECParameterSpec ecParameterSpec, final SecureRandom secureRandom) {
            return new ECKeyGenerationParameters(new ECDomainParameters(ecParameterSpec.getCurve(), ecParameterSpec.getG(), ecParameterSpec.getN(), ecParameterSpec.getH()), secureRandom);
        }
        
        protected ECKeyGenerationParameters createKeyGenParamsJCE(final java.security.spec.ECParameterSpec ecParameterSpec, final SecureRandom secureRandom) {
            if (ecParameterSpec instanceof ECNamedCurveSpec) {
                final X9ECParameters domainParametersFromName = ECUtils.getDomainParametersFromName(((ECNamedCurveSpec)ecParameterSpec).getName());
                if (domainParametersFromName != null) {
                    return new ECKeyGenerationParameters(new ECDomainParameters(domainParametersFromName.getCurve(), domainParametersFromName.getG(), domainParametersFromName.getN(), domainParametersFromName.getH()), secureRandom);
                }
            }
            final ECCurve convertCurve = EC5Util.convertCurve(ecParameterSpec.getCurve());
            return new ECKeyGenerationParameters(new ECDomainParameters(convertCurve, EC5Util.convertPoint(convertCurve, ecParameterSpec.getGenerator()), ecParameterSpec.getOrder(), BigInteger.valueOf(ecParameterSpec.getCofactor())), secureRandom);
        }
        
        protected ECNamedCurveSpec createNamedCurveSpec(final String s) throws InvalidAlgorithmParameterException {
            X9ECParameters x9ECParameters = ECUtils.getDomainParametersFromName(s);
            if (x9ECParameters == null) {
                try {
                    x9ECParameters = ECNamedCurveTable.getByOID(new ASN1ObjectIdentifier(s));
                    if (x9ECParameters == null) {
                        x9ECParameters = this.configuration.getAdditionalECParameters().get(new ASN1ObjectIdentifier(s));
                        if (x9ECParameters == null) {
                            throw new InvalidAlgorithmParameterException("unknown curve OID: " + s);
                        }
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw new InvalidAlgorithmParameterException("unknown curve name: " + s);
                }
            }
            return new ECNamedCurveSpec(s, x9ECParameters.getCurve(), x9ECParameters.getG(), x9ECParameters.getN(), x9ECParameters.getH(), null);
        }
        
        protected void initializeNamedCurve(final String s, final SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            final ECNamedCurveSpec namedCurveSpec = this.createNamedCurveSpec(s);
            this.ecParams = namedCurveSpec;
            this.param = this.createKeyGenParamsJCE(namedCurveSpec, secureRandom);
        }
        
        static {
            (EC.ecParameters = new Hashtable()).put(Integers.valueOf(192), new ECGenParameterSpec("prime192v1"));
            EC.ecParameters.put(Integers.valueOf(239), new ECGenParameterSpec("prime239v1"));
            EC.ecParameters.put(Integers.valueOf(256), new ECGenParameterSpec("prime256v1"));
            EC.ecParameters.put(Integers.valueOf(224), new ECGenParameterSpec("P-224"));
            EC.ecParameters.put(Integers.valueOf(384), new ECGenParameterSpec("P-384"));
            EC.ecParameters.put(Integers.valueOf(521), new ECGenParameterSpec("P-521"));
        }
    }
    
    public static class ECDH extends EC
    {
        public ECDH() {
            super("ECDH", BouncyCastleProvider.CONFIGURATION);
        }
    }
    
    public static class ECDHC extends EC
    {
        public ECDHC() {
            super("ECDHC", BouncyCastleProvider.CONFIGURATION);
        }
    }
    
    public static class ECDSA extends EC
    {
        public ECDSA() {
            super("ECDSA", BouncyCastleProvider.CONFIGURATION);
        }
    }
    
    public static class ECMQV extends EC
    {
        public ECMQV() {
            super("ECMQV", BouncyCastleProvider.CONFIGURATION);
        }
    }
}
