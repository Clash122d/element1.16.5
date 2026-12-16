// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.io.Reader;

public interface CharacterStream
{
    Reader asReader();
    
    String asString();
    
    long getLength();
    
    void release();
}
