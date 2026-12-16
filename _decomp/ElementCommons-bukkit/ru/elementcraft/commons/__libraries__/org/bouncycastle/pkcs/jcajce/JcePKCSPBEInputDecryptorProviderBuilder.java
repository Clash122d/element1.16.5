// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import javax.crypto.SecretKeyFactory;
import javax.crypto.SecretKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.io.CipherInputStream;
import java.io.InputStream;
import javax.crypto.spec.PBEParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CharToByteConverter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PBKDF1Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.PasswordConverter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PBEParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.GOST28147ParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.GOST28147Parameters;
import java.security.AlgorithmParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.PBKDF2KeySpec;
import javax.crypto.spec.PBEKeySpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PBKDF2Params;
import java.security.spec.KeySpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.ScryptKeySpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.ScryptParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PBES2Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PKCS12KeyWithParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import javax.crypto.Cipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DefaultSecretKeySizeProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.SecretKeySizeProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;

public class JcePKCSPBEInputDecryptorProviderBuilder
{
    private JcaJceHelper helper;
    private boolean wrongPKCS12Zero;
    private SecretKeySizeProvider keySizeProvider;
    
    public JcePKCSPBEInputDecryptorProviderBuilder() {
        this.helper = new DefaultJcaJceHelper();
        this.wrongPKCS12Zero = false;
        this.keySizeProvider = DefaultSecretKeySizeProvider.INSTANCE;
    }
    
    public JcePKCSPBEInputDecryptorProviderBuilder setProvider(final Provider provider) {
        this.helper = new ProviderJcaJceHelper(provider);
        return this;
    }
    
    public JcePKCSPBEInputDecryptorProviderBuilder setProvider(final String s) {
        this.helper = new NamedJcaJceHelper(s);
        return this;
    }
    
    public JcePKCSPBEInputDecryptorProviderBuilder setTryWrongPKCS12Zero(final boolean wrongPKCS12Zero) {
        this.wrongPKCS12Zero = wrongPKCS12Zero;
        return this;
    }
    
    public JcePKCSPBEInputDecryptorProviderBuilder setKeySizeProvider(final SecretKeySizeProvider keySizeProvider) {
        this.keySizeProvider = keySizeProvider;
        return this;
    }
    
    public InputDecryptorProvider build(final char[] array) {
        return new InputDecryptorProvider() {
            private Cipher cipher;
            private AlgorithmIdentifier encryptionAlg;
            
            public InputDecryptor get(final AlgorithmIdentifier encryptionAlg) throws OperatorCreationException {
                final ASN1ObjectIdentifier algorithm = encryptionAlg.getAlgorithm();
                try {
                    if (algorithm.on(PKCSObjectIdentifiers.pkcs_12PbeIds)) {
                        final PKCS12PBEParams instance = PKCS12PBEParams.getInstance(encryptionAlg.getParameters());
                        (this.cipher = JcePKCSPBEInputDecryptorProviderBuilder.this.helper.createCipher(algorithm.getId())).init(2, new PKCS12KeyWithParameters(array, JcePKCSPBEInputDecryptorProviderBuilder.this.wrongPKCS12Zero, instance.getIV(), instance.getIterations().intValue()));
                        this.encryptionAlg = encryptionAlg;
                    }
                    else if (algorithm.equals(PKCSObjectIdentifiers.id_PBES2)) {
                        final PBES2Parameters instance2 = PBES2Parameters.getInstance(encryptionAlg.getParameters());
                        SecretKey secretKey;
                        if (MiscObjectIdentifiers.id_scrypt.equals(instance2.getKeyDerivationFunc().getAlgorithm())) {
                            final ScryptParams instance3 = ScryptParams.getInstance(instance2.getKeyDerivationFunc().getParameters());
                            secretKey = JcePKCSPBEInputDecryptorProviderBuilder.this.helper.createSecretKeyFactory("SCRYPT").generateSecret(new ScryptKeySpec(array, instance3.getSalt(), instance3.getCostParameter().intValue(), instance3.getBlockSize().intValue(), instance3.getParallelizationParameter().intValue(), JcePKCSPBEInputDecryptorProviderBuilder.this.keySizeProvider.getKeySize(AlgorithmIdentifier.getInstance(instance2.getEncryptionScheme()))));
                        }
                        else {
                            final SecretKeyFactory secretKeyFactory = JcePKCSPBEInputDecryptorProviderBuilder.this.helper.createSecretKeyFactory(instance2.getKeyDerivationFunc().getAlgorithm().getId());
                            final PBKDF2Params instance4 = PBKDF2Params.getInstance(instance2.getKeyDerivationFunc().getParameters());
                            final AlgorithmIdentifier instance5 = AlgorithmIdentifier.getInstance(instance2.getEncryptionScheme());
                            if (instance4.isDefaultPrf()) {
                                secretKey = secretKeyFactory.generateSecret(new PBEKeySpec(array, instance4.getSalt(), instance4.getIterationCount().intValue(), JcePKCSPBEInputDecryptorProviderBuilder.this.keySizeProvider.getKeySize(instance5)));
                            }
                            else {
                                secretKey = secretKeyFactory.generateSecret(new PBKDF2KeySpec(array, instance4.getSalt(), instance4.getIterationCount().intValue(), JcePKCSPBEInputDecryptorProviderBuilder.this.keySizeProvider.getKeySize(instance5), instance4.getPrf()));
                            }
                        }
                        this.cipher = JcePKCSPBEInputDecryptorProviderBuilder.this.helper.createCipher(instance2.getEncryptionScheme().getAlgorithm().getId());
                        this.encryptionAlg = AlgorithmIdentifier.getInstance(instance2.getEncryptionScheme());
                        final ASN1Encodable parameters = instance2.getEncryptionScheme().getParameters();
                        if (parameters instanceof ASN1OctetString) {
                            this.cipher.init(2, secretKey, new IvParameterSpec(ASN1OctetString.getInstance(parameters).getOctets()));
                        }
                        else if (parameters instanceof ASN1Sequence && JcePKCSPBEInputDecryptorProviderBuilder.this.isCCMorGCM(instance2.getEncryptionScheme())) {
                            final AlgorithmParameters instance6 = AlgorithmParameters.getInstance(instance2.getEncryptionScheme().getAlgorithm().getId());
                            instance6.init(((ASN1Sequence)parameters).getEncoded());
                            this.cipher.init(2, secretKey, instance6);
                        }
                        else if (parameters == null) {
                            this.cipher.init(2, secretKey);
                        }
                        else {
                            final GOST28147Parameters instance7 = GOST28147Parameters.getInstance(parameters);
                            this.cipher.init(2, secretKey, new GOST28147ParameterSpec(instance7.getEncryptionParamSet(), instance7.getIV()));
                        }
                    }
                    else {
                        if (!algorithm.equals(PKCSObjectIdentifiers.pbeWithMD5AndDES_CBC) && !algorithm.equals(PKCSObjectIdentifiers.pbeWithSHA1AndDES_CBC)) {
                            throw new OperatorCreationException("unable to create InputDecryptor: algorithm " + algorithm + " unknown.");
                        }
                        final PBEParameter instance8 = PBEParameter.getInstance(encryptionAlg.getParameters());
                        (this.cipher = JcePKCSPBEInputDecryptorProviderBuilder.this.helper.createCipher(algorithm.getId())).init(2, new PBKDF1Key(array, PasswordConverter.ASCII), new PBEParameterSpec(instance8.getSalt(), instance8.getIterationCount().intValue()));
                    }
                }
                catch (final Exception ex) {
                    throw new OperatorCreationException("unable to create InputDecryptor: " + ex.getMessage(), ex);
                }
                return new InputDecryptor() {
                    public AlgorithmIdentifier getAlgorithmIdentifier() {
                        return InputDecryptorProvider.this.encryptionAlg;
                    }
                    
                    public InputStream getInputStream(final InputStream inputStream) {
                        return new CipherInputStream(inputStream, InputDecryptorProvider.this.cipher);
                    }
                };
            }
        };
    }
    
    private boolean isCCMorGCM(final ASN1Encodable asn1Encodable) {
        final ASN1Encodable parameters = AlgorithmIdentifier.getInstance(asn1Encodable).getParameters();
        if (parameters instanceof ASN1Sequence) {
            final ASN1Sequence instance = ASN1Sequence.getInstance(parameters);
            if (instance.size() == 2) {
                return instance.getObjectAt(1) instanceof ASN1Integer;
            }
        }
        return false;
    }
}
