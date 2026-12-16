// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.PBEParametersGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BufferedBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.io.CipherInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA1Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ExtendedDigest;

public class BcPKCS12PBEInputDecryptorProviderBuilder
{
    private ExtendedDigest digest;
    
    public BcPKCS12PBEInputDecryptorProviderBuilder() {
        this(new SHA1Digest());
    }
    
    public BcPKCS12PBEInputDecryptorProviderBuilder(final ExtendedDigest digest) {
        this.digest = digest;
    }
    
    public InputDecryptorProvider build(final char[] array) {
        return new InputDecryptorProvider() {
            public InputDecryptor get(final AlgorithmIdentifier algorithmIdentifier) {
                final PaddedBufferedBlockCipher engine = PKCS12PBEUtils.getEngine(algorithmIdentifier.getAlgorithm());
                engine.init(false, PKCS12PBEUtils.createCipherParameters(algorithmIdentifier.getAlgorithm(), BcPKCS12PBEInputDecryptorProviderBuilder.this.digest, engine.getBlockSize(), PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters()), array));
                return new InputDecryptor() {
                    public AlgorithmIdentifier getAlgorithmIdentifier() {
                        return algorithmIdentifier;
                    }
                    
                    public InputStream getInputStream(final InputStream inputStream) {
                        return new CipherInputStream(inputStream, engine);
                    }
                    
                    public GenericKey getKey() {
                        return new GenericKey(PBEParametersGenerator.PKCS12PasswordToBytes(array));
                    }
                };
            }
        };
    }
}
