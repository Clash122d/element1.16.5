// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.util;

public final class JedisClusterHashTag
{
    private JedisClusterHashTag() {
        throw new InstantiationError("Must not instantiate this class");
    }
    
    public static String getHashTag(final String key) {
        return extractHashTag(key, true);
    }
    
    public static boolean isClusterCompliantMatchPattern(final byte[] matchPattern) {
        return isClusterCompliantMatchPattern(SafeEncoder.encode(matchPattern));
    }
    
    public static boolean isClusterCompliantMatchPattern(final String matchPattern) {
        final String tag = extractHashTag(matchPattern, false);
        return tag != null && !tag.isEmpty();
    }
    
    private static String extractHashTag(final String key, final boolean returnKeyOnAbsence) {
        final int s = key.indexOf("{");
        if (s > -1) {
            final int e = key.indexOf("}", s + 1);
            if (e > -1 && e != s + 1) {
                return key.substring(s + 1, e);
            }
        }
        return returnKeyOnAbsence ? key : null;
    }
}
