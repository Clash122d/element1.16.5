// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.mime;

import java.io.IOException;
import java.io.InputStream;

public interface MimeParserListener
{
    MimeContext createContext(final MimeParserContext p0, final Headers p1);
    
    void object(final MimeParserContext p0, final Headers p1, final InputStream p2) throws IOException;
}
