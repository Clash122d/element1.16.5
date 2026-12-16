// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws;

import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MessageDigestUtils;
import java.util.Base64;
import io.netty.util.internal.ThreadLocalRandom;

public final class WebSocketUtils
{
    private static final String MAGIC_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    
    public static String getWebSocketKey() {
        final byte[] nonce = new byte[16];
        final ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < nonce.length; ++i) {
            nonce[i] = (byte)random.nextInt(256);
        }
        return Base64.getEncoder().encodeToString(nonce);
    }
    
    public static String getAcceptKey(final String key) {
        return Base64.getEncoder().encodeToString(MessageDigestUtils.pooledSha1MessageDigest().digest((key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes(StandardCharsets.US_ASCII)));
    }
}
