// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.eclipse.angus.activation;

import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.jakarta.activation.MimeTypeRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.activation.spi.MimeTypeRegistryProvider;

public class MimeTypeRegistryProviderImpl implements MimeTypeRegistryProvider
{
    @Override
    public MimeTypeRegistry getByFileName(final String name) throws IOException {
        return new MimeTypeFile(name);
    }
    
    @Override
    public MimeTypeRegistry getByInputStream(final InputStream inputStream) throws IOException {
        return new MimeTypeFile(inputStream);
    }
    
    @Override
    public MimeTypeRegistry getInMemory() {
        return new MimeTypeFile();
    }
}
