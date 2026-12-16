// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.util.Locale;
import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.io.FileNotFoundException;
import javax.imageio.stream.ImageInputStream;
import java.util.Iterator;
import javax.imageio.spi.ServiceRegistry;
import java.io.File;
import com.twelvemonkeys.imageio.spi.ProviderInfo;
import javax.imageio.spi.ImageInputStreamSpi;

public final class BufferedFileImageInputStreamSpi extends ImageInputStreamSpi
{
    public BufferedFileImageInputStreamSpi() {
        this(new StreamProviderInfo());
    }
    
    private BufferedFileImageInputStreamSpi(final ProviderInfo providerInfo) {
        super(providerInfo.getVendorName(), providerInfo.getVersion(), File.class);
    }
    
    @Override
    public void onRegistration(final ServiceRegistry serviceRegistry, final Class<?> clazz) {
        final Iterator<ImageInputStreamSpi> serviceProviders = serviceRegistry.getServiceProviders(ImageInputStreamSpi.class, new FileInputFilter(), true);
        while (serviceProviders.hasNext()) {
            final ImageInputStreamSpi secondProvider = serviceProviders.next();
            if (secondProvider != this) {
                serviceRegistry.setOrdering(ImageInputStreamSpi.class, this, secondProvider);
            }
        }
    }
    
    @Override
    public ImageInputStream createInputStreamInstance(final Object obj, final boolean b, final File file) throws IOException {
        if (obj instanceof File) {
            try {
                return new BufferedChannelImageInputStream((File)obj);
            }
            catch (final FileNotFoundException | NoSuchFileException ex) {
                return null;
            }
        }
        throw new IllegalArgumentException("Expected input of type File: " + obj);
    }
    
    @Override
    public boolean canUseCacheFile() {
        return false;
    }
    
    @Override
    public String getDescription(final Locale locale) {
        return "Service provider that instantiates an ImageInputStream from a File";
    }
    
    private static class FileInputFilter implements ServiceRegistry.Filter
    {
        @Override
        public boolean filter(final Object o) {
            return ((ImageInputStreamSpi)o).getInputClass() == File.class;
        }
    }
}
