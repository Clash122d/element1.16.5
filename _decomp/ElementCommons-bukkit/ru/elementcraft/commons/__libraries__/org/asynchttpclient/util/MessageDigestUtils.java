// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;

public final class MessageDigestUtils
{
    private static final ThreadLocal<MessageDigest> MD5_MESSAGE_DIGESTS;
    private static final ThreadLocal<MessageDigest> SHA1_MESSAGE_DIGESTS;
    
    public static MessageDigest pooledMd5MessageDigest() {
        final MessageDigest md = MessageDigestUtils.MD5_MESSAGE_DIGESTS.get();
        md.reset();
        return md;
    }
    
    public static MessageDigest pooledSha1MessageDigest() {
        final MessageDigest md = MessageDigestUtils.SHA1_MESSAGE_DIGESTS.get();
        md.reset();
        return md;
    }
    
    static {
        MD5_MESSAGE_DIGESTS = ThreadLocal.withInitial(() -> {
            try {
                return MessageDigest.getInstance("MD5");
            }
            catch (final NoSuchAlgorithmException e) {
                throw new InternalError("MD5 not supported on this platform");
            }
        });
        SHA1_MESSAGE_DIGESTS = ThreadLocal.withInitial(() -> {
            try {
                return MessageDigest.getInstance("SHA1");
            }
            catch (final NoSuchAlgorithmException e2) {
                throw new InternalError("SHA1 not supported on this platform");
            }
        });
    }
}
