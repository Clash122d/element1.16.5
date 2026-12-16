// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.Socket;

public class EmptySocket extends Socket
{
    private static final byte[] EMPTY;
    
    @Override
    public InputStream getInputStream() {
        return new ByteArrayInputStream(EmptySocket.EMPTY);
    }
    
    @Override
    public OutputStream getOutputStream() {
        return new ByteArrayOutputStream(5);
    }
    
    static {
        EMPTY = new byte[50];
    }
}
