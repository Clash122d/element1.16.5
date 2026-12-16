// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.eclipse.angus.activation;

import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.jakarta.activation.MailcapRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.activation.spi.MailcapRegistryProvider;

public class MailcapRegistryProviderImpl implements MailcapRegistryProvider
{
    @Override
    public MailcapRegistry getByFileName(final String name) throws IOException {
        return new MailcapFile(name);
    }
    
    @Override
    public MailcapRegistry getByInputStream(final InputStream inputStream) throws IOException {
        return new MailcapFile(inputStream);
    }
    
    @Override
    public MailcapRegistry getInMemory() {
        return new MailcapFile();
    }
}
