// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

public interface RandomAccessBody extends Body
{
    long transferTo(final WritableByteChannel p0) throws IOException;
}
