// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.jcajce;

import java.security.AlgorithmParameters;
import javax.crypto.SecretKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.EncryptionScheme;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.KeyDerivationFunc;
import java.security.GeneralSecurityException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.io.CipherInputStream;
import java.io.InputStream;
import javax.crypto.Cipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PBKDF1KeyWithParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Strings;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CharToByteConverter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PBEParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl.PEMException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PKCS12KeyWithParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PBKDF2Params;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PBES2Parameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;

public class JceOpenSSLPKCS8DecryptorProviderBuilder
{
    private JcaJceHelper helper;
    
    public JceOpenSSLPKCS8DecryptorProviderBuilder() {
        this.helper = new DefaultJcaJceHelper();
    }
    
    public JceOpenSSLPKCS8DecryptorProviderBuilder setProvider(final String s) {
        this.helper = new NamedJcaJceHelper(s);
        return this;
    }
    
    public JceOpenSSLPKCS8DecryptorProviderBuilder setProvider(final Provider provider) {
        this.helper = new ProviderJcaJceHelper(provider);
        return this;
    }
    
    public InputDecryptorProvider build(final char[] array) throws OperatorCreationException {
        return new InputDecryptorProvider() {
            public InputDecryptor get(final AlgorithmIdentifier algorithmIdentifier) throws OperatorCreationException {
                try {
                    Cipher cipher;
                    if (PEMUtilities.isPKCS5Scheme2(algorithmIdentifier.getAlgorithm())) {
                        final PBES2Parameters instance = PBES2Parameters.getInstance(algorithmIdentifier.getParameters());
                        final KeyDerivationFunc keyDerivationFunc = instance.getKeyDerivationFunc();
                        final EncryptionScheme encryptionScheme = instance.getEncryptionScheme();
                        final PBKDF2Params pbkdf2Params = (PBKDF2Params)keyDerivationFunc.getParameters();
                        final int intValue = pbkdf2Params.getIterationCount().intValue();
                        final byte[] salt = pbkdf2Params.getSalt();
                        final String id = encryptionScheme.getAlgorithm().getId();
                        SecretKey key;
                        if (PEMUtilities.isHmacSHA1(pbkdf2Params.getPrf())) {
                            key = PEMUtilities.generateSecretKeyForPKCS5Scheme2(JceOpenSSLPKCS8DecryptorProviderBuilder.this.helper, id, array, salt, intValue);
                        }
                        else {
                            key = PEMUtilities.generateSecretKeyForPKCS5Scheme2(JceOpenSSLPKCS8DecryptorProviderBuilder.this.helper, id, array, salt, intValue, pbkdf2Params.getPrf());
                        }
                        cipher = JceOpenSSLPKCS8DecryptorProviderBuilder.this.helper.createCipher(id);
                        final AlgorithmParameters algorithmParameters = JceOpenSSLPKCS8DecryptorProviderBuilder.this.helper.createAlgorithmParameters(id);
                        algorithmParameters.init(encryptionScheme.getParameters().toASN1Primitive().getEncoded());
                        cipher.init(2, key, algorithmParameters);
                    }
                    else if (PEMUtilities.isPKCS12(algorithmIdentifier.getAlgorithm())) {
                        final PKCS12PBEParams instance2 = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
                        cipher = JceOpenSSLPKCS8DecryptorProviderBuilder.this.helper.createCipher(algorithmIdentifier.getAlgorithm().getId());
                        cipher.init(2, new PKCS12KeyWithParameters(array, instance2.getIV(), instance2.getIterations().intValue()));
                    }
                    else {
                        if (!PEMUtilities.isPKCS5Scheme1(algorithmIdentifier.getAlgorithm())) {
                            throw new PEMException("Unknown algorithm: " + algorithmIdentifier.getAlgorithm());
                        }
                        final PBEParameter instance3 = PBEParameter.getInstance(algorithmIdentifier.getParameters());
                        cipher = JceOpenSSLPKCS8DecryptorProviderBuilder.this.helper.createCipher(algorithmIdentifier.getAlgorithm().getId());
                        cipher.init(2, new PBKDF1KeyWithParameters(array, new CharToByteConverter() {
                            public String getType() {
                                return "ASCII";
                            }
                            
                            public byte[] convert(final char[] array) {
                                return Strings.toByteArray(array);
                            }
                        }, instance3.getSalt(), instance3.getIterationCount().intValue()));
                    }
                    return new InputDecryptor() {
                        public AlgorithmIdentifier getAlgorithmIdentifier() {
                            return algorithmIdentifier;
                        }
                        
                        public InputStream getInputStream(final InputStream inputStream) {
                            return new CipherInputStream(inputStream, cipher);
                        }
                    };
                }
                catch (final IOException ex) {
                    throw new OperatorCreationException(algorithmIdentifier.getAlgorithm() + " not available: " + ex.getMessage(), ex);
                }
                catch (final GeneralSecurityException ex2) {
                    throw new OperatorCreationException(algorithmIdentifier.getAlgorithm() + " not available: " + ex2.getMessage(), ex2);
                }
            }
        };
    }
}
