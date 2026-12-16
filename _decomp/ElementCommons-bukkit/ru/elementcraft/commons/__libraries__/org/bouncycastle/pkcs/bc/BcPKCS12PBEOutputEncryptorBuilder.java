// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.PBEParametersGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.io.CipherOutputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OutputEncryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.BlockCipherPadding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.PKCS7Padding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA1Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BufferedBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ExtendedDigest;

public class BcPKCS12PBEOutputEncryptorBuilder
{
    private ExtendedDigest digest;
    private BufferedBlockCipher engine;
    private ASN1ObjectIdentifier algorithm;
    private SecureRandom random;
    private int iterationCount;
    
    public BcPKCS12PBEOutputEncryptorBuilder(final ASN1ObjectIdentifier asn1ObjectIdentifier, final BlockCipher blockCipher) {
        this(asn1ObjectIdentifier, blockCipher, new SHA1Digest());
    }
    
    public BcPKCS12PBEOutputEncryptorBuilder(final ASN1ObjectIdentifier algorithm, final BlockCipher blockCipher, final ExtendedDigest digest) {
        this.iterationCount = 1024;
        this.algorithm = algorithm;
        this.engine = new PaddedBufferedBlockCipher(blockCipher, new PKCS7Padding());
        this.digest = digest;
    }
    
    public BcPKCS12PBEOutputEncryptorBuilder setIterationCount(final int iterationCount) {
        this.iterationCount = iterationCount;
        return this;
    }
    
    public OutputEncryptor build(final char[] array) {
        if (this.random == null) {
            this.random = new SecureRandom();
        }
        final byte[] bytes = new byte[20];
        this.random.nextBytes(bytes);
        final PKCS12PBEParams pkcs12PBEParams = new PKCS12PBEParams(bytes, this.iterationCount);
        this.engine.init(true, PKCS12PBEUtils.createCipherParameters(this.algorithm, this.digest, this.engine.getBlockSize(), pkcs12PBEParams, array));
        return new OutputEncryptor() {
            public AlgorithmIdentifier getAlgorithmIdentifier() {
                return new AlgorithmIdentifier(BcPKCS12PBEOutputEncryptorBuilder.this.algorithm, pkcs12PBEParams);
            }
            
            public OutputStream getOutputStream(final OutputStream outputStream) {
                return new CipherOutputStream(outputStream, BcPKCS12PBEOutputEncryptorBuilder.this.engine);
            }
            
            public GenericKey getKey() {
                return new GenericKey(new AlgorithmIdentifier(BcPKCS12PBEOutputEncryptorBuilder.this.algorithm, pkcs12PBEParams), PBEParametersGenerator.PKCS12PasswordToBytes(array));
            }
        };
    }
}
