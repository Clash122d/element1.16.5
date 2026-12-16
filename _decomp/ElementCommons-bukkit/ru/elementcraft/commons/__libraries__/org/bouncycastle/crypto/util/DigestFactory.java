// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA3Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA512tDigest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA512Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA384Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA256Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA224Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA1Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.MD5Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;

public final class DigestFactory
{
    public static Digest createMD5() {
        return new MD5Digest();
    }
    
    public static Digest createSHA1() {
        return new SHA1Digest();
    }
    
    public static Digest createSHA224() {
        return new SHA224Digest();
    }
    
    public static Digest createSHA256() {
        return new SHA256Digest();
    }
    
    public static Digest createSHA384() {
        return new SHA384Digest();
    }
    
    public static Digest createSHA512() {
        return new SHA512Digest();
    }
    
    public static Digest createSHA512_224() {
        return new SHA512tDigest(224);
    }
    
    public static Digest createSHA512_256() {
        return new SHA512tDigest(256);
    }
    
    public static Digest createSHA3_224() {
        return new SHA3Digest(224);
    }
    
    public static Digest createSHA3_256() {
        return new SHA3Digest(256);
    }
    
    public static Digest createSHA3_384() {
        return new SHA3Digest(384);
    }
    
    public static Digest createSHA3_512() {
        return new SHA3Digest(512);
    }
}
