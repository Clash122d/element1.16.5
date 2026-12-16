// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.mime;

import java.io.IOException;
import java.io.InputStream;

public class ConstantMimeContext implements MimeContext, MimeMultipartContext
{
    public InputStream applyContext(final Headers headers, final InputStream inputStream) throws IOException {
        return inputStream;
    }
    
    public MimeContext createContext(final int n) throws IOException {
        return this;
    }
}
