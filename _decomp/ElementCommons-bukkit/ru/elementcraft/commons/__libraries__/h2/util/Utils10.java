// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.io.IOException;
import java.net.Socket;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.io.ByteArrayOutputStream;

public final class Utils10
{
    public static String byteArrayOutputStreamToString(final ByteArrayOutputStream byteArrayOutputStream, final Charset charset) {
        try {
            return byteArrayOutputStream.toString(charset.name());
        }
        catch (final UnsupportedEncodingException cause) {
            throw new RuntimeException(cause);
        }
    }
    
    public static boolean getTcpQuickack(final Socket socket) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    public static boolean setTcpQuickack(final Socket socket, final boolean b) {
        return false;
    }
    
    private Utils10() {
    }
}
