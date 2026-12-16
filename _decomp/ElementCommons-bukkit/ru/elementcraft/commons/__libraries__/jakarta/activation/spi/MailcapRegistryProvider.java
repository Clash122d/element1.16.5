// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation.spi;

import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.jakarta.activation.MailcapRegistry;

public interface MailcapRegistryProvider
{
    MailcapRegistry getByFileName(final String p0) throws IOException;
    
    MailcapRegistry getByInputStream(final InputStream p0) throws IOException;
    
    MailcapRegistry getInMemory();
}
