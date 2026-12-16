// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation.spi;

import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.jakarta.activation.MimeTypeRegistry;

public interface MimeTypeRegistryProvider
{
    MimeTypeRegistry getByFileName(final String p0) throws IOException;
    
    MimeTypeRegistry getByInputStream(final InputStream p0) throws IOException;
    
    MimeTypeRegistry getInMemory();
}
