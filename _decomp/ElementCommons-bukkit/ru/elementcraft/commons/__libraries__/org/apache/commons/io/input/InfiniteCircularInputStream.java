// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.input;

public class InfiniteCircularInputStream extends CircularInputStream
{
    public InfiniteCircularInputStream(final byte[] repeatContent) {
        super(repeatContent, -1L);
    }
}
