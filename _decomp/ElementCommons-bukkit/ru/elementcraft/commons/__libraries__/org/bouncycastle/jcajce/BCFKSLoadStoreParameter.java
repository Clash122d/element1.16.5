// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce;

import java.security.PublicKey;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.PBKDF2Config;
import java.security.KeyStore;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.cert.X509Certificate;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.PBKDFConfig;

public class BCFKSLoadStoreParameter extends BCLoadStoreParameter
{
    private final PBKDFConfig storeConfig;
    private final EncryptionAlgorithm encAlg;
    private final MacAlgorithm macAlg;
    private final SignatureAlgorithm sigAlg;
    private final Key sigKey;
    private final X509Certificate[] certificates;
    private final CertChainValidator validator;
    
    private BCFKSLoadStoreParameter(final Builder builder) {
        super(builder.in, builder.out, builder.protectionParameter);
        this.storeConfig = builder.storeConfig;
        this.encAlg = builder.encAlg;
        this.macAlg = builder.macAlg;
        this.sigAlg = builder.sigAlg;
        this.sigKey = builder.sigKey;
        this.certificates = builder.certs;
        this.validator = builder.validator;
    }
    
    public PBKDFConfig getStorePBKDFConfig() {
        return this.storeConfig;
    }
    
    public EncryptionAlgorithm getStoreEncryptionAlgorithm() {
        return this.encAlg;
    }
    
    public MacAlgorithm getStoreMacAlgorithm() {
        return this.macAlg;
    }
    
    public SignatureAlgorithm getStoreSignatureAlgorithm() {
        return this.sigAlg;
    }
    
    public Key getStoreSignatureKey() {
        return this.sigKey;
    }
    
    public X509Certificate[] getStoreCertificates() {
        return this.certificates;
    }
    
    public CertChainValidator getCertChainValidator() {
        return this.validator;
    }
    
    public static class Builder
    {
        private final OutputStream out;
        private final InputStream in;
        private final KeyStore.ProtectionParameter protectionParameter;
        private final Key sigKey;
        private PBKDFConfig storeConfig;
        private EncryptionAlgorithm encAlg;
        private MacAlgorithm macAlg;
        private SignatureAlgorithm sigAlg;
        private X509Certificate[] certs;
        private CertChainValidator validator;
        
        public Builder() {
            this((OutputStream)null, (KeyStore.ProtectionParameter)null);
        }
        
        public Builder(final OutputStream outputStream, final char[] password) {
            this(outputStream, new KeyStore.PasswordProtection(password));
        }
        
        public Builder(final OutputStream out, final KeyStore.ProtectionParameter protectionParameter) {
            this.storeConfig = new PBKDF2Config.Builder().withIterationCount(16384).withSaltLength(64).withPRF(PBKDF2Config.PRF_SHA512).build();
            this.encAlg = EncryptionAlgorithm.AES256_CCM;
            this.macAlg = MacAlgorithm.HmacSHA512;
            this.sigAlg = SignatureAlgorithm.SHA512withECDSA;
            this.certs = null;
            this.in = null;
            this.out = out;
            this.protectionParameter = protectionParameter;
            this.sigKey = null;
        }
        
        public Builder(final OutputStream out, final PrivateKey sigKey) {
            this.storeConfig = new PBKDF2Config.Builder().withIterationCount(16384).withSaltLength(64).withPRF(PBKDF2Config.PRF_SHA512).build();
            this.encAlg = EncryptionAlgorithm.AES256_CCM;
            this.macAlg = MacAlgorithm.HmacSHA512;
            this.sigAlg = SignatureAlgorithm.SHA512withECDSA;
            this.certs = null;
            this.in = null;
            this.out = out;
            this.protectionParameter = null;
            this.sigKey = sigKey;
        }
        
        public Builder(final InputStream in, final PublicKey sigKey) {
            this.storeConfig = new PBKDF2Config.Builder().withIterationCount(16384).withSaltLength(64).withPRF(PBKDF2Config.PRF_SHA512).build();
            this.encAlg = EncryptionAlgorithm.AES256_CCM;
            this.macAlg = MacAlgorithm.HmacSHA512;
            this.sigAlg = SignatureAlgorithm.SHA512withECDSA;
            this.certs = null;
            this.in = in;
            this.out = null;
            this.protectionParameter = null;
            this.sigKey = sigKey;
        }
        
        public Builder(final InputStream in, final CertChainValidator validator) {
            this.storeConfig = new PBKDF2Config.Builder().withIterationCount(16384).withSaltLength(64).withPRF(PBKDF2Config.PRF_SHA512).build();
            this.encAlg = EncryptionAlgorithm.AES256_CCM;
            this.macAlg = MacAlgorithm.HmacSHA512;
            this.sigAlg = SignatureAlgorithm.SHA512withECDSA;
            this.certs = null;
            this.in = in;
            this.out = null;
            this.protectionParameter = null;
            this.validator = validator;
            this.sigKey = null;
        }
        
        public Builder(final InputStream inputStream, final char[] password) {
            this(inputStream, new KeyStore.PasswordProtection(password));
        }
        
        public Builder(final InputStream in, final KeyStore.ProtectionParameter protectionParameter) {
            this.storeConfig = new PBKDF2Config.Builder().withIterationCount(16384).withSaltLength(64).withPRF(PBKDF2Config.PRF_SHA512).build();
            this.encAlg = EncryptionAlgorithm.AES256_CCM;
            this.macAlg = MacAlgorithm.HmacSHA512;
            this.sigAlg = SignatureAlgorithm.SHA512withECDSA;
            this.certs = null;
            this.in = in;
            this.out = null;
            this.protectionParameter = protectionParameter;
            this.sigKey = null;
        }
        
        public Builder withStorePBKDFConfig(final PBKDFConfig storeConfig) {
            this.storeConfig = storeConfig;
            return this;
        }
        
        public Builder withStoreEncryptionAlgorithm(final EncryptionAlgorithm encAlg) {
            this.encAlg = encAlg;
            return this;
        }
        
        public Builder withStoreMacAlgorithm(final MacAlgorithm macAlg) {
            this.macAlg = macAlg;
            return this;
        }
        
        public Builder withCertificates(final X509Certificate[] array) {
            final X509Certificate[] certs = new X509Certificate[array.length];
            System.arraycopy(array, 0, certs, 0, certs.length);
            this.certs = certs;
            return this;
        }
        
        public Builder withStoreSignatureAlgorithm(final SignatureAlgorithm sigAlg) {
            this.sigAlg = sigAlg;
            return this;
        }
        
        public BCFKSLoadStoreParameter build() {
            return new BCFKSLoadStoreParameter(this, null);
        }
    }
    
    public enum EncryptionAlgorithm
    {
        AES256_CCM, 
        AES256_KWP;
    }
    
    public enum MacAlgorithm
    {
        HmacSHA512, 
        HmacSHA3_512;
    }
    
    public enum SignatureAlgorithm
    {
        SHA512withDSA, 
        SHA3_512withDSA, 
        SHA512withECDSA, 
        SHA3_512withECDSA, 
        SHA512withRSA, 
        SHA3_512withRSA;
    }
    
    public interface CertChainValidator
    {
        boolean isValid(final X509Certificate[] p0);
    }
}
