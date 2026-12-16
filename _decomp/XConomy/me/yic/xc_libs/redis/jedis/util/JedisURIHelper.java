// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.util;

import me.yic.xc_libs.redis.jedis.HostAndPort;
import java.net.URI;

public final class JedisURIHelper
{
    private static final int DEFAULT_DB = 0;
    private static final String REDIS = "redis";
    private static final String REDISS = "rediss";
    
    private JedisURIHelper() {
        throw new InstantiationError("Must not instantiate this class");
    }
    
    public static HostAndPort getHostAndPort(final URI uri) {
        return new HostAndPort(uri.getHost(), uri.getPort());
    }
    
    public static String getUser(final URI uri) {
        final String userInfo = uri.getUserInfo();
        if (userInfo != null) {
            String user = userInfo.split(":", 2)[0];
            if (user.isEmpty()) {
                user = null;
            }
            return user;
        }
        return null;
    }
    
    public static String getPassword(final URI uri) {
        final String userInfo = uri.getUserInfo();
        if (userInfo != null) {
            return userInfo.split(":", 2)[1];
        }
        return null;
    }
    
    public static int getDBIndex(final URI uri) {
        final String[] pathSplit = uri.getPath().split("/", 2);
        if (pathSplit.length <= 1) {
            return 0;
        }
        final String dbIndexStr = pathSplit[1];
        if (dbIndexStr.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(dbIndexStr);
    }
    
    public static boolean isValid(final URI uri) {
        return !isEmpty(uri.getScheme()) && !isEmpty(uri.getHost()) && uri.getPort() != -1;
    }
    
    private static boolean isEmpty(final String value) {
        return value == null || value.trim().length() == 0;
    }
    
    public static boolean isRedisScheme(final URI uri) {
        return "redis".equals(uri.getScheme());
    }
    
    public static boolean isRedisSSLScheme(final URI uri) {
        return "rediss".equals(uri.getScheme());
    }
}
