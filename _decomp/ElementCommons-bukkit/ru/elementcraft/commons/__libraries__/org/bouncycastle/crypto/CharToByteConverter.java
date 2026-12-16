// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto;

public interface CharToByteConverter
{
    String getType();
    
    byte[] convert(final char[] p0);
}
