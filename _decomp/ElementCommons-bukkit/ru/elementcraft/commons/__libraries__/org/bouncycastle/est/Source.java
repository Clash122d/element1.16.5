// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.est;

import java.io.OutputStream;
import java.io.IOException;
import java.io.InputStream;

public interface Source<T>
{
    InputStream getInputStream() throws IOException;
    
    OutputStream getOutputStream() throws IOException;
    
    T getSession();
    
    void close() throws IOException;
}
