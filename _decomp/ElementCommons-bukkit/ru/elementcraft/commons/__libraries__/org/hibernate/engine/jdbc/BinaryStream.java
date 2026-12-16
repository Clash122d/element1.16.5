// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.io.InputStream;

public interface BinaryStream
{
    InputStream getInputStream();
    
    byte[] getBytes();
    
    long getLength();
    
    void release();
}
