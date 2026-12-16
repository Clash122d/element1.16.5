// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.mime;

import java.io.IOException;
import java.io.InputStream;

public interface MimeParserProvider
{
    MimeParser createParser(final InputStream p0) throws IOException;
    
    MimeParser createParser(final Headers p0, final InputStream p1) throws IOException;
}
