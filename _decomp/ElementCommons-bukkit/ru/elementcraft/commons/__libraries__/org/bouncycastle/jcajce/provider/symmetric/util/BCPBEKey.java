// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.PBEParametersGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithIV;
import javax.crypto.spec.PBEKeySpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.security.auth.Destroyable;
import javax.crypto.interfaces.PBEKey;

public class BCPBEKey implements PBEKey, Destroyable
{
    private final AtomicBoolean hasBeenDestroyed;
    String algorithm;
    ASN1ObjectIdentifier oid;
    int type;
    int digest;
    int keySize;
    int ivSize;
    private final char[] password;
    private final byte[] salt;
    private final int iterationCount;
    private final CipherParameters param;
    boolean tryWrong;
    
    public BCPBEKey(final String algorithm, final ASN1ObjectIdentifier oid, final int type, final int digest, final int keySize, final int ivSize, final PBEKeySpec pbeKeySpec, final CipherParameters param) {
        this.hasBeenDestroyed = new AtomicBoolean(false);
        this.tryWrong = false;
        this.algorithm = algorithm;
        this.oid = oid;
        this.type = type;
        this.digest = digest;
        this.keySize = keySize;
        this.ivSize = ivSize;
        this.password = pbeKeySpec.getPassword();
        this.iterationCount = pbeKeySpec.getIterationCount();
        this.salt = pbeKeySpec.getSalt();
        this.param = param;
    }
    
    public BCPBEKey(final String algorithm, final CipherParameters param) {
        this.hasBeenDestroyed = new AtomicBoolean(false);
        this.tryWrong = false;
        this.algorithm = algorithm;
        this.param = param;
        this.password = null;
        this.iterationCount = -1;
        this.salt = null;
    }
    
    public String getAlgorithm() {
        checkDestroyed(this);
        return this.algorithm;
    }
    
    public String getFormat() {
        return "RAW";
    }
    
    public byte[] getEncoded() {
        checkDestroyed(this);
        if (this.param != null) {
            KeyParameter keyParameter;
            if (this.param instanceof ParametersWithIV) {
                keyParameter = (KeyParameter)((ParametersWithIV)this.param).getParameters();
            }
            else {
                keyParameter = (KeyParameter)this.param;
            }
            return keyParameter.getKey();
        }
        if (this.type == 2) {
            return PBEParametersGenerator.PKCS12PasswordToBytes(this.password);
        }
        if (this.type == 5) {
            return PBEParametersGenerator.PKCS5PasswordToUTF8Bytes(this.password);
        }
        return PBEParametersGenerator.PKCS5PasswordToBytes(this.password);
    }
    
    int getType() {
        checkDestroyed(this);
        return this.type;
    }
    
    int getDigest() {
        checkDestroyed(this);
        return this.digest;
    }
    
    int getKeySize() {
        checkDestroyed(this);
        return this.keySize;
    }
    
    public int getIvSize() {
        checkDestroyed(this);
        return this.ivSize;
    }
    
    public CipherParameters getParam() {
        checkDestroyed(this);
        return this.param;
    }
    
    public char[] getPassword() {
        checkDestroyed(this);
        if (this.password == null) {
            throw new IllegalStateException("no password available");
        }
        return Arrays.clone(this.password);
    }
    
    public byte[] getSalt() {
        checkDestroyed(this);
        return Arrays.clone(this.salt);
    }
    
    public int getIterationCount() {
        checkDestroyed(this);
        return this.iterationCount;
    }
    
    public ASN1ObjectIdentifier getOID() {
        checkDestroyed(this);
        return this.oid;
    }
    
    public void setTryWrongPKCS12Zero(final boolean tryWrong) {
        this.tryWrong = tryWrong;
    }
    
    boolean shouldTryWrongPKCS12() {
        return this.tryWrong;
    }
    
    public void destroy() {
        if (!this.hasBeenDestroyed.getAndSet(true)) {
            if (this.password != null) {
                Arrays.fill(this.password, '\0');
            }
            if (this.salt != null) {
                Arrays.fill(this.salt, (byte)0);
            }
        }
    }
    
    public boolean isDestroyed() {
        return this.hasBeenDestroyed.get();
    }
    
    static void checkDestroyed(final Destroyable destroyable) {
        if (destroyable.isDestroyed()) {
            throw new IllegalStateException("key has been destroyed");
        }
    }
}
