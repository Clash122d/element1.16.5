// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.mime;

import java.io.IOException;

public interface MimeMultipartContext extends MimeContext
{
    MimeContext createContext(final int p0) throws IOException;
}
