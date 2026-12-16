// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.bc.BCObjectIdentifiers;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.SecretKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.io.CipherOutputStream;
import java.io.OutputStream;
import javax.crypto.Cipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PBKDF2Params;
import javax.crypto.spec.PBEKeySpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PBES2Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.EncryptionScheme;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.KeyDerivationFunc;
import java.security.spec.KeySpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.ScryptKeySpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.ScryptParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.ScryptConfig;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PKCS12KeyWithParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OutputEncryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DefaultAlgorithmNameFinder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DefaultSecretKeySizeProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.PBKDF2Config;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.AlgorithmNameFinder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.SecretKeySizeProvider;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.PBKDFConfig;

public class JcePKCSPBEOutputEncryptorBuilder
{
    private final PBKDFConfig pbkdf;
    private JcaJceHelper helper;
    private ASN1ObjectIdentifier algorithm;
    private ASN1ObjectIdentifier keyEncAlgorithm;
    private SecureRandom random;
    private SecretKeySizeProvider keySizeProvider;
    private AlgorithmNameFinder algorithmNameFinder;
    private int iterationCount;
    private PBKDF2Config.Builder pbkdfBuilder;
    
    public JcePKCSPBEOutputEncryptorBuilder(final ASN1ObjectIdentifier keyEncAlgorithm) {
        this.helper = new DefaultJcaJceHelper();
        this.keySizeProvider = DefaultSecretKeySizeProvider.INSTANCE;
        this.algorithmNameFinder = new DefaultAlgorithmNameFinder();
        this.iterationCount = 1024;
        this.pbkdfBuilder = new PBKDF2Config.Builder();
        this.pbkdf = null;
        if (this.isPKCS12(keyEncAlgorithm)) {
            this.algorithm = keyEncAlgorithm;
            this.keyEncAlgorithm = keyEncAlgorithm;
        }
        else {
            this.algorithm = PKCSObjectIdentifiers.id_PBES2;
            this.keyEncAlgorithm = keyEncAlgorithm;
        }
    }
    
    public JcePKCSPBEOutputEncryptorBuilder(final PBKDFConfig pbkdf, final ASN1ObjectIdentifier keyEncAlgorithm) {
        this.helper = new DefaultJcaJceHelper();
        this.keySizeProvider = DefaultSecretKeySizeProvider.INSTANCE;
        this.algorithmNameFinder = new DefaultAlgorithmNameFinder();
        this.iterationCount = 1024;
        this.pbkdfBuilder = new PBKDF2Config.Builder();
        this.algorithm = PKCSObjectIdentifiers.id_PBES2;
        this.pbkdf = pbkdf;
        this.keyEncAlgorithm = keyEncAlgorithm;
    }
    
    public JcePKCSPBEOutputEncryptorBuilder setProvider(final Provider provider) {
        this.helper = new ProviderJcaJceHelper(provider);
        return this;
    }
    
    public JcePKCSPBEOutputEncryptorBuilder setProvider(final String s) {
        this.helper = new NamedJcaJceHelper(s);
        return this;
    }
    
    public JcePKCSPBEOutputEncryptorBuilder setRandom(final SecureRandom random) {
        this.random = random;
        return this;
    }
    
    public JcePKCSPBEOutputEncryptorBuilder setKeySizeProvider(final SecretKeySizeProvider keySizeProvider) {
        this.keySizeProvider = keySizeProvider;
        return this;
    }
    
    public JcePKCSPBEOutputEncryptorBuilder setPRF(final AlgorithmIdentifier algorithmIdentifier) {
        if (this.pbkdf != null) {
            throw new IllegalStateException("set PRF count using PBKDFDef");
        }
        this.pbkdfBuilder.withPRF(algorithmIdentifier);
        return this;
    }
    
    public JcePKCSPBEOutputEncryptorBuilder setIterationCount(final int iterationCount) {
        if (this.pbkdf != null) {
            throw new IllegalStateException("set iteration count using PBKDFDef");
        }
        this.iterationCount = iterationCount;
        this.pbkdfBuilder.withIterationCount(iterationCount);
        return this;
    }
    
    public OutputEncryptor build(final char[] password) throws OperatorCreationException {
        if (this.random == null) {
            this.random = new SecureRandom();
        }
        try {
            Cipher cipher;
            AlgorithmIdentifier algorithmIdentifier;
            if (this.isPKCS12(this.algorithm)) {
                final byte[] bytes = new byte[20];
                this.random.nextBytes(bytes);
                cipher = this.helper.createCipher(this.algorithm.getId());
                cipher.init(1, new PKCS12KeyWithParameters(password, bytes, this.iterationCount));
                algorithmIdentifier = new AlgorithmIdentifier(this.algorithm, new PKCS12PBEParams(bytes, this.iterationCount));
            }
            else {
                if (!this.algorithm.equals(PKCSObjectIdentifiers.id_PBES2)) {
                    throw new OperatorCreationException("unrecognised algorithm");
                }
                final PBKDFConfig pbkdfConfig = (this.pbkdf == null) ? this.pbkdfBuilder.build() : this.pbkdf;
                if (MiscObjectIdentifiers.id_scrypt.equals(pbkdfConfig.getAlgorithm())) {
                    final ScryptConfig scryptConfig = (ScryptConfig)pbkdfConfig;
                    final byte[] bytes2 = new byte[scryptConfig.getSaltLength()];
                    this.random.nextBytes(bytes2);
                    final ScryptParams scryptParams = new ScryptParams(bytes2, scryptConfig.getCostParameter(), scryptConfig.getBlockSize(), scryptConfig.getParallelizationParameter());
                    final SecretKey generateSecret = this.helper.createSecretKeyFactory("SCRYPT").generateSecret(new ScryptKeySpec(password, bytes2, scryptConfig.getCostParameter(), scryptConfig.getBlockSize(), scryptConfig.getParallelizationParameter(), this.keySizeProvider.getKeySize(new AlgorithmIdentifier(this.keyEncAlgorithm))));
                    cipher = this.helper.createCipher(this.keyEncAlgorithm.getId());
                    cipher.init(1, this.simplifyPbeKey(generateSecret), this.random);
                    algorithmIdentifier = new AlgorithmIdentifier(this.algorithm, new PBES2Parameters(new KeyDerivationFunc(MiscObjectIdentifiers.id_scrypt, scryptParams), new EncryptionScheme(this.keyEncAlgorithm, ASN1Primitive.fromByteArray(cipher.getParameters().getEncoded()))));
                }
                else {
                    final PBKDF2Config pbkdf2Config = (PBKDF2Config)pbkdfConfig;
                    final byte[] array = new byte[pbkdf2Config.getSaltLength()];
                    this.random.nextBytes(array);
                    final SecretKey generateSecret2 = this.helper.createSecretKeyFactory(JceUtils.getAlgorithm(pbkdf2Config.getPRF().getAlgorithm())).generateSecret(new PBEKeySpec(password, array, pbkdf2Config.getIterationCount(), this.keySizeProvider.getKeySize(new AlgorithmIdentifier(this.keyEncAlgorithm))));
                    cipher = this.helper.createCipher(this.keyEncAlgorithm.getId());
                    cipher.init(1, this.simplifyPbeKey(generateSecret2), this.random);
                    PBES2Parameters pbes2Parameters;
                    if (cipher.getParameters() != null) {
                        pbes2Parameters = new PBES2Parameters(new KeyDerivationFunc(PKCSObjectIdentifiers.id_PBKDF2, new PBKDF2Params(array, pbkdf2Config.getIterationCount(), pbkdf2Config.getPRF())), new EncryptionScheme(this.keyEncAlgorithm, ASN1Primitive.fromByteArray(cipher.getParameters().getEncoded())));
                    }
                    else {
                        pbes2Parameters = new PBES2Parameters(new KeyDerivationFunc(PKCSObjectIdentifiers.id_PBKDF2, new PBKDF2Params(array, pbkdf2Config.getIterationCount(), pbkdf2Config.getPRF())), new EncryptionScheme(this.keyEncAlgorithm));
                    }
                    algorithmIdentifier = new AlgorithmIdentifier(this.algorithm, pbes2Parameters);
                }
            }
            return new OutputEncryptor() {
                public AlgorithmIdentifier getAlgorithmIdentifier() {
                    return algorithmIdentifier;
                }
                
                public OutputStream getOutputStream(final OutputStream outputStream) {
                    return new CipherOutputStream(outputStream, cipher);
                }
                
                public GenericKey getKey() {
                    if (JcePKCSPBEOutputEncryptorBuilder.this.isPKCS12(algorithmIdentifier.getAlgorithm())) {
                        return new GenericKey(algorithmIdentifier, PKCS12PasswordToBytes(password));
                    }
                    return new GenericKey(algorithmIdentifier, PKCS5PasswordToBytes(password));
                }
            };
        }
        catch (final Exception ex) {
            throw new OperatorCreationException("unable to create OutputEncryptor: " + ex.getMessage(), ex);
        }
    }
    
    private SecretKey simplifyPbeKey(SecretKey secretKey) {
        if (this.algorithmNameFinder.hasAlgorithmName(this.keyEncAlgorithm) && this.algorithmNameFinder.getAlgorithmName(this.keyEncAlgorithm).indexOf("AES") >= 0) {
            secretKey = new SecretKeySpec(secretKey.getEncoded(), "AES");
        }
        return secretKey;
    }
    
    private boolean isPKCS12(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return asn1ObjectIdentifier.on(PKCSObjectIdentifiers.pkcs_12PbeIds) || asn1ObjectIdentifier.on(BCObjectIdentifiers.bc_pbe_sha1_pkcs12) || asn1ObjectIdentifier.on(BCObjectIdentifiers.bc_pbe_sha256_pkcs12);
    }
    
    private static byte[] PKCS5PasswordToBytes(final char[] array) {
        if (array != null) {
            final byte[] array2 = new byte[array.length];
            for (int i = 0; i != array2.length; ++i) {
                array2[i] = (byte)array[i];
            }
            return array2;
        }
        return new byte[0];
    }
    
    private static byte[] PKCS12PasswordToBytes(final char[] array) {
        if (array != null && array.length > 0) {
            final byte[] array2 = new byte[(array.length + 1) * 2];
            for (int i = 0; i != array.length; ++i) {
                array2[i * 2] = (byte)(array[i] >>> 8);
                array2[i * 2 + 1] = (byte)array[i];
            }
            return array2;
        }
        return new byte[0];
    }
}
