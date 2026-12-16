// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi;

public interface Enhancer
{
    byte[] enhance(final String p0, final byte[] p1) throws EnhancementException;
    
    void discoverTypes(final String p0, final byte[] p1) throws EnhancementException;
}
