// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.io.OutputStream;
import java.io.InputStream;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.AsynchronousByteChannel;

public interface RBinaryStream extends RBucket<byte[]>
{
    AsynchronousByteChannel getAsynchronousChannel();
    
    SeekableByteChannel getChannel();
    
    InputStream getInputStream();
    
    OutputStream getOutputStream();
}
