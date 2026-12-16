// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc;

import com.google.common.io.ByteStreams;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteArrayDataInput;

public interface Packet
{
    void read(final ByteArrayDataInput p0);
    
    void write(final ByteArrayDataOutput p0);
    
    String channel();
    
    default byte[] asByteArray() {
        final ByteArrayDataOutput outputStream = ByteStreams.newDataOutput();
        this.write(outputStream);
        return outputStream.toByteArray();
    }
}
