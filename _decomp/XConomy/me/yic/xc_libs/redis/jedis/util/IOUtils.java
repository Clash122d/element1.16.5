// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.util;

import java.io.IOException;
import java.net.Socket;

public class IOUtils
{
    public static void closeQuietly(final Socket sock) {
        if (sock != null) {
            try {
                sock.close();
            }
            catch (final IOException ex) {}
        }
    }
    
    public static void closeQuietly(final AutoCloseable resource) {
        if (resource != null) {
            try {
                resource.close();
            }
            catch (final Exception ex) {}
        }
    }
    
    private IOUtils() {
        throw new InstantiationError("Must not instantiate this class");
    }
}
