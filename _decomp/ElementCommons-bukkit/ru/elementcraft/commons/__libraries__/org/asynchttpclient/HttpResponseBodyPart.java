// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import java.nio.ByteBuffer;

public abstract class HttpResponseBodyPart
{
    private final boolean last;
    
    public HttpResponseBodyPart(final boolean last) {
        this.last = last;
    }
    
    public abstract int length();
    
    public abstract byte[] getBodyPartBytes();
    
    public abstract ByteBuffer getBodyByteBuffer();
    
    public boolean isLast() {
        return this.last;
    }
}
