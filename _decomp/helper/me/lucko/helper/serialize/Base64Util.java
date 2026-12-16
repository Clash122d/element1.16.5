// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import java.util.Base64;

class Base64Util
{
    public static String encode(final byte[] buf) {
        return Base64.getEncoder().encodeToString(buf);
    }
    
    public static byte[] decode(final String src) {
        try {
            return Base64.getDecoder().decode(src);
        }
        catch (final IllegalArgumentException e) {
            try {
                return Base64Coder.decodeLines(src);
            }
            catch (final Exception ignored) {
                throw e;
            }
        }
    }
    
    private Base64Util() {
    }
}
